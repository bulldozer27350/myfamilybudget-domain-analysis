
# Compatibility Report

![semver MINOR](https://img.shields.io/badge/semver-MINOR-orange?logo=semver "semver MINOR")

## Summary

> [!WARNING]
>
> Compatible changes found while checking backward compatibility of version `0.0.2-SNAPSHOT` with the previous version `unknown`.

<details markdown="1">
<summary>Expand to see options used.</summary>

- **Report only summary**: No
- **Report only changes**: Yes
- **Report only binary-incompatible changes**: No
- **Access modifier filter**: `PROTECTED`
- **Old archives**:
- **New archives**:
  - ![analysis-core 0.0.2-SNAPSHOT](https://img.shields.io/badge/analysis_core-0.0.2_SNAPSHOT-blue "analysis-core 0.0.2-SNAPSHOT")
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

| Status | Type | Serialization       | Compatibility Changes |
|--------|------|---------------------|-----------------------|
| Added  | [com.moe.myfamilybudget.domain.analysis.core.DefaultAnalyseCalculationService] | ![Not serializable] | ![Interface added] ![Method added to public class] |

<details markdown="1">
<summary>Expand for details.</summary>

___

<a id="user-content-com.moe.myfamilybudget.domain.analysis.core.defaultanalysecalculationservice"></a>
### `com.moe.myfamilybudget.domain.analysis.core.DefaultAnalyseCalculationService`

- [X] Binary-compatible
- [X] Source-compatible
- [X] Serialization-compatible

| Status | Modifiers                | Type      | Name                                   | Extends        | JDK        | Serialization       | Compatibility Changes |
|--------|--------------------------|-----------|----------------------------------------|----------------|------------|---------------------|-----------------------|
| Added  | **`final`** **`public`** | **Class** | **`DefaultAnalyseCalculationService`** | **[`Object`]** | **JDK 21** | ![Not serializable] | ![Interface added]    |


#### Implemented Interfaces

| Status | Interface                         | Compatibility Changes |
|--------|-----------------------------------|-----------------------|
| Added  | **[`AnalyseCalculationService`]** | ![No changes]         |


#### Constructors

| Status | Modifiers    | Generics | Constructor                              | Annotations | Throws | Compatibility Changes |
|--------|--------------|----------|------------------------------------------|-------------|--------|-----------------------|
| Added  | **`public`** |          | **`DefaultAnalyseCalculationService`**() |             |        | ![No changes]         |


#### Methods

| Status | Modifiers    | Generics | Type                       | Method                                 | Annotations | Throws | Compatibility Changes |
|--------|--------------|----------|----------------------------|----------------------------------------|-------------|--------|-----------------------|
| Added  | **`public`** |          | **[`AnalyseResultModel`]** | **`computeAnalyse`**([`AnalyseInput`]) |             |        | ![Method added to public class] |


</details>


> [!WARNING]
>
> All missing classes, i.e. superclasses and interfaces that could not be found on the classpath were ignored.
>
> Hence changes caused by these superclasses and interfaces are not reflected in the output.

___

*Generated on: 2026-11-28 11:55:19.383+0100*.

[Interface added]: https://img.shields.io/badge/Interface_added-orange "Interface added"
[Method added to public class]: https://img.shields.io/badge/Method_added_to_public_class-yellow "Method added to public class"
[No changes]: https://img.shields.io/badge/No_changes-green "No changes"
[Not serializable]: https://img.shields.io/badge/Not_serializable-green "Not serializable"
[`AnalyseCalculationService`]: # "com.moe.myfamilybudget.domain.analysis.calculation.AnalyseCalculationService"
[`AnalyseInput`]: # "com.moe.myfamilybudget.domain.analysis.calculation.AnalyseInput"
[`AnalyseResultModel`]: # "com.moe.myfamilybudget.domain.analysis.model.AnalyseResultModel"
[`Object`]: # "java.lang.Object"
[com.moe.myfamilybudget.domain.analysis.core.DefaultAnalyseCalculationService]: #user-content-com.moe.myfamilybudget.domain.analysis.core.defaultanalysecalculationservice
