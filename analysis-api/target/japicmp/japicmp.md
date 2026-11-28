
# Compatibility Report

![semver PATCH](https://img.shields.io/badge/semver-PATCH-yellow?logo=semver "semver PATCH")

## Summary

> [!IMPORTANT]
>
> Compatible bug fixes found while checking backward compatibility of version `0.0.2-SNAPSHOT` with the previous version `unknown`.

<details markdown="1">
<summary>Expand to see options used.</summary>

- **Report only summary**: No
- **Report only changes**: Yes
- **Report only binary-incompatible changes**: No
- **Access modifier filter**: `PROTECTED`
- **Old archives**:
- **New archives**:
  - ![analysis-api 0.0.2-SNAPSHOT](https://img.shields.io/badge/analysis_api-0.0.2_SNAPSHOT-blue "analysis-api 0.0.2-SNAPSHOT")
- **Evaluate annotations**: Yes
- **Include synthetic classes and class members**: No
- **Include specific elements**: No
- **Exclude specific elements**: No
- **Ignore all missing classes**: Yes
- **Ignore specific missing classes**: No
- **Treat changes as errors**:
  - Any changes: No
  - Binary incompatible changes: No
  - Source incompatible changes: No
  - Incompatible changes caused by excluded classes: Yes
  - Semantically incompatible changes: No
  - Semantically incompatible changes, including development versions: No
- **Classpath mode**: `ONE_COMMON_CLASSPATH`
- **Old classpath**:
```

```
- **New classpath**:
```

```

</details>


## Results

| Status | Type                                                           | Serialization       | Compatibility Changes |
|--------|----------------------------------------------------------------|---------------------|-----------------------|
| Added  | [com.moe.myfamilybudget.domain.analysis.calculation.AnalyseCalculationService] | ![Not serializable] | ![No changes] |
| Added  | [com.moe.myfamilybudget.domain.analysis.calculation.AnalyseInput] | ![Not serializable] | ![Method added to public class] |
| Added  | [com.moe.myfamilybudget.domain.analysis.calculation.AnalysisBudgetLine] | ![Not serializable] | ![Method added to public class] |
| Added  | [com.moe.myfamilybudget.domain.analysis.calculation.AnalysisCategory] | ![Not serializable] | ![Method added to public class] |
| Added  | [com.moe.myfamilybudget.domain.analysis.calculation.AnalysisMatching] | ![Not serializable] | ![Method added to public class] |
| Added  | [com.moe.myfamilybudget.domain.analysis.calculation.AnalysisMatching$Link] | ![Not serializable] | ![Method added to public class] |
| Added  | [com.moe.myfamilybudget.domain.analysis.calculation.AnalysisPendingOperation] | ![Not serializable] | ![Method added to public class] |
| Added  | [com.moe.myfamilybudget.domain.analysis.calculation.AnalysisPeriod] | ![Not serializable] | ![Method added to public class] |
| Added  | [com.moe.myfamilybudget.domain.analysis.calculation.AnalysisProvision] | ![Not serializable] | ![Method added to public class] |
| Added  | [com.moe.myfamilybudget.domain.analysis.calculation.AnalysisRealAverage] | ![Not serializable] | ![Method added to public class] |
| Added  | [com.moe.myfamilybudget.domain.analysis.calculation.AnalysisTransaction] | ![Not serializable] | ![Method added to public class] |
| Added  | [com.moe.myfamilybudget.domain.analysis.calculation.AnalysisTransaction$Split] | ![Not serializable] | ![Method added to public class] |
| Added  | [com.moe.myfamilybudget.domain.analysis.calculation.BudgetLineKind] | ![Not serializable] | ![Method added to public class] |
| Added  | [com.moe.myfamilybudget.domain.analysis.calculation.MonthlyBudgetLines] | ![Not serializable] | ![Method added to public class] |
| Added  | [com.moe.myfamilybudget.domain.analysis.model.AnalyseCategorySummaryModel] | ![Not serializable] | ![Method added to public class] |
| Added  | [com.moe.myfamilybudget.domain.analysis.model.AnalyseDriftRowModel] | ![Not serializable] | ![Method added to public class] |
| Added  | [com.moe.myfamilybudget.domain.analysis.model.AnalyseKpiModel] | ![Not serializable] | ![Method added to public class] |
| Added  | [com.moe.myfamilybudget.domain.analysis.model.AnalyseLandingRowModel] | ![Not serializable] | ![Method added to public class] |
| Added  | [com.moe.myfamilybudget.domain.analysis.model.AnalyseMonthlyCompareModel] | ![Not serializable] | ![Method added to public class] |
| Added  | [com.moe.myfamilybudget.domain.analysis.model.AnalyseResultModel] | ![Not serializable] | ![Method added to public class] |
| Added  | [com.moe.myfamilybudget.domain.analysis.model.MonthlyProvisionStatusModel] | ![Not serializable] | ![Method added to public class] |
| Added  | [com.moe.myfamilybudget.domain.analysis.model.PeriodicProvisionReportModel] | ![Not serializable] | ![Method added to public class] |

<details markdown="1">
<summary>Expand for details.</summary>

___

<a id="user-content-com.moe.myfamilybudget.domain.analysis.calculation.analysecalculationservice"></a>
### `com.moe.myfamilybudget.domain.analysis.calculation.AnalyseCalculationService`

- [X] Binary-compatible
- [X] Source-compatible
- [X] Serialization-compatible

| Status | Modifiers                   | Type          | Name                            | Extends        | JDK        | Serialization       | Compatibility Changes |
|--------|-----------------------------|---------------|---------------------------------|----------------|------------|---------------------|-----------------------|
| Added  | **`public`** **`abstract`** | **Interface** | **`AnalyseCalculationService`** | **[`Object`]** | **JDK 21** | ![Not serializable] | ![No changes]         |


#### Methods

| Status | Modifiers                   | Generics | Type                       | Method                                 | Annotations | Throws | Compatibility Changes |
|--------|-----------------------------|----------|----------------------------|----------------------------------------|-------------|--------|-----------------------|
| Added  | **`public`** **`abstract`** |          | **[`AnalyseResultModel`]** | **`computeAnalyse`**([`AnalyseInput`]) |             |        | ![No changes]         |

___

<a id="user-content-com.moe.myfamilybudget.domain.analysis.calculation.analyseinput"></a>
### `com.moe.myfamilybudget.domain.analysis.calculation.AnalyseInput`

- [X] Binary-compatible
- [X] Source-compatible
- [X] Serialization-compatible

| Status | Modifiers                | Type      | Name               | Extends        | JDK        | Serialization       | Compatibility Changes |
|--------|--------------------------|-----------|--------------------|----------------|------------|---------------------|-----------------------|
| Added  | **`final`** **`public`** | **Class** | **`AnalyseInput`** | **[`Record`]** | **JDK 21** | ![Not serializable] | ![No changes]         |


#### Constructors

| Status | Modifiers    | Generics | Constructor | Annotations | Throws | Compatibility Changes |
|--------|--------------|----------|-------------|-------------|--------|-----------------------|
| Added  | **`public`** |          | **`AnalyseInput`**([`AnalysisPeriod`], [`List<AnalysisTransaction>`], [`List<AnalysisCategory>`], [`List<AnalysisMatching>`], [`List<AnalysisPendingOperation>`], [`List<MonthlyBudgetLines>`], [`List<BudgetLineKind>`]) |  |  | ![No changes] |
| Added  | **`public`** |          | **`AnalyseInput`**([`AnalysisPeriod`], [`List<AnalysisTransaction>`], [`List<AnalysisCategory>`], [`List<AnalysisMatching>`], [`List<AnalysisPendingOperation>`], [`List<MonthlyBudgetLines>`], [`List<BudgetLineKind>`], [`List<AnalysisProvision>`]) |  |  | ![No changes] |


#### Methods

| Status | Modifiers                | Generics | Type                                   | Method                     | Annotations | Throws | Compatibility Changes |
|--------|--------------------------|----------|----------------------------------------|----------------------------|-------------|--------|-----------------------|
| Added  | **`public`**             |          | **[`List<AnalysisCategory>`]**         | **`categories`**()         |             |        | ![Method added to public class] |
| Added  | **`final`** **`public`** |          | **`boolean`**                          | **`equals`**([`Object`])   |             |        | ![Method added to public class] |
| Added  | **`final`** **`public`** |          | **`int`**                              | **`hashCode`**()           |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **[`List<BudgetLineKind>`]**           | **`lineKinds`**()          |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **[`List<AnalysisMatching>`]**         | **`matchings`**()          |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **[`List<MonthlyBudgetLines>`]**       | **`monthlyBudgetLines`**() |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **[`List<AnalysisPendingOperation>`]** | **`pendingOperations`**()  |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **[`AnalysisPeriod`]**                 | **`period`**()             |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **[`List<AnalysisProvision>`]**        | **`provisions`**()         |             |        | ![Method added to public class] |
| Added  | **`final`** **`public`** |          | **[`String`]**                         | **`toString`**()           |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **[`List<AnalysisTransaction>`]**      | **`transactions`**()       |             |        | ![Method added to public class] |

___

<a id="user-content-com.moe.myfamilybudget.domain.analysis.calculation.analysisbudgetline"></a>
### `com.moe.myfamilybudget.domain.analysis.calculation.AnalysisBudgetLine`

- [X] Binary-compatible
- [X] Source-compatible
- [X] Serialization-compatible

| Status | Modifiers                | Type      | Name                     | Extends        | JDK        | Serialization       | Compatibility Changes |
|--------|--------------------------|-----------|--------------------------|----------------|------------|---------------------|-----------------------|
| Added  | **`final`** **`public`** | **Class** | **`AnalysisBudgetLine`** | **[`Record`]** | **JDK 21** | ![Not serializable] | ![No changes]         |


#### Constructors

| Status | Modifiers    | Generics | Constructor | Annotations | Throws | Compatibility Changes |
|--------|--------------|----------|-------------|-------------|--------|-----------------------|
| Added  | **`public`** |          | **`AnalysisBudgetLine`**([`String`], [`String`], [`String`], [`BigDecimal`]) |  |  | ![No changes] |
| Added  | **`public`** |          | **`AnalysisBudgetLine`**([`String`], [`String`], [`String`], [`BigDecimal`], [`List<Integer>`]) |  |  | ![No changes] |


#### Methods

| Status | Modifiers                | Generics | Type                  | Method                      | Annotations | Throws | Compatibility Changes |
|--------|--------------------------|----------|-----------------------|-----------------------------|-------------|--------|-----------------------|
| Added  | **`public`**             |          | **[`BigDecimal`]**    | **`amountPerOccurrence`**() |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **[`List<Integer>`]** | **`dueMonths`**()           |             |        | ![Method added to public class] |
| Added  | **`final`** **`public`** |          | **`boolean`**         | **`equals`**([`Object`])    |             |        | ![Method added to public class] |
| Added  | **`final`** **`public`** |          | **`int`**             | **`hashCode`**()            |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **[`String`]**        | **`id`**()                  |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **`boolean`**         | **`isDueInMonth`**(`int`)   |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **`boolean`**         | **`isPeriodic`**()          |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **[`String`]**        | **`kind`**()                |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **[`String`]**        | **`label`**()               |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **[`BigDecimal`]**    | **`monthly`**()             |             |        | ![Method added to public class] |
| Added  | **`final`** **`public`** |          | **[`String`]**        | **`toString`**()            |             |        | ![Method added to public class] |

___

<a id="user-content-com.moe.myfamilybudget.domain.analysis.calculation.analysiscategory"></a>
### `com.moe.myfamilybudget.domain.analysis.calculation.AnalysisCategory`

- [X] Binary-compatible
- [X] Source-compatible
- [X] Serialization-compatible

| Status | Modifiers                | Type      | Name                   | Extends        | JDK        | Serialization       | Compatibility Changes |
|--------|--------------------------|-----------|------------------------|----------------|------------|---------------------|-----------------------|
| Added  | **`final`** **`public`** | **Class** | **`AnalysisCategory`** | **[`Record`]** | **JDK 21** | ![Not serializable] | ![No changes]         |


#### Constructors

| Status | Modifiers    | Generics | Constructor | Annotations | Throws | Compatibility Changes |
|--------|--------------|----------|-------------|-------------|--------|-----------------------|
| Added  | **`public`** |          | **`AnalysisCategory`**([`String`], [`String`], [`String`], [`String`]) |  |  | ![No changes] |


#### Methods

| Status | Modifiers                | Generics | Type           | Method                   | Annotations | Throws | Compatibility Changes |
|--------|--------------------------|----------|----------------|--------------------------|-------------|--------|-----------------------|
| Added  | **`public`**             |          | **[`String`]** | **`compressible`**()     |             |        | ![Method added to public class] |
| Added  | **`final`** **`public`** |          | **`boolean`**  | **`equals`**([`Object`]) |             |        | ![Method added to public class] |
| Added  | **`final`** **`public`** |          | **`int`**      | **`hashCode`**()         |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **[`String`]** | **`id`**()               |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **[`String`]** | **`kind`**()             |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **[`String`]** | **`label`**()            |             |        | ![Method added to public class] |
| Added  | **`final`** **`public`** |          | **[`String`]** | **`toString`**()         |             |        | ![Method added to public class] |

___

<a id="user-content-com.moe.myfamilybudget.domain.analysis.calculation.analysismatching"></a>
### `com.moe.myfamilybudget.domain.analysis.calculation.AnalysisMatching`

- [X] Binary-compatible
- [X] Source-compatible
- [X] Serialization-compatible

| Status | Modifiers                | Type      | Name                   | Extends        | JDK        | Serialization       | Compatibility Changes |
|--------|--------------------------|-----------|------------------------|----------------|------------|---------------------|-----------------------|
| Added  | **`final`** **`public`** | **Class** | **`AnalysisMatching`** | **[`Record`]** | **JDK 21** | ![Not serializable] | ![No changes]         |


#### Constructors

| Status | Modifiers    | Generics | Constructor                                        | Annotations | Throws | Compatibility Changes |
|--------|--------------|----------|----------------------------------------------------|-------------|--------|-----------------------|
| Added  | **`public`** |          | **`AnalysisMatching`**([`String`], [`List<Link>`]) |             |        | ![No changes]         |


#### Methods

| Status | Modifiers                | Generics | Type               | Method                   | Annotations | Throws | Compatibility Changes |
|--------|--------------------------|----------|--------------------|--------------------------|-------------|--------|-----------------------|
| Added  | **`final`** **`public`** |          | **`boolean`**      | **`equals`**([`Object`]) |             |        | ![Method added to public class] |
| Added  | **`final`** **`public`** |          | **`int`**          | **`hashCode`**()         |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **[`List<Link>`]** | **`links`**()            |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **[`String`]**     | **`month`**()            |             |        | ![Method added to public class] |
| Added  | **`final`** **`public`** |          | **[`String`]**     | **`toString`**()         |             |        | ![Method added to public class] |

___

<a id="user-content-com.moe.myfamilybudget.domain.analysis.calculation.analysismatching$link"></a>
### `com.moe.myfamilybudget.domain.analysis.calculation.AnalysisMatching$Link`

- [X] Binary-compatible
- [X] Source-compatible
- [X] Serialization-compatible

| Status | Modifiers                             | Type      | Name       | Extends        | JDK        | Serialization       | Compatibility Changes |
|--------|---------------------------------------|-----------|------------|----------------|------------|---------------------|-----------------------|
| Added  | **`final`** **`static`** **`public`** | **Class** | **`Link`** | **[`Record`]** | **JDK 21** | ![Not serializable] | ![No changes]         |


#### Constructors

| Status | Modifiers    | Generics | Constructor                              | Annotations | Throws | Compatibility Changes |
|--------|--------------|----------|------------------------------------------|-------------|--------|-----------------------|
| Added  | **`public`** |          | **`Link`**([`String`], [`List<String>`]) |             |        | ![No changes]         |


#### Methods

| Status | Modifiers                | Generics | Type                 | Method                   | Annotations | Throws | Compatibility Changes |
|--------|--------------------------|----------|----------------------|--------------------------|-------------|--------|-----------------------|
| Added  | **`public`**             |          | **[`String`]**       | **`budgetLineId`**()     |             |        | ![Method added to public class] |
| Added  | **`final`** **`public`** |          | **`boolean`**        | **`equals`**([`Object`]) |             |        | ![Method added to public class] |
| Added  | **`final`** **`public`** |          | **`int`**            | **`hashCode`**()         |             |        | ![Method added to public class] |
| Added  | **`final`** **`public`** |          | **[`String`]**       | **`toString`**()         |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **[`List<String>`]** | **`txIds`**()            |             |        | ![Method added to public class] |

___

<a id="user-content-com.moe.myfamilybudget.domain.analysis.calculation.analysispendingoperation"></a>
### `com.moe.myfamilybudget.domain.analysis.calculation.AnalysisPendingOperation`

- [X] Binary-compatible
- [X] Source-compatible
- [X] Serialization-compatible

| Status | Modifiers                | Type      | Name                           | Extends        | JDK        | Serialization       | Compatibility Changes |
|--------|--------------------------|-----------|--------------------------------|----------------|------------|---------------------|-----------------------|
| Added  | **`final`** **`public`** | **Class** | **`AnalysisPendingOperation`** | **[`Record`]** | **JDK 21** | ![Not serializable] | ![No changes]         |


#### Constructors

| Status | Modifiers    | Generics | Constructor | Annotations | Throws | Compatibility Changes |
|--------|--------------|----------|-------------|-------------|--------|-----------------------|
| Added  | **`public`** |          | **`AnalysisPendingOperation`**([`String`], [`BigDecimal`], [`String`], [`String`]) |  |  | ![No changes] |


#### Methods

| Status | Modifiers                | Generics | Type               | Method                   | Annotations | Throws | Compatibility Changes |
|--------|--------------------------|----------|--------------------|--------------------------|-------------|--------|-----------------------|
| Added  | **`public`**             |          | **[`BigDecimal`]** | **`amount`**()           |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **[`String`]**     | **`budgetLineId`**()     |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **[`String`]**     | **`date`**()             |             |        | ![Method added to public class] |
| Added  | **`final`** **`public`** |          | **`boolean`**      | **`equals`**([`Object`]) |             |        | ![Method added to public class] |
| Added  | **`final`** **`public`** |          | **`int`**          | **`hashCode`**()         |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **[`String`]**     | **`status`**()           |             |        | ![Method added to public class] |
| Added  | **`final`** **`public`** |          | **[`String`]**     | **`toString`**()         |             |        | ![Method added to public class] |

___

<a id="user-content-com.moe.myfamilybudget.domain.analysis.calculation.analysisperiod"></a>
### `com.moe.myfamilybudget.domain.analysis.calculation.AnalysisPeriod`

- [X] Binary-compatible
- [X] Source-compatible
- [X] Serialization-compatible

| Status | Modifiers                | Type      | Name                 | Extends        | JDK        | Serialization       | Compatibility Changes |
|--------|--------------------------|-----------|----------------------|----------------|------------|---------------------|-----------------------|
| Added  | **`final`** **`public`** | **Class** | **`AnalysisPeriod`** | **[`Record`]** | **JDK 21** | ![Not serializable] | ![No changes]         |


#### Constructors

| Status | Modifiers    | Generics | Constructor                                | Annotations | Throws | Compatibility Changes |
|--------|--------------|----------|--------------------------------------------|-------------|--------|-----------------------|
| Added  | **`public`** |          | **`AnalysisPeriod`**([`LocalDate`], `int`) |             |        | ![No changes]         |


#### Methods

| Status | Modifiers                | Generics | Type              | Method                   | Annotations | Throws | Compatibility Changes |
|--------|--------------------------|----------|-------------------|--------------------------|-------------|--------|-----------------------|
| Added  | **`final`** **`public`** |          | **`boolean`**     | **`equals`**([`Object`]) |             |        | ![Method added to public class] |
| Added  | **`final`** **`public`** |          | **`int`**         | **`hashCode`**()         |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **`int`**         | **`monthsBack`**()       |             |        | ![Method added to public class] |
| Added  | **`final`** **`public`** |          | **[`String`]**    | **`toString`**()         |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **[`LocalDate`]** | **`today`**()            |             |        | ![Method added to public class] |

___

<a id="user-content-com.moe.myfamilybudget.domain.analysis.calculation.analysisprovision"></a>
### `com.moe.myfamilybudget.domain.analysis.calculation.AnalysisProvision`

- [X] Binary-compatible
- [X] Source-compatible
- [X] Serialization-compatible

| Status | Modifiers                | Type      | Name                    | Extends        | JDK        | Serialization       | Compatibility Changes |
|--------|--------------------------|-----------|-------------------------|----------------|------------|---------------------|-----------------------|
| Added  | **`final`** **`public`** | **Class** | **`AnalysisProvision`** | **[`Record`]** | **JDK 21** | ![Not serializable] | ![No changes]         |


#### Constructors

| Status | Modifiers    | Generics | Constructor                                                | Annotations | Throws | Compatibility Changes |
|--------|--------------|----------|------------------------------------------------------------|-------------|--------|-----------------------|
| Added  | **`public`** |          | **`AnalysisProvision`**([`String`], [`String`], `boolean`) |             |        | ![No changes]         |


#### Methods

| Status | Modifiers                | Generics | Type           | Method                   | Annotations | Throws | Compatibility Changes |
|--------|--------------------------|----------|----------------|--------------------------|-------------|--------|-----------------------|
| Added  | **`public`**             |          | **[`String`]** | **`budgetLineId`**()     |             |        | ![Method added to public class] |
| Added  | **`final`** **`public`** |          | **`boolean`**  | **`equals`**([`Object`]) |             |        | ![Method added to public class] |
| Added  | **`final`** **`public`** |          | **`int`**      | **`hashCode`**()         |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **[`String`]** | **`monthISO`**()         |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **`boolean`**  | **`provisioned`**()      |             |        | ![Method added to public class] |
| Added  | **`final`** **`public`** |          | **[`String`]** | **`toString`**()         |             |        | ![Method added to public class] |

___

<a id="user-content-com.moe.myfamilybudget.domain.analysis.calculation.analysisrealaverage"></a>
### `com.moe.myfamilybudget.domain.analysis.calculation.AnalysisRealAverage`

- [X] Binary-compatible
- [X] Source-compatible
- [X] Serialization-compatible

| Status | Modifiers                | Type      | Name                      | Extends        | JDK        | Serialization       | Compatibility Changes |
|--------|--------------------------|-----------|---------------------------|----------------|------------|---------------------|-----------------------|
| Added  | **`final`** **`public`** | **Class** | **`AnalysisRealAverage`** | **[`Record`]** | **JDK 21** | ![Not serializable] | ![No changes]         |


#### Constructors

| Status | Modifiers    | Generics | Constructor                                                      | Annotations | Throws | Compatibility Changes |
|--------|--------------|----------|------------------------------------------------------------------|-------------|--------|-----------------------|
| Added  | **`public`** |          | **`AnalysisRealAverage`**([`BigDecimal`], [`BigDecimal`], `int`) |             |        | ![No changes]         |


#### Methods

| Status | Modifiers                | Generics | Type               | Method                   | Annotations | Throws | Compatibility Changes |
|--------|--------------------------|----------|--------------------|--------------------------|-------------|--------|-----------------------|
| Added  | **`public`**             |          | **[`BigDecimal`]** | **`avg12m`**()           |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **[`BigDecimal`]** | **`avg3m`**()            |             |        | ![Method added to public class] |
| Added  | **`final`** **`public`** |          | **`boolean`**      | **`equals`**([`Object`]) |             |        | ![Method added to public class] |
| Added  | **`final`** **`public`** |          | **`int`**          | **`hashCode`**()         |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **`int`**          | **`months`**()           |             |        | ![Method added to public class] |
| Added  | **`final`** **`public`** |          | **[`String`]**     | **`toString`**()         |             |        | ![Method added to public class] |

___

<a id="user-content-com.moe.myfamilybudget.domain.analysis.calculation.analysistransaction"></a>
### `com.moe.myfamilybudget.domain.analysis.calculation.AnalysisTransaction`

- [X] Binary-compatible
- [X] Source-compatible
- [X] Serialization-compatible

| Status | Modifiers                | Type      | Name                      | Extends        | JDK        | Serialization       | Compatibility Changes |
|--------|--------------------------|-----------|---------------------------|----------------|------------|---------------------|-----------------------|
| Added  | **`final`** **`public`** | **Class** | **`AnalysisTransaction`** | **[`Record`]** | **JDK 21** | ![Not serializable] | ![No changes]         |


#### Constructors

| Status | Modifiers    | Generics | Constructor | Annotations | Throws | Compatibility Changes |
|--------|--------------|----------|-------------|-------------|--------|-----------------------|
| Added  | **`public`** |          | **`AnalysisTransaction`**([`String`], [`String`], [`BigDecimal`], [`String`], [`List<Split>`]) |  |  | ![No changes] |


#### Methods

| Status | Modifiers                | Generics | Type                | Method                   | Annotations | Throws | Compatibility Changes |
|--------|--------------------------|----------|---------------------|--------------------------|-------------|--------|-----------------------|
| Added  | **`public`**             |          | **[`BigDecimal`]**  | **`amount`**()           |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **[`String`]**      | **`categoryId`**()       |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **[`String`]**      | **`date`**()             |             |        | ![Method added to public class] |
| Added  | **`final`** **`public`** |          | **`boolean`**       | **`equals`**([`Object`]) |             |        | ![Method added to public class] |
| Added  | **`final`** **`public`** |          | **`int`**           | **`hashCode`**()         |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **[`String`]**      | **`id`**()               |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **[`List<Split>`]** | **`splits`**()           |             |        | ![Method added to public class] |
| Added  | **`final`** **`public`** |          | **[`String`]**      | **`toString`**()         |             |        | ![Method added to public class] |

___

<a id="user-content-com.moe.myfamilybudget.domain.analysis.calculation.analysistransaction$split"></a>
### `com.moe.myfamilybudget.domain.analysis.calculation.AnalysisTransaction$Split`

- [X] Binary-compatible
- [X] Source-compatible
- [X] Serialization-compatible

| Status | Modifiers                             | Type      | Name        | Extends        | JDK        | Serialization       | Compatibility Changes |
|--------|---------------------------------------|-----------|-------------|----------------|------------|---------------------|-----------------------|
| Added  | **`final`** **`static`** **`public`** | **Class** | **`Split`** | **[`Record`]** | **JDK 21** | ![Not serializable] | ![No changes]         |


#### Constructors

| Status | Modifiers    | Generics | Constructor                                         | Annotations | Throws | Compatibility Changes |
|--------|--------------|----------|-----------------------------------------------------|-------------|--------|-----------------------|
| Added  | **`public`** |          | **`Split`**([`String`], [`String`], [`BigDecimal`]) |             |        | ![No changes]         |


#### Methods

| Status | Modifiers                | Generics | Type               | Method                   | Annotations | Throws | Compatibility Changes |
|--------|--------------------------|----------|--------------------|--------------------------|-------------|--------|-----------------------|
| Added  | **`public`**             |          | **[`BigDecimal`]** | **`amount`**()           |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **[`String`]**     | **`categoryId`**()       |             |        | ![Method added to public class] |
| Added  | **`final`** **`public`** |          | **`boolean`**      | **`equals`**([`Object`]) |             |        | ![Method added to public class] |
| Added  | **`final`** **`public`** |          | **`int`**          | **`hashCode`**()         |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **[`String`]**     | **`id`**()               |             |        | ![Method added to public class] |
| Added  | **`final`** **`public`** |          | **[`String`]**     | **`toString`**()         |             |        | ![Method added to public class] |

___

<a id="user-content-com.moe.myfamilybudget.domain.analysis.calculation.budgetlinekind"></a>
### `com.moe.myfamilybudget.domain.analysis.calculation.BudgetLineKind`

- [X] Binary-compatible
- [X] Source-compatible
- [X] Serialization-compatible

| Status | Modifiers                | Type      | Name                 | Extends        | JDK        | Serialization       | Compatibility Changes |
|--------|--------------------------|-----------|----------------------|----------------|------------|---------------------|-----------------------|
| Added  | **`final`** **`public`** | **Class** | **`BudgetLineKind`** | **[`Record`]** | **JDK 21** | ![Not serializable] | ![No changes]         |


#### Constructors

| Status | Modifiers    | Generics | Constructor                                  | Annotations | Throws | Compatibility Changes |
|--------|--------------|----------|----------------------------------------------|-------------|--------|-----------------------|
| Added  | **`public`** |          | **`BudgetLineKind`**([`String`], [`String`]) |             |        | ![No changes]         |


#### Methods

| Status | Modifiers                | Generics | Type           | Method                   | Annotations | Throws | Compatibility Changes |
|--------|--------------------------|----------|----------------|--------------------------|-------------|--------|-----------------------|
| Added  | **`final`** **`public`** |          | **`boolean`**  | **`equals`**([`Object`]) |             |        | ![Method added to public class] |
| Added  | **`final`** **`public`** |          | **`int`**      | **`hashCode`**()         |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **[`String`]** | **`kind`**()             |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **[`String`]** | **`lineId`**()           |             |        | ![Method added to public class] |
| Added  | **`final`** **`public`** |          | **[`String`]** | **`toString`**()         |             |        | ![Method added to public class] |

___

<a id="user-content-com.moe.myfamilybudget.domain.analysis.calculation.monthlybudgetlines"></a>
### `com.moe.myfamilybudget.domain.analysis.calculation.MonthlyBudgetLines`

- [X] Binary-compatible
- [X] Source-compatible
- [X] Serialization-compatible

| Status | Modifiers                | Type      | Name                     | Extends        | JDK        | Serialization       | Compatibility Changes |
|--------|--------------------------|-----------|--------------------------|----------------|------------|---------------------|-----------------------|
| Added  | **`final`** **`public`** | **Class** | **`MonthlyBudgetLines`** | **[`Record`]** | **JDK 21** | ![Not serializable] | ![No changes]         |


#### Constructors

| Status | Modifiers    | Generics | Constructor | Annotations | Throws | Compatibility Changes |
|--------|--------------|----------|-------------|-------------|--------|-----------------------|
| Added  | **`public`** |          | **`MonthlyBudgetLines`**([`String`], [`List<AnalysisBudgetLine>`]) |  |  | ![No changes] |


#### Methods

| Status | Modifiers                | Generics | Type                             | Method                   | Annotations | Throws | Compatibility Changes |
|--------|--------------------------|----------|----------------------------------|--------------------------|-------------|--------|-----------------------|
| Added  | **`final`** **`public`** |          | **`boolean`**                    | **`equals`**([`Object`]) |             |        | ![Method added to public class] |
| Added  | **`final`** **`public`** |          | **`int`**                        | **`hashCode`**()         |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **[`List<AnalysisBudgetLine>`]** | **`lines`**()            |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **[`String`]**                   | **`monthISO`**()         |             |        | ![Method added to public class] |
| Added  | **`final`** **`public`** |          | **[`String`]**                   | **`toString`**()         |             |        | ![Method added to public class] |

___

<a id="user-content-com.moe.myfamilybudget.domain.analysis.model.analysecategorysummarymodel"></a>
### `com.moe.myfamilybudget.domain.analysis.model.AnalyseCategorySummaryModel`

- [X] Binary-compatible
- [X] Source-compatible
- [X] Serialization-compatible

| Status | Modifiers                | Type      | Name                              | Extends        | JDK        | Serialization       | Compatibility Changes |
|--------|--------------------------|-----------|-----------------------------------|----------------|------------|---------------------|-----------------------|
| Added  | **`final`** **`public`** | **Class** | **`AnalyseCategorySummaryModel`** | **[`Record`]** | **JDK 21** | ![Not serializable] | ![No changes]         |


#### Constructors

| Status | Modifiers    | Generics | Constructor | Annotations | Throws | Compatibility Changes |
|--------|--------------|----------|-------------|-------------|--------|-----------------------|
| Added  | **`public`** |          | **`AnalyseCategorySummaryModel`**([`String`], [`BigDecimal`], [`String`]) |  |  | ![No changes] |


#### Methods

| Status | Modifiers                | Generics | Type               | Method                   | Annotations | Throws | Compatibility Changes |
|--------|--------------------------|----------|--------------------|--------------------------|-------------|--------|-----------------------|
| Added  | **`public`**             |          | **[`BigDecimal`]** | **`amount`**()           |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **[`String`]**     | **`color`**()            |             |        | ![Method added to public class] |
| Added  | **`final`** **`public`** |          | **`boolean`**      | **`equals`**([`Object`]) |             |        | ![Method added to public class] |
| Added  | **`final`** **`public`** |          | **`int`**          | **`hashCode`**()         |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **[`String`]**     | **`label`**()            |             |        | ![Method added to public class] |
| Added  | **`final`** **`public`** |          | **[`String`]**     | **`toString`**()         |             |        | ![Method added to public class] |

___

<a id="user-content-com.moe.myfamilybudget.domain.analysis.model.analysedriftrowmodel"></a>
### `com.moe.myfamilybudget.domain.analysis.model.AnalyseDriftRowModel`

- [X] Binary-compatible
- [X] Source-compatible
- [X] Serialization-compatible

| Status | Modifiers                | Type      | Name                       | Extends        | JDK        | Serialization       | Compatibility Changes |
|--------|--------------------------|-----------|----------------------------|----------------|------------|---------------------|-----------------------|
| Added  | **`final`** **`public`** | **Class** | **`AnalyseDriftRowModel`** | **[`Record`]** | **JDK 21** | ![Not serializable] | ![No changes]         |


#### Constructors

| Status | Modifiers    | Generics | Constructor | Annotations | Throws | Compatibility Changes |
|--------|--------------|----------|-------------|-------------|--------|-----------------------|
| Added  | **`public`** |          | **`AnalyseDriftRowModel`**([`String`], [`String`], [`String`], [`BigDecimal`], [`BigDecimal`], [`BigDecimal`], [`BigDecimal`], [`BigDecimal`], [`String`], `int`) |  |  | ![No changes] |


#### Methods

| Status | Modifiers                | Generics | Type               | Method                   | Annotations | Throws | Compatibility Changes |
|--------|--------------------------|----------|--------------------|--------------------------|-------------|--------|-----------------------|
| Added  | **`public`**             |          | **[`BigDecimal`]** | **`avg12m`**()           |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **[`BigDecimal`]** | **`avg3m`**()            |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **[`BigDecimal`]** | **`budgeted`**()         |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **[`BigDecimal`]** | **`ecart`**()            |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **[`BigDecimal`]** | **`ecartPct`**()         |             |        | ![Method added to public class] |
| Added  | **`final`** **`public`** |          | **`boolean`**      | **`equals`**([`Object`]) |             |        | ![Method added to public class] |
| Added  | **`final`** **`public`** |          | **`int`**          | **`hashCode`**()         |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **[`String`]**     | **`id`**()               |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **[`String`]**     | **`kind`**()             |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **[`String`]**     | **`label`**()            |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **`int`**          | **`months`**()           |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **[`String`]**     | **`status`**()           |             |        | ![Method added to public class] |
| Added  | **`final`** **`public`** |          | **[`String`]**     | **`toString`**()         |             |        | ![Method added to public class] |

___

<a id="user-content-com.moe.myfamilybudget.domain.analysis.model.analysekpimodel"></a>
### `com.moe.myfamilybudget.domain.analysis.model.AnalyseKpiModel`

- [X] Binary-compatible
- [X] Source-compatible
- [X] Serialization-compatible

| Status | Modifiers                | Type      | Name                  | Extends        | JDK        | Serialization       | Compatibility Changes |
|--------|--------------------------|-----------|-----------------------|----------------|------------|---------------------|-----------------------|
| Added  | **`final`** **`public`** | **Class** | **`AnalyseKpiModel`** | **[`Record`]** | **JDK 21** | ![Not serializable] | ![No changes]         |


#### Constructors

| Status | Modifiers    | Generics | Constructor | Annotations | Throws | Compatibility Changes |
|--------|--------------|----------|-------------|-------------|--------|-----------------------|
| Added  | **`public`** |          | **`AnalyseKpiModel`**([`BigDecimal`], [`BigDecimal`], `int`, `int`, [`BigDecimal`]) |  |  | ![No changes] |


#### Methods

| Status | Modifiers                | Generics | Type               | Method                     | Annotations | Throws | Compatibility Changes |
|--------|--------------------------|----------|--------------------|----------------------------|-------------|--------|-----------------------|
| Added  | **`public`**             |          | **[`BigDecimal`]** | **`compressibleTotal`**()  |             |        | ![Method added to public class] |
| Added  | **`final`** **`public`** |          | **`boolean`**      | **`equals`**([`Object`])   |             |        | ![Method added to public class] |
| Added  | **`final`** **`public`** |          | **`int`**          | **`hashCode`**()           |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **`int`**          | **`nbMonths`**()           |             |        | ![Method added to public class] |
| Added  | **`final`** **`public`** |          | **[`String`]**     | **`toString`**()           |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **[`BigDecimal`]** | **`totalExpenses`**()      |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **[`BigDecimal`]** | **`totalIncome`**()        |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **`int`**          | **`uncategorizedCount`**() |             |        | ![Method added to public class] |

___

<a id="user-content-com.moe.myfamilybudget.domain.analysis.model.analyselandingrowmodel"></a>
### `com.moe.myfamilybudget.domain.analysis.model.AnalyseLandingRowModel`

- [X] Binary-compatible
- [X] Source-compatible
- [X] Serialization-compatible

| Status | Modifiers                | Type      | Name                         | Extends        | JDK        | Serialization       | Compatibility Changes |
|--------|--------------------------|-----------|------------------------------|----------------|------------|---------------------|-----------------------|
| Added  | **`final`** **`public`** | **Class** | **`AnalyseLandingRowModel`** | **[`Record`]** | **JDK 21** | ![Not serializable] | ![No changes]         |


#### Constructors

| Status | Modifiers    | Generics | Constructor | Annotations | Throws | Compatibility Changes |
|--------|--------------|----------|-------------|-------------|--------|-----------------------|
| Added  | **`public`** |          | **`AnalyseLandingRowModel`**([`String`], [`String`], [`String`], [`BigDecimal`], [`BigDecimal`], [`BigDecimal`], [`String`], [`BigDecimal`], `boolean`) |  |  | ![No changes] |


#### Methods

| Status | Modifiers                | Generics | Type               | Method                    | Annotations | Throws | Compatibility Changes |
|--------|--------------------------|----------|--------------------|---------------------------|-------------|--------|-----------------------|
| Added  | **`public`**             |          | **[`BigDecimal`]** | **`budgeted`**()          |             |        | ![Method added to public class] |
| Added  | **`final`** **`public`** |          | **`boolean`**      | **`equals`**([`Object`])  |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **`boolean`**      | **`hasPendingContrib`**() |             |        | ![Method added to public class] |
| Added  | **`final`** **`public`** |          | **`int`**          | **`hashCode`**()          |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **[`String`]**     | **`id`**()                |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **[`String`]**     | **`kind`**()              |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **[`String`]**     | **`label`**()             |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **[`BigDecimal`]** | **`pct`**()               |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **[`BigDecimal`]** | **`pendingContrib`**()    |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **[`BigDecimal`]** | **`reel`**()              |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **[`String`]**     | **`status`**()            |             |        | ![Method added to public class] |
| Added  | **`final`** **`public`** |          | **[`String`]**     | **`toString`**()          |             |        | ![Method added to public class] |

___

<a id="user-content-com.moe.myfamilybudget.domain.analysis.model.analysemonthlycomparemodel"></a>
### `com.moe.myfamilybudget.domain.analysis.model.AnalyseMonthlyCompareModel`

- [X] Binary-compatible
- [X] Source-compatible
- [X] Serialization-compatible

| Status | Modifiers                | Type      | Name                             | Extends        | JDK        | Serialization       | Compatibility Changes |
|--------|--------------------------|-----------|----------------------------------|----------------|------------|---------------------|-----------------------|
| Added  | **`final`** **`public`** | **Class** | **`AnalyseMonthlyCompareModel`** | **[`Record`]** | **JDK 21** | ![Not serializable] | ![No changes]         |


#### Constructors

| Status | Modifiers    | Generics | Constructor | Annotations | Throws | Compatibility Changes |
|--------|--------------|----------|-------------|-------------|--------|-----------------------|
| Added  | **`public`** |          | **`AnalyseMonthlyCompareModel`**([`String`], [`String`], [`BigDecimal`], [`BigDecimal`], `boolean`) |  |  | ![No changes] |


#### Methods

| Status | Modifiers                | Generics | Type               | Method                   | Annotations | Throws | Compatibility Changes |
|--------|--------------------------|----------|--------------------|--------------------------|-------------|--------|-----------------------|
| Added  | **`public`**             |          | **[`BigDecimal`]** | **`budgeted`**()         |             |        | ![Method added to public class] |
| Added  | **`final`** **`public`** |          | **`boolean`**      | **`equals`**([`Object`]) |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **`boolean`**      | **`hasPointing`**()      |             |        | ![Method added to public class] |
| Added  | **`final`** **`public`** |          | **`int`**          | **`hashCode`**()         |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **[`String`]**     | **`label`**()            |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **[`String`]**     | **`monthISO`**()         |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **[`BigDecimal`]** | **`reel`**()             |             |        | ![Method added to public class] |
| Added  | **`final`** **`public`** |          | **[`String`]**     | **`toString`**()         |             |        | ![Method added to public class] |

___

<a id="user-content-com.moe.myfamilybudget.domain.analysis.model.analyseresultmodel"></a>
### `com.moe.myfamilybudget.domain.analysis.model.AnalyseResultModel`

- [X] Binary-compatible
- [X] Source-compatible
- [X] Serialization-compatible

| Status | Modifiers                | Type      | Name                     | Extends        | JDK        | Serialization       | Compatibility Changes |
|--------|--------------------------|-----------|--------------------------|----------------|------------|---------------------|-----------------------|
| Added  | **`final`** **`public`** | **Class** | **`AnalyseResultModel`** | **[`Record`]** | **JDK 21** | ![Not serializable] | ![No changes]         |


#### Constructors

| Status | Modifiers    | Generics | Constructor | Annotations | Throws | Compatibility Changes |
|--------|--------------|----------|-------------|-------------|--------|-----------------------|
| Added  | **`public`** |          | **`AnalyseResultModel`**([`AnalyseKpiModel`], [`List<AnalyseLandingRowModel>`], [`List<AnalyseDriftRowModel>`], [`List<AnalyseMonthlyCompareModel>`], [`List<AnalyseCategorySummaryModel>`], [`String`], [`String`]) |  |  | ![No changes] |
| Added  | **`public`** |          | **`AnalyseResultModel`**([`AnalyseKpiModel`], [`List<AnalyseLandingRowModel>`], [`List<AnalyseDriftRowModel>`], [`List<AnalyseMonthlyCompareModel>`], [`List<AnalyseCategorySummaryModel>`], [`String`], [`String`], [`List<PeriodicProvisionReportModel>`]) |  |  | ![No changes] |


#### Methods

| Status | Modifiers                | Generics | Type                                       | Method                     | Annotations | Throws | Compatibility Changes |
|--------|--------------------------|----------|--------------------------------------------|----------------------------|-------------|--------|-----------------------|
| Added  | **`public`**             |          | **[`List<AnalyseCategorySummaryModel>`]**  | **`categorySummaries`**()  |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **[`String`]**                             | **`currentMonthISO`**()    |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **[`String`]**                             | **`currentMonthLabel`**()  |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **[`List<AnalyseDriftRowModel>`]**         | **`driftRows`**()          |             |        | ![Method added to public class] |
| Added  | **`final`** **`public`** |          | **`boolean`**                              | **`equals`**([`Object`])   |             |        | ![Method added to public class] |
| Added  | **`final`** **`public`** |          | **`int`**                                  | **`hashCode`**()           |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **[`AnalyseKpiModel`]**                    | **`kpis`**()               |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **[`List<AnalyseLandingRowModel>`]**       | **`landingData`**()        |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **[`List<AnalyseMonthlyCompareModel>`]**   | **`monthlyCompareData`**() |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **[`List<PeriodicProvisionReportModel>`]** | **`periodicProvisions`**() |             |        | ![Method added to public class] |
| Added  | **`final`** **`public`** |          | **[`String`]**                             | **`toString`**()           |             |        | ![Method added to public class] |

___

<a id="user-content-com.moe.myfamilybudget.domain.analysis.model.monthlyprovisionstatusmodel"></a>
### `com.moe.myfamilybudget.domain.analysis.model.MonthlyProvisionStatusModel`

- [X] Binary-compatible
- [X] Source-compatible
- [X] Serialization-compatible

| Status | Modifiers                | Type      | Name                              | Extends        | JDK        | Serialization       | Compatibility Changes |
|--------|--------------------------|-----------|-----------------------------------|----------------|------------|---------------------|-----------------------|
| Added  | **`final`** **`public`** | **Class** | **`MonthlyProvisionStatusModel`** | **[`Record`]** | **JDK 21** | ![Not serializable] | ![No changes]         |


#### Constructors

| Status | Modifiers    | Generics | Constructor | Annotations | Throws | Compatibility Changes |
|--------|--------------|----------|-------------|-------------|--------|-----------------------|
| Added  | **`public`** |          | **`MonthlyProvisionStatusModel`**([`String`], `boolean`, `boolean`, [`BigDecimal`], [`BigDecimal`], [`BigDecimal`]) |  |  | ![No changes] |


#### Methods

| Status | Modifiers                | Generics | Type               | Method                    | Annotations | Throws | Compatibility Changes |
|--------|--------------------------|----------|--------------------|---------------------------|-------------|--------|-----------------------|
| Added  | **`public`**             |          | **[`BigDecimal`]** | **`cumulativeBalance`**() |             |        | ![Method added to public class] |
| Added  | **`final`** **`public`** |          | **`boolean`**      | **`equals`**([`Object`])  |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **[`BigDecimal`]** | **`expenseAmount`**()     |             |        | ![Method added to public class] |
| Added  | **`final`** **`public`** |          | **`int`**          | **`hashCode`**()          |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **`boolean`**      | **`isDueMonth`**()        |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **[`String`]**     | **`monthISO`**()          |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **[`BigDecimal`]** | **`provisionAmount`**()   |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **`boolean`**      | **`provisioned`**()       |             |        | ![Method added to public class] |
| Added  | **`final`** **`public`** |          | **[`String`]**     | **`toString`**()          |             |        | ![Method added to public class] |

___

<a id="user-content-com.moe.myfamilybudget.domain.analysis.model.periodicprovisionreportmodel"></a>
### `com.moe.myfamilybudget.domain.analysis.model.PeriodicProvisionReportModel`

- [X] Binary-compatible
- [X] Source-compatible
- [X] Serialization-compatible

| Status | Modifiers                | Type      | Name                               | Extends        | JDK        | Serialization       | Compatibility Changes |
|--------|--------------------------|-----------|------------------------------------|----------------|------------|---------------------|-----------------------|
| Added  | **`final`** **`public`** | **Class** | **`PeriodicProvisionReportModel`** | **[`Record`]** | **JDK 21** | ![Not serializable] | ![No changes]         |


#### Constructors

| Status | Modifiers    | Generics | Constructor | Annotations | Throws | Compatibility Changes |
|--------|--------------|----------|-------------|-------------|--------|-----------------------|
| Added  | **`public`** |          | **`PeriodicProvisionReportModel`**([`String`], [`String`], [`BigDecimal`], [`BigDecimal`], [`List<Integer>`], [`List<MonthlyProvisionStatusModel>`], [`BigDecimal`]) |  |  | ![No changes] |


#### Methods

| Status | Modifiers                | Generics | Type                                      | Method                      | Annotations | Throws | Compatibility Changes |
|--------|--------------------------|----------|-------------------------------------------|-----------------------------|-------------|--------|-----------------------|
| Added  | **`public`**             |          | **[`BigDecimal`]**                        | **`amountPerOccurrence`**() |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **[`BigDecimal`]**                        | **`currentBalance`**()      |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **[`List<Integer>`]**                     | **`dueMonths`**()           |             |        | ![Method added to public class] |
| Added  | **`final`** **`public`** |          | **`boolean`**                             | **`equals`**([`Object`])    |             |        | ![Method added to public class] |
| Added  | **`final`** **`public`** |          | **`int`**                                 | **`hashCode`**()            |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **[`String`]**                            | **`label`**()               |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **[`String`]**                            | **`lineId`**()              |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **[`BigDecimal`]**                        | **`monthlyRate`**()         |             |        | ![Method added to public class] |
| Added  | **`public`**             |          | **[`List<MonthlyProvisionStatusModel>`]** | **`monthlyStatuses`**()     |             |        | ![Method added to public class] |
| Added  | **`final`** **`public`** |          | **[`String`]**                            | **`toString`**()            |             |        | ![Method added to public class] |


</details>


> [!WARNING]
>
> All missing classes, i.e. superclasses and interfaces that could not be found on the classpath were ignored.
>
> Hence changes caused by these superclasses and interfaces are not reflected in the output.

___

*Generated on: 2026-11-28 12:10:14.279+0100*.

[Method added to public class]: https://img.shields.io/badge/Method_added_to_public_class-yellow "Method added to public class"
[No changes]: https://img.shields.io/badge/No_changes-green "No changes"
[Not serializable]: https://img.shields.io/badge/Not_serializable-green "Not serializable"
[`AnalyseInput`]: # "com.moe.myfamilybudget.domain.analysis.calculation.AnalyseInput"
[`AnalyseKpiModel`]: # "com.moe.myfamilybudget.domain.analysis.model.AnalyseKpiModel"
[`AnalyseResultModel`]: # "com.moe.myfamilybudget.domain.analysis.model.AnalyseResultModel"
[`AnalysisPeriod`]: # "com.moe.myfamilybudget.domain.analysis.calculation.AnalysisPeriod"
[`BigDecimal`]: # "java.math.BigDecimal"
[`List<AnalyseCategorySummaryModel>`]: # "java.util.List<com.moe.myfamilybudget.domain.analysis.model.AnalyseCategorySummaryModel>"
[`List<AnalyseDriftRowModel>`]: # "java.util.List<com.moe.myfamilybudget.domain.analysis.model.AnalyseDriftRowModel>"
[`List<AnalyseLandingRowModel>`]: # "java.util.List<com.moe.myfamilybudget.domain.analysis.model.AnalyseLandingRowModel>"
[`List<AnalyseMonthlyCompareModel>`]: # "java.util.List<com.moe.myfamilybudget.domain.analysis.model.AnalyseMonthlyCompareModel>"
[`List<AnalysisBudgetLine>`]: # "java.util.List<com.moe.myfamilybudget.domain.analysis.calculation.AnalysisBudgetLine>"
[`List<AnalysisCategory>`]: # "java.util.List<com.moe.myfamilybudget.domain.analysis.calculation.AnalysisCategory>"
[`List<AnalysisMatching>`]: # "java.util.List<com.moe.myfamilybudget.domain.analysis.calculation.AnalysisMatching>"
[`List<AnalysisPendingOperation>`]: # "java.util.List<com.moe.myfamilybudget.domain.analysis.calculation.AnalysisPendingOperation>"
[`List<AnalysisProvision>`]: # "java.util.List<com.moe.myfamilybudget.domain.analysis.calculation.AnalysisProvision>"
[`List<AnalysisTransaction>`]: # "java.util.List<com.moe.myfamilybudget.domain.analysis.calculation.AnalysisTransaction>"
[`List<BudgetLineKind>`]: # "java.util.List<com.moe.myfamilybudget.domain.analysis.calculation.BudgetLineKind>"
[`List<Integer>`]: # "java.util.List<java.lang.Integer>"
[`List<Link>`]: # "java.util.List<com.moe.myfamilybudget.domain.analysis.calculation.AnalysisMatching$Link>"
[`List<MonthlyBudgetLines>`]: # "java.util.List<com.moe.myfamilybudget.domain.analysis.calculation.MonthlyBudgetLines>"
[`List<MonthlyProvisionStatusModel>`]: # "java.util.List<com.moe.myfamilybudget.domain.analysis.model.MonthlyProvisionStatusModel>"
[`List<PeriodicProvisionReportModel>`]: # "java.util.List<com.moe.myfamilybudget.domain.analysis.model.PeriodicProvisionReportModel>"
[`List<Split>`]: # "java.util.List<com.moe.myfamilybudget.domain.analysis.calculation.AnalysisTransaction$Split>"
[`List<String>`]: # "java.util.List<java.lang.String>"
[`LocalDate`]: # "java.time.LocalDate"
[`Object`]: # "java.lang.Object"
[`Record`]: # "java.lang.Record"
[`String`]: # "java.lang.String"
[com.moe.myfamilybudget.domain.analysis.calculation.AnalyseCalculationService]: #user-content-com.moe.myfamilybudget.domain.analysis.calculation.analysecalculationservice
[com.moe.myfamilybudget.domain.analysis.calculation.AnalyseInput]: #user-content-com.moe.myfamilybudget.domain.analysis.calculation.analyseinput
[com.moe.myfamilybudget.domain.analysis.calculation.AnalysisBudgetLine]: #user-content-com.moe.myfamilybudget.domain.analysis.calculation.analysisbudgetline
[com.moe.myfamilybudget.domain.analysis.calculation.AnalysisCategory]: #user-content-com.moe.myfamilybudget.domain.analysis.calculation.analysiscategory
[com.moe.myfamilybudget.domain.analysis.calculation.AnalysisMatching]: #user-content-com.moe.myfamilybudget.domain.analysis.calculation.analysismatching
[com.moe.myfamilybudget.domain.analysis.calculation.AnalysisMatching$Link]: #user-content-com.moe.myfamilybudget.domain.analysis.calculation.analysismatching$link
[com.moe.myfamilybudget.domain.analysis.calculation.AnalysisPendingOperation]: #user-content-com.moe.myfamilybudget.domain.analysis.calculation.analysispendingoperation
[com.moe.myfamilybudget.domain.analysis.calculation.AnalysisPeriod]: #user-content-com.moe.myfamilybudget.domain.analysis.calculation.analysisperiod
[com.moe.myfamilybudget.domain.analysis.calculation.AnalysisProvision]: #user-content-com.moe.myfamilybudget.domain.analysis.calculation.analysisprovision
[com.moe.myfamilybudget.domain.analysis.calculation.AnalysisRealAverage]: #user-content-com.moe.myfamilybudget.domain.analysis.calculation.analysisrealaverage
[com.moe.myfamilybudget.domain.analysis.calculation.AnalysisTransaction]: #user-content-com.moe.myfamilybudget.domain.analysis.calculation.analysistransaction
[com.moe.myfamilybudget.domain.analysis.calculation.AnalysisTransaction$Split]: #user-content-com.moe.myfamilybudget.domain.analysis.calculation.analysistransaction$split
[com.moe.myfamilybudget.domain.analysis.calculation.BudgetLineKind]: #user-content-com.moe.myfamilybudget.domain.analysis.calculation.budgetlinekind
[com.moe.myfamilybudget.domain.analysis.calculation.MonthlyBudgetLines]: #user-content-com.moe.myfamilybudget.domain.analysis.calculation.monthlybudgetlines
[com.moe.myfamilybudget.domain.analysis.model.AnalyseCategorySummaryModel]: #user-content-com.moe.myfamilybudget.domain.analysis.model.analysecategorysummarymodel
[com.moe.myfamilybudget.domain.analysis.model.AnalyseDriftRowModel]: #user-content-com.moe.myfamilybudget.domain.analysis.model.analysedriftrowmodel
[com.moe.myfamilybudget.domain.analysis.model.AnalyseKpiModel]: #user-content-com.moe.myfamilybudget.domain.analysis.model.analysekpimodel
[com.moe.myfamilybudget.domain.analysis.model.AnalyseLandingRowModel]: #user-content-com.moe.myfamilybudget.domain.analysis.model.analyselandingrowmodel
[com.moe.myfamilybudget.domain.analysis.model.AnalyseMonthlyCompareModel]: #user-content-com.moe.myfamilybudget.domain.analysis.model.analysemonthlycomparemodel
[com.moe.myfamilybudget.domain.analysis.model.AnalyseResultModel]: #user-content-com.moe.myfamilybudget.domain.analysis.model.analyseresultmodel
[com.moe.myfamilybudget.domain.analysis.model.MonthlyProvisionStatusModel]: #user-content-com.moe.myfamilybudget.domain.analysis.model.monthlyprovisionstatusmodel
[com.moe.myfamilybudget.domain.analysis.model.PeriodicProvisionReportModel]: #user-content-com.moe.myfamilybudget.domain.analysis.model.periodicprovisionreportmodel
