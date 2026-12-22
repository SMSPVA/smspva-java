package com.smspva.sdk;

import java.util.Map;
import java.util.LinkedHashMap;

/** Generated typed request values. Null optional values are omitted; API names are preserved. */
public final class Requests {
    private Requests() {}
    public interface Params { Map<String,Object> toMap(); }
    public record ActivationGetOperators(String country) implements Params {
        public Map<String,Object> toMap() {
            Map<String,Object> values=new LinkedHashMap<>();
            values.put("country", country);
            return values;
        }
    }
    public record ActivationGetConversions(String service) implements Params {
        public Map<String,Object> toMap() {
            Map<String,Object> values=new LinkedHashMap<>();
            values.put("service", service);
            return values;
        }
    }
    public record ActivationGetCountryNumberCounts(String country) implements Params {
        public Map<String,Object> toMap() {
            Map<String,Object> values=new LinkedHashMap<>();
            values.put("country", country);
            return values;
        }
    }
    public record ActivationGetCountryNumberCountsCompact(String country) implements Params {
        public Map<String,Object> toMap() {
            Map<String,Object> values=new LinkedHashMap<>();
            values.put("country", country);
            return values;
        }
    }
    public record ActivationGetServicePrice(String country, String service, Long voice) implements Params {
        public Map<String,Object> toMap() {
            Map<String,Object> values=new LinkedHashMap<>();
            values.put("country", country);
            values.put("service", service);
            values.put("voice", voice);
            return values;
        }
    }
    public record ActivationGetCountryOperatorPrices(String country, Long voice) implements Params {
        public Map<String,Object> toMap() {
            Map<String,Object> values=new LinkedHashMap<>();
            values.put("country", country);
            values.put("voice", voice);
            return values;
        }
    }
    public record ActivationGetServicePrices(String service, Long voice) implements Params {
        public Map<String,Object> toMap() {
            Map<String,Object> values=new LinkedHashMap<>();
            values.put("service", service);
            values.put("voice", voice);
            return values;
        }
    }
    public record ActivationGetAllServicePrices(Long voice) implements Params {
        public Map<String,Object> toMap() {
            Map<String,Object> values=new LinkedHashMap<>();
            values.put("voice", voice);
            return values;
        }
    }
    public record ActivationGetNumber(String country, String service, Long voice) implements Params {
        public Map<String,Object> toMap() {
            Map<String,Object> values=new LinkedHashMap<>();
            values.put("country", country);
            values.put("service", service);
            values.put("voice", voice);
            return values;
        }
    }
    public record ActivationGetNumberByOperator(String country, String service, String operator, Long voice) implements Params {
        public Map<String,Object> toMap() {
            Map<String,Object> values=new LinkedHashMap<>();
            values.put("country", country);
            values.put("service", service);
            values.put("operator", operator);
            values.put("voice", voice);
            return values;
        }
    }
    public record ActivationRepeatNumber(String number, String service) implements Params {
        public Map<String,Object> toMap() {
            Map<String,Object> values=new LinkedHashMap<>();
            values.put("number", number);
            values.put("service", service);
            return values;
        }
    }
    public record ActivationGetPhoneStatus(Long orderid) implements Params {
        public Map<String,Object> toMap() {
            Map<String,Object> values=new LinkedHashMap<>();
            values.put("orderid", orderid);
            return values;
        }
    }
    public record ActivationStartSms(Long orderid) implements Params {
        public Map<String,Object> toMap() {
            Map<String,Object> values=new LinkedHashMap<>();
            values.put("orderid", orderid);
            return values;
        }
    }
    public record ActivationReceiveSms(Long orderid, String partnerkey) implements Params {
        public Map<String,Object> toMap() {
            Map<String,Object> values=new LinkedHashMap<>();
            values.put("partnerkey", partnerkey);
            values.put("orderid", orderid);
            return values;
        }
    }
    public record ActivationGetNumberStatus(String number, String service) implements Params {
        public Map<String,Object> toMap() {
            Map<String,Object> values=new LinkedHashMap<>();
            values.put("number", number);
            values.put("service", service);
            return values;
        }
    }
    public record ActivationClearSms(Long orderid) implements Params {
        public Map<String,Object> toMap() {
            Map<String,Object> values=new LinkedHashMap<>();
            values.put("orderid", orderid);
            return values;
        }
    }
    public record ActivationStopSms(Long orderid) implements Params {
        public Map<String,Object> toMap() {
            Map<String,Object> values=new LinkedHashMap<>();
            values.put("orderid", orderid);
            return values;
        }
    }
    public record ActivationCancelOrder(Long orderid) implements Params {
        public Map<String,Object> toMap() {
            Map<String,Object> values=new LinkedHashMap<>();
            values.put("orderid", orderid);
            return values;
        }
    }
    public record ActivationBlockNumber(Long orderid) implements Params {
        public Map<String,Object> toMap() {
            Map<String,Object> values=new LinkedHashMap<>();
            values.put("orderid", orderid);
            return values;
        }
    }
    public record RentalGetDefaultServices(Long exclusive) implements Params {
        public RentalGetDefaultServices() {
            this(null);
        }
        public Map<String,Object> toMap() {
            Map<String,Object> values=new LinkedHashMap<>();
            values.put("exclusive", exclusive);
            return values;
        }
    }
    public record RentalGetCountriesByService(String service, String dtype, Long dcount, Long operator_prices, Long voicecount) implements Params {
        public RentalGetCountriesByService(String service, String dtype, Long dcount, Long operator_prices) {
            this(service, dtype, dcount, operator_prices, null);
        }
        public RentalGetCountriesByService(String service, String dtype, Long dcount) {
            this(service, dtype, dcount, null, null);
        }
        public Map<String,Object> toMap() {
            Map<String,Object> values=new LinkedHashMap<>();
            values.put("service", service);
            values.put("dtype", dtype);
            values.put("dcount", dcount);
            values.put("operator_prices", operator_prices);
            values.put("voicecount", voicecount);
            return values;
        }
    }
    public record RentalGetData(String country, String dtype, Long dcount, String extend, Long exclusive) implements Params {
        public RentalGetData(String country, String dtype, Long dcount, String extend) {
            this(country, dtype, dcount, extend, null);
        }
        public Map<String,Object> toMap() {
            Map<String,Object> values=new LinkedHashMap<>();
            values.put("country", country);
            values.put("dtype", dtype);
            values.put("dcount", dcount);
            values.put("extend", extend);
            values.put("exclusive", exclusive);
            return values;
        }
    }
    public record RentalGetDataWithProviders(String country, String dtype, Long dcount, String extend, Long operator_prices, Long voicecount, Long exclusive) implements Params {
        public RentalGetDataWithProviders(String country, String dtype, Long dcount, String extend, Long operator_prices, Long voicecount) {
            this(country, dtype, dcount, extend, operator_prices, voicecount, null);
        }
        public RentalGetDataWithProviders(String country, String dtype, Long dcount, String extend, Long operator_prices) {
            this(country, dtype, dcount, extend, operator_prices, null, null);
        }
        public RentalGetDataWithProviders(String country, String dtype, Long dcount, String extend) {
            this(country, dtype, dcount, extend, null, null, null);
        }
        public Map<String,Object> toMap() {
            Map<String,Object> values=new LinkedHashMap<>();
            values.put("country", country);
            values.put("dtype", dtype);
            values.put("dcount", dcount);
            values.put("extend", extend);
            values.put("operator_prices", operator_prices);
            values.put("voicecount", voicecount);
            values.put("exclusive", exclusive);
            return values;
        }
    }
    public record RentalGetCount(String country, String dtype, Long dcount, Long exclusive) implements Params {
        public RentalGetCount(String country, String dtype, Long dcount) {
            this(country, dtype, dcount, null);
        }
        public Map<String,Object> toMap() {
            Map<String,Object> values=new LinkedHashMap<>();
            values.put("country", country);
            values.put("dtype", dtype);
            values.put("dcount", dcount);
            values.put("exclusive", exclusive);
            return values;
        }
    }
    public record RentalGetCountWithProviders(String country, String dtype, Long dcount, Long voicecount, Long exclusive) implements Params {
        public RentalGetCountWithProviders(String country, String dtype, Long dcount, Long voicecount) {
            this(country, dtype, dcount, voicecount, null);
        }
        public RentalGetCountWithProviders(String country, String dtype, Long dcount) {
            this(country, dtype, dcount, null, null);
        }
        public Map<String,Object> toMap() {
            Map<String,Object> values=new LinkedHashMap<>();
            values.put("country", country);
            values.put("dtype", dtype);
            values.put("dcount", dcount);
            values.put("voicecount", voicecount);
            values.put("exclusive", exclusive);
            return values;
        }
    }
    public record RentalGetMultiServiceCount(String country, String services, String dtype, Long dcount) implements Params {
        public Map<String,Object> toMap() {
            Map<String,Object> values=new LinkedHashMap<>();
            values.put("country", country);
            values.put("services", services);
            values.put("dtype", dtype);
            values.put("dcount", dcount);
            return values;
        }
    }
    public record RentalGetMinimumPaypalDays(String country, String service) implements Params {
        public Map<String,Object> toMap() {
            Map<String,Object> values=new LinkedHashMap<>();
            values.put("country", country);
            values.put("service", service);
            return values;
        }
    }
    public record RentalCreate(String dtype, Long dcount, String country, String service, String provider, String partner_key, Long voice) implements Params {
        public RentalCreate(String dtype, Long dcount, String country, String service, String provider, String partner_key) {
            this(dtype, dcount, country, service, provider, partner_key, null);
        }
        public Map<String,Object> toMap() {
            Map<String,Object> values=new LinkedHashMap<>();
            values.put("dtype", dtype);
            values.put("dcount", dcount);
            values.put("country", country);
            values.put("service", service);
            values.put("provider", provider);
            values.put("partner_key", partner_key);
            values.put("voice", voice);
            return values;
        }
    }
    public record RentalCreateMulti(String dtype, Long dcount, String country, String services, String provider, String partner_key, Long voice) implements Params {
        public RentalCreateMulti(String dtype, Long dcount, String country, String services, String provider, String partner_key) {
            this(dtype, dcount, country, services, provider, partner_key, null);
        }
        public Map<String,Object> toMap() {
            Map<String,Object> values=new LinkedHashMap<>();
            values.put("dtype", dtype);
            values.put("dcount", dcount);
            values.put("country", country);
            values.put("services", services);
            values.put("provider", provider);
            values.put("partner_key", partner_key);
            values.put("voice", voice);
            return values;
        }
    }
    public record RentalAddServiceToOrder(Long id, String service, String pnumber, Long rent_days) implements Params {
        public Map<String,Object> toMap() {
            Map<String,Object> values=new LinkedHashMap<>();
            values.put("id", id);
            values.put("service", service);
            values.put("pnumber", pnumber);
            values.put("rent_days", rent_days);
            return values;
        }
    }
    public record RentalActivate(Long id) implements Params {
        public Map<String,Object> toMap() {
            Map<String,Object> values=new LinkedHashMap<>();
            values.put("id", id);
            return values;
        }
    }
    public record RentalGetSms(Long id) implements Params {
        public Map<String,Object> toMap() {
            Map<String,Object> values=new LinkedHashMap<>();
            values.put("id", id);
            return values;
        }
    }
    public record RentalGetProlongPrice(Long id, Long days) implements Params {
        public Map<String,Object> toMap() {
            Map<String,Object> values=new LinkedHashMap<>();
            values.put("id", id);
            values.put("days", days);
            return values;
        }
    }
    public record RentalProlong(Long id, String dtype, Long dcount) implements Params {
        public Map<String,Object> toMap() {
            Map<String,Object> values=new LinkedHashMap<>();
            values.put("id", id);
            values.put("dtype", dtype);
            values.put("dcount", dcount);
            return values;
        }
    }
    public record RentalProlongByDays(Long id, String dtype, Long dcount) implements Params {
        public Map<String,Object> toMap() {
            Map<String,Object> values=new LinkedHashMap<>();
            values.put("id", id);
            values.put("dtype", dtype);
            values.put("dcount", dcount);
            return values;
        }
    }
    public record RentalDeleteOrder(Long id) implements Params {
        public Map<String,Object> toMap() {
            Map<String,Object> values=new LinkedHashMap<>();
            values.put("id", id);
            return values;
        }
    }
    public record RentalGetHistory(Long skip, Long take) implements Params {
        public Map<String,Object> toMap() {
            Map<String,Object> values=new LinkedHashMap<>();
            values.put("skip", skip);
            values.put("take", take);
            return values;
        }
    }
    public record RentalGetRestoreCost(Long id) implements Params {
        public Map<String,Object> toMap() {
            Map<String,Object> values=new LinkedHashMap<>();
            values.put("id", id);
            return values;
        }
    }
    public record RentalRestore(Long id) implements Params {
        public Map<String,Object> toMap() {
            Map<String,Object> values=new LinkedHashMap<>();
            values.put("id", id);
            return values;
        }
    }
    public record EmailGetData(String pcode) implements Params {
        public Map<String,Object> toMap() {
            Map<String,Object> values=new LinkedHashMap<>();
            values.put("pcode", pcode);
            return values;
        }
    }
    public record EmailGetCount(String pcode) implements Params {
        public Map<String,Object> toMap() {
            Map<String,Object> values=new LinkedHashMap<>();
            values.put("pcode", pcode);
            return values;
        }
    }
    public record EmailCreateOrder(String scode, String dtype, Long dcount, String pcode) implements Params {
        public Map<String,Object> toMap() {
            Map<String,Object> values=new LinkedHashMap<>();
            values.put("scode", scode);
            values.put("pcode", pcode);
            values.put("dtype", dtype);
            values.put("dcount", dcount);
            return values;
        }
    }
    public record EmailGetMails(Long orderid, Long t, Long s, String sq) implements Params {
        public Map<String,Object> toMap() {
            Map<String,Object> values=new LinkedHashMap<>();
            values.put("orderid", orderid);
            values.put("t", t);
            values.put("s", s);
            values.put("sq", sq);
            return values;
        }
    }
    public record EmailGetMailBody(Long orderid, Long emailid) implements Params {
        public Map<String,Object> toMap() {
            Map<String,Object> values=new LinkedHashMap<>();
            values.put("orderid", orderid);
            values.put("emailid", emailid);
            return values;
        }
    }
    public record EmailBuyAlias(Long orderid, Long aliasid) implements Params {
        public Map<String,Object> toMap() {
            Map<String,Object> values=new LinkedHashMap<>();
            values.put("orderid", orderid);
            values.put("aliasid", aliasid);
            return values;
        }
    }
    public record EmailGetMailsByAlias(Long orderid, Long aliasid, Long t, Long s, String sq) implements Params {
        public Map<String,Object> toMap() {
            Map<String,Object> values=new LinkedHashMap<>();
            values.put("orderid", orderid);
            values.put("aliasid", aliasid);
            values.put("t", t);
            values.put("s", s);
            values.put("sq", sq);
            return values;
        }
    }
    public record EmailProlongOrder(Long orderid, String dtype, Long dcount) implements Params {
        public Map<String,Object> toMap() {
            Map<String,Object> values=new LinkedHashMap<>();
            values.put("orderid", orderid);
            values.put("dtype", dtype);
            values.put("dcount", dcount);
            return values;
        }
    }
    public record EmailCancelOrder(Long orderid) implements Params {
        public Map<String,Object> toMap() {
            Map<String,Object> values=new LinkedHashMap<>();
            values.put("orderid", orderid);
            return values;
        }
    }
    public record EmailCalcRestoreOrder(Long orderid) implements Params {
        public Map<String,Object> toMap() {
            Map<String,Object> values=new LinkedHashMap<>();
            values.put("orderid", orderid);
            return values;
        }
    }
    public record EmailRestoreOrder(Long orderid) implements Params {
        public Map<String,Object> toMap() {
            Map<String,Object> values=new LinkedHashMap<>();
            values.put("orderid", orderid);
            return values;
        }
    }
}
