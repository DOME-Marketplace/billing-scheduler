# Release Notes

**Release Notes** of the *Billing Scheduler* software:

### <code>2.0.5</code> :calendar: 30/11/2026
**BugFixing**
* Updated `TmfPersistenceService` to fix duplication of ACBRs already generated in the persistence layer.
**Improvements**
* Enhanced JSON serialization by adding support for Gson @SerializedName annotations in Jackson ObjectMapper.

### <code>2.0.4</code> :calendar: 12/11/2026
**BugFixing**
* Updated `BillCycleService` to fix billing period start data


### <code>2.0.3</code> :calendar: 14/04/2026
**Improvements**
* Improved check during persistence of ACBR in the Data Persistence Layer (i.e., check also on the `popId` Characteristic of the `AppliedCustomerBillingRate`
* Updated `BillCycleService` to manage BillingPeriod as semi-open intervals [startDate, endDate) where startDate is inclusive and endDate is exclusive.

### <code>2.0.2</code> :calendar: 14/04/2026
**BugFixing**
* Improved filter map for CustomerBill queries based on day-level matching 

### <code>2.0.1</code> :calendar: 15/12/2025
**Improvements**
* Usage of the `Brokerage Utils 2.2.6`.

**BugFixing**
* Usage of the `BILLING_PROXY` env var (`billing.billing_proxy` in application.yaml) to invoke the **Billing Proxy** service. 


### <code>2.0.0</code> :calendar: 12/12/2025
**Improvements**
* Updated code to manage BillCycle and invoke BillingProxy to calculate bills. 
* Updated code to manage the persistence of the generated bills if not already present in the persistence layer.
* Added `monthsBack` configuration to generate bills which fall in previous months and not persisted due to some unexpected event  
* Usage of the last version of `Brokerage Utils`.
* Add `TrailingSlashFilter` filter to remove trailing slash from request path.
* Add `TmfApiConfig` class to avoid loading the **TMForum Apis** classes every time they are used in service classes.
* Generate automatic `REST_APIs.md` file from **OpenAPI** using the `generate-rest-apis` profile.


### <code>1.3.3</code> :calendar: 12/11/2025
**Improvements**
* Usage of `AbstractHealthService` class from `Brokerage Utils` to manage **getInfo()** and **getHealth()** features.
* Add **JacksonModuleConfig** to *serialize* and *deserialize* the **TMForum enum types**.


### <code>1.3.2</code> :calendar: 19/09/2025
**BugFixing**
* Retrieve `priceType` from **ProductOfferingPrice** instead of the ProductPrice.


### <code>1.3.1</code> :calendar: 03/09/2025
**Improvements**
* Management of **pay per use** bill type.
* Add reference to the `BillingPriceType` enumeration defined in the `brokerage-utils` library to provide a normalize `priceType` string for *recurring*, *recurring-prepaid*, *recurring-postpaid*, *pay-per-use*, *usage*. 

### <code>1.3.0</code> :calendar: 11/07/2025
**Feature**
* Management of **pay per use** bill type.
* Add `BillingPriceType` enumeration to provide a normalize `priceType` string for *recurring*, *recurring-prepaid*, *recurring-postpaid*, *pay-per-use*. 

**BugFixing**
* Update of the `basePath` for building TMForum API URLs with or without **envoy** usage.

**Improvements**
* Set of the `SCHEDULING_CRON_JOB_TASK` **env var**. Default value is `0 0 */3 * * ?`.
* Add `PAY_PER_USE_DELATED_DAYS` **env var** (number of days) to postpone the beginning billing process for the only **pay-per-use** task. Default value is 2 days.
* Display `ENV VARs` in the Listener at beginning.


### <code>1.2.0</code> :calendar: 11/06/2025
**Improvements**
* Set of `[2.1.0, 2.2.0)` version of `Brokerage Utils`.
* Use **filter** features for retrieving the **Products** with `status = active` in the query string param (**Brokerage Utils** version `2.1.0`).
* Update paths for TMForum internal services.


### <code>0.1.0</code> :calendar: 01/04/2025
**Improvements**
* Usage of `2.0.0` version of `Brokerage Utils`.


### <code>0.0.13</code> :calendar: 17/03/2025
**BugFixing**
* Verify if `products` is not **null** (jump validation checks in TMForum SDK).


### <code>0.0.12</code> :calendar: 07/03/2025
**BugFixing**
* Usage of `2.0.0` version for all `TMForum SDK`.
* Add check for the `priceType` if it's **null** (jump validation checks in TMForum SDK).


### <code>0.0.11</code> :calendar: 05/03/2025
**BugFixing**
* Usage of `2.0.0` version of `tmf637-v4` - commented all `validateJsonElement` methods.


### <code>0.0.10</code> :calendar: 03/03/2025
**BugFixing**
* Update `tmf637-v4` dependency to `1.0.3` version.


### <code>0.0.9</code> :calendar: 03/03/2025
**Improvements**
* Include exception handling with `ControllerExceptionHandler.java` class.

**BugFixing**
* Update `tmf637-v4` dependency to `1.0.2` version.


### <code>0.0.8</code> :calendar: 28/02/2025
**Improvements**
* Add `StartupListener` listener to log (display) the current version of *Billing Scheduler* at startup.

**BugFixing**
* Update `tmf637-v4` dependency to `1.0.1` version.


### <code>0.0.7</code> :calendar: 03/02/2025
**BugFixing**
* Add `validation` dependency.
* Set `org.apache.coyote.http11: ERROR` to avoid the `Error parsing HTTP request header`.


### <code>0.0.6</code> :calendar: 31/01/2025
**Improvements**
* Add `StartRequestDto` for post call to start the scheduler **manually**.
* Usage of the `BILLING_PREFIX` in the `application.yaml` file.


### <code>0.0.5</code> :calendar: 21/01/2025
**Improvements**
* Improvement of TMForum APIs for internal path (i.e. remove tmf-api/productCatalogManagement/v4 if it set TMF_ENVOY to `false`.
* Usage of `billing-proxy` endpoint instead of `billing-engine`.

**Feature**
* Add API `/scheduler/start` to start the billing process via POST request: `payload { "datetime": "2025-01-11T13:14:33.213Z" }`.
 

### <code>0.0.4</code> :calendar: 16/01/2025
**Improvements**
* Add `apiProxy` settings via **environment variables**. Set TMF_ENVOY to `true`, TMF_NAMESPACE, TMF_POSTFIX, and TMF_PORT to apply it.
 

### <code>0.0.3</code> :calendar: 20/12/2024
**Feature**
* Verify if there are product to start the bill process.
* Invoke `invoicing-service` and `billing-engine` services to get the bill objects.
* Save billing (`AppliedCustomerBillingRate`) in the **TMForum APIs**. 


### <code>0.0.2</code> :calendar: 11/11/2024
**Feature**
* Add swagger UI for REST APIs.

**Improvements**
* Usage of **BuildProperties** to get info from `pom.xml` instead of from the `application.yaml`.


### <code>0.0.1</code> :calendar: 25/09/2024
**Feature**
* Init project.
