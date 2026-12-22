# SMSPVA Java SDK

Official Java client for [SMSPVA](https://smspva.com/), a service for receiving verification SMS, renting phone numbers and renting private email addresses. Covers all 62 methods in Activation V2 (25), Rental (23) and Private Email (14). Requires Java 17 or later and uses Jackson and Apache HttpClient 5. Alternative API is excluded.

## Installation

Add the SDK dependency to your Maven project:

```xml
<dependency>
  <groupId>com.smspva</groupId>
  <artifactId>smspva-sdk</artifactId>
  <version>0.3.0</version>
</dependency>
```

[Sign in to your SMSPVA account](https://smspva.com/signin.html), open **Profile and ApiKey**, and set **`SMSPVA_API_KEY`** in your server environment. Keep it out of source control. The example reads your balance and reference lists; it does not create an order.

```java
import com.smspva.sdk.SmsPva;

try (SmsPva client = new SmsPva(System.getenv("SMSPVA_API_KEY"))) {
    System.out.println(client.activation().getBalance());
    System.out.println(client.rental().getCountries());
    System.out.println(client.email().getProviders());
}
```

Public reference methods also work with `new SmsPva()` and never send an account key. Country, service, provider, price and availability methods fetch live API data; the library has no fixed lists.

## Typed requests and unchanged results

`Requests` contains a record for each method with parameters. Required fields come first; optional fields use nullable boxed values and are omitted when null. Integer API inputs use `Long`, so pass `123L` rather than `123`. Strings and integer fields keep their documented API types. Source enum and range constraints are checked before the request.

```java
import com.smspva.sdk.Requests;

// Choose pcode from getProviders(), rather than hard-coding a provider list.
var services = client.email().getData(new Requests.EmailGetData("PROVIDER_CODE"));
```

Returned Jackson `JsonNode` objects retain API field names, envelopes and JSON types. String prices and IDs remain strings; numeric values use exact integer/decimal nodes. Optional schema fields are not invented. For Rental multi-service count, provide `dtype` and `dcount` explicitly: the original documentation warns against relying on server defaults.

All named methods have a `RequestOptions` overload for a per-call timeout and optional authentication policy. `RequestOptions.withoutOptionalKey()` omits the account key for optional-key Rental calls. Required-key methods still require and send it; public methods never send it. Activation uses the `apikey` header, Rental and Email the `apikey` query parameter. Empty or null Email `pcode` is omitted entirely.

## Pending results and errors

Receiving a new activation SMS can trigger payment. For an existing order:

```java
var response = client.activation().receiveSms(
    new Requests.ActivationReceiveSms(123L, null));
if (SmsPva.isPending(response)) {
    System.out.println("The SMS has not arrived yet.");
} else {
    System.out.println(response.get("data"));
}
```

Only the documented HTTP 202 / `SMS_NOT_YET_RECEIVED` combination is accepted as pending. Email creation `status=2` is likewise a normal no-stock result; `SmsPva.isNoStock(response)` recognises it.

- `ApiException`: `family()`, `operation()`, `httpStatus()`, original JSON `code()` and `response()`.
- `ProtocolException`: invalid JSON or a missing/invalid response status.
- `TransportException`: `kind()` (`network`, `timeout`, `interrupted`) and `outcomeUnknown()` for paid/state-changing operations.
- `ValidationException`: invalid input or missing credentials; no request is sent.

Exception messages omit request URLs and keys, and transport exceptions do not retain a potentially credential-bearing cause. Raw API error bodies remain available. Redact query URLs if you enable your own HTTP/debug logging.

## Timeouts, lifecycle and retries

The default timeout is 30 seconds per network operation, including waiting for a pooled connection and response socket activity. It is not a guaranteed whole-response deadline against a server that continually sends partial data. Set a client or per-call `Duration` between 1 and 2147483647 milliseconds. Use try-with-resources to close the owned transport and its connections.

Apache HttpClient 5 runs with automatic retries, redirects, authentication caching and cookie handling disabled. Some paid operations use GET; the SDK makes one attempt and never repeats them automatically. If a response is lost, inspect current orders before creating another. Custom `HttpTransport` implementations must preserve these policies.

The SDK exposes synchronous Java methods. It has no `CompletableFuture` facade or polling helper. For repeated SMS checks, save the order expiry once, stop at that deadline, wait at least five seconds between pending responses, and stop on terminal/transport errors. Do not reset the deadline or purchase another number as part of polling. A thread interruption observed by the transport is reported with the thread's interrupt flag restored; cancellation cannot undo an operation already accepted by SMSPVA.

For testing or advanced proxy transport, the four-argument constructor accepts a `HttpTransport` and optional base URLs keyed by `activation`, `rental` or `email`. These are application configuration, not request parameters. The client closes the supplied transport when it closes.

## Regeneration and checks

From the repository root:

```sh
node scripts/generate.mjs
mvn verify
mvn install
```

Generation reads the bundled contract and wire fixtures, then produces typed records and methods. A standalone source checkout already includes the generated files and builds without the documentation tree.

Tests cover all 62 named methods and exact wire paths, HTTP verbs, parameters, auth and returned values. Local HTTP tests verify that redirects, cookies and automatic recovery of a disconnected paid GET are disabled. No production API request or purchase is made. Paid production operations have not been used for automated validation.

The transport policy follows [Apache HttpClient's retry controls](https://javadoc.io/static/org.apache.httpcomponents.client5/httpclient5/5.6.5/org/apache/hc/client5/http/impl/classic/HttpClientBuilder.html); JSON handling uses [Jackson](https://github.com/FasterXML/jackson).

## License

MIT. See [LICENSE](https://github.com/SMSPVA/smspva-java/blob/main/LICENSE).

## Documentation and support

Read the [SMSPVA API documentation](https://docs.smspva.com/) for parameters, response codes and workflows. Country, service and provider lists come from the live API. SMSPVA supports [phone number rentals](https://smspva.com/rent) and [private email rentals](https://smspva.com/rent-mail.html); availability and prices can change.

For account or billing questions, visit the [SMSPVA help center](https://smspva.com/help.html). Report SDK bugs through [GitHub issues](https://github.com/SMSPVA/smspva-java/issues), without API keys or private message content.

## Compact number counts and operator ratings

Using an already configured client:

```java
var allCounts = client.activation().getAllNumberCountsCompact();
var uaCounts = client.activation().getCountryNumberCountsCompact(
    new Requests.ActivationGetCountryNumberCountsCompact("ua"));
```

Both requests use GET and the account API key in the `apikey` header. Country codes are case-insensitive; an unknown country returns `data: []`. No extra query parameters are required. Results are cached by the API for 60 seconds, independently for all countries and for each country.

The SDK preserves `Operator`, `Country`, `Services`, `Rating` and `ServiceRatings` exactly as returned, including negative counts and missing or invalid ratings. It does not insert computed rating fields. For non-`Donor*` operators, the effective rating is 1. For `Donor*` operators, use a service rating if it is an integer from 1 to 10, then a valid overall rating; otherwise the rating is undefined. Lower is better.

## Receive another SMS on a previously used number

Call the Activation methods in this order: `repeatNumber`, `getPhoneStatus`, `startSms`, `receiveSms`. Use a number previously paid for on the same service and carry the new order ID through the remaining calls. Request a new code in the target service after starting SMS reception.

HTTP 202 with NUMBER_NOT_READY includes retryAfter in seconds. For PHONE_NOT_READY, wait five seconds. Wait 30 seconds between SMS checks while the order is active. Receiving a new paid SMS can incur a charge. If the number request has an uncertain outcome, inspect current orders before retrying.

## Rental pricing and partial results

The SDK includes `getProlongPrice` to quote an active rental extension before paying. Send the order `id` and actual number of `days`; read `data.price` in USD. The quote does not extend the rental. See the [extension price reference](https://docs.smspva.com/en/docs/rental/prolong-price/).

Use optional `operator_prices=1` with countries-by-service or data-by-provider calls to request operator tariffs. Price entries do not imply stock; inspect the corresponding counts. `catalogue_rate` can be absent when no operator has stock. Multi-service creation can return order objects and error strings in the same `data` array even when `status=1`: inspect each item and do not retry the whole purchase automatically. Responses preserve the API values, including string or integer `until` fields.

## Rental numbers with voice calls

Check stock for the country and duration you plan to rent. This example only reads availability.

```java
var stock = client.rental().getCountWithProviders(new Requests.RentalGetCountWithProviders("UK", "week", 1L, 1L));
```

With `voicecount=1`, the result includes `AmountVoice` per operator. Subtract it from `Amount` for SMS-only stock. A missing operator in the voice breakdown counts as zero. The other rental catalogs use `voiceCount`.

For single or multi-service creation, omit `voice` or use `0` for any number, `-1` for SMS only, and `1` for SMS and calls. Service restrictions apply even when stock is positive. One unsupported service rejects the entire voice request. Check the assigned number in `orders` where `voice` can be true, false or null (unknown). Rental modes differ from Activation V2.

## Full Number Exclusive (opt5001)

Rental catalogs and stock totals exclude `opt5001` by default. Set `exclusive=1` to include it where available. This example checks prices for two weeks in the UK without placing an order.

```java
var catalog = client.rental().getDataWithProviders(
    new Requests.RentalGetDataWithProviders("UK", "week", 2L, null, 1L, null, 1L));
```

Use `operator_prices[provider].total_price` for your chosen provider. The first seven days use the `opt5001` rate. From day eight, the `opt5000` rate applies for that country and provider. Extensions and restorations always use that rate and keep the exclusive benefits. Multiplying `price_day` by the full duration can overstate the price.

For `get_country_by_service` and `create`, specify `service=opt5001` directly. Neither requires `exclusive`. The paid `create_multi` operation accepts neither `opt5000` nor `opt5001` in any mode.
