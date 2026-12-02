# Laboratory Work No. 4 Report
## Branching Algorithms – Part Tolerance

**Student:** [ILIYAS DERFOUFI]  
**Group:** [КН-925і.е]  
**Variant:** 10 – Part Tolerance  
**Course:** Object-Oriented Programming in Java  
**Repository:** [https://github.com/iliyasderfoufi-pixel/derfoufi-khpi-oop-java-1]  
**Branch:** `lab04`
---

# 1. Purpose

The purpose of this laboratory work is to develop and test a Java program that classifies a measured value according to a nominal value and its lower and upper tolerances.

The laboratory work focuses on conditional statements, validation of numeric inputs, decision-making algorithms, boundary testing, and debugging using IntelliJ IDEA.

# 2. Assignment Description

**Variant 10 – Part Tolerance**

The program receives four input values:

- `nominal` – the nominal value.
- `measured` – the measured value.
- `lowerTolerance` – the allowed deviation below the nominal value.
- `upperTolerance` – the allowed deviation above the nominal value.

The program calculates two limits:

```java
low = nominal - lowerTolerance;
high = nominal + upperTolerance;
```

The measured value is classified according to the following rules:

- `below` – if the measured value is less than the lower limit.
- `accepted` – if the measured value is within the allowed interval, including both boundaries.
- `above` – if the measured value is greater than the upper limit.
- `invalid` – if an input is NaN, infinite, a tolerance is negative, or a calculated limit is infinite.

# 3. Problem Analysis

## 3.1 Input Variables

| Variable | Data Type | Description |
|---|---|---|
| `nominal` | `double` | Nominal reference value |
| `measured` | `double` | Actual measured value |
| `lowerTolerance` | `double` | Allowed deviation below nominal |
| `upperTolerance` | `double` | Allowed deviation above nominal |
| `low` | `double` | Calculated lower limit |
| `high` | `double` | Calculated upper limit |

## 3.2 Calculated Limits

The lower and upper limits are calculated using:

```java
low = nominal - lowerTolerance;
high = nominal + upperTolerance;
```

The accepted interval is:

```text
low <= measured <= high
```

Both boundaries are inclusive. Therefore, a measured value equal to either limit is classified as `accepted`.

## 3.3 Input Validation

The input values must satisfy the following requirements:

1. All input values must be finite.
2. NaN values are not accepted.
3. Infinite values are not accepted.
4. Both tolerances must be non-negative.
5. The calculated lower and upper limits must also be finite.

If any of these requirements is violated, the result is `invalid`.

# 4. Decision Table

The following decision table represents the priority of the conditions used by the program.

![Decisiontable](assets/decisiontable.png)

The decision rules are evaluated in the following priority order:

1. Check whether the input values are valid.
2. Check whether either calculated limit is infinite.
3. Check whether the measured value is below the lower limit.
4. Check whether the measured value is above the upper limit.
5. If none of the previous conditions is true, the result is accepted.

# 5. Flowchart

The flowchart illustrates the execution sequence of the classification algorithm, including input validation, limit verification, and the final classification.

![Flowchart](assets/flowchart.jpg)
The flowchart follows the same decision order as the Java implementation.

# 6. Class Structure

The program is implemented in one Java class:

**Class:** `DecisionController`  
**Package:** `ua.khpi.oop1.lab04`

Source file location:

```text
src/main/java/ua/khpi/oop1/lab04/DecisionController.java
```

The program uses the `main` method as its entry point.

The implementation contains manually defined test datasets. Each dataset assigns different values to the input variables and executes the classification conditions.

# 7. Algorithm and Program Description

The algorithm performs the following operations:

1. Assign values to the input variables.
2. Calculate the lower and upper limits.
3. Validate the input values.
4. Verify that the calculated limits are finite.
5. Compare the measured value with the lower limit.
6. Compare the measured value with the upper limit.
7. Display the corresponding classification result.

## 7.1 Conditional Statements

The program uses an `if – else if – else` structure to classify the measured value.

The first condition checks invalid input values. The next condition checks whether the calculated limits are infinite.

After validation, the program compares the measured value with the two limits.

The final `else` represents the accepted category because all previous conditions have been evaluated as false.

## 7.2 Use of Switch

A `switch` statement is not necessary for this assignment because the classification is based on numerical comparisons and intervals rather than a single discrete key.

# 8. Compilation and Execution

The program was compiled and executed manually using the Java Development Kit.

The following commands were used from the project root directory.

### Compilation

```bash
javac -d out src/main/java/ua/khpi/oop1/lab04/DecisionController.java
```

### Execution

```bash
java -cp out ua.khpi.oop1.lab04.DecisionController
```

The program compiled successfully and executed without runtime errors.

The program was also executed in IntelliJ IDEA.

# 9. Testing and Test Results

Ten test cases were prepared to verify the classification rules, boundary conditions, invalid inputs, and arithmetic overflow.

| No. | Test Description | Input Values (Nominal, Measured, Lower, Upper) | Expected Result | Actual Result | Status |
|---:|---|---|---|---|---|
| 1 | Below lower limit | (100, 95, 2, 3) | below | below | PASS |
| 2 | Lower boundary | (100, 98, 2, 3) | accepted | accepted | PASS |
| 3 | Inside interval | (200, 201, 5, 7) | accepted | accepted | PASS |
| 4 | Upper boundary | (150, 158, 4, 8) | accepted | accepted | PASS |
| 5 | Above upper limit | (80, 90, 5, 4) | above | above | PASS |
| 6 | Negative tolerance | (120, 125, -3, 5) | invalid | invalid | PASS |
| 7 | NaN input | (NaN, 50, 2, 3) | invalid | invalid | PASS |
| 8 | Infinite input | (70, +Infinity, 2, 3) | invalid | invalid | PASS |
| 9 | Upper limit overflow | (Double.MAX_VALUE, 10, 0, Double.MAX_VALUE) | invalid | invalid | PASS |
| 10 | Lower limit overflow | (-Double.MAX_VALUE, 10, Double.MAX_VALUE, 0) | invalid | invalid | PASS |

## 9.1 Boundary Testing

The boundary tests confirmed that both endpoints of the accepted interval are included.

For Test 2:

```text
low = 98
measured = 98
```

The result is `accepted` because the measured value is equal to the lower limit.

For Test 4:

```text
high = 158
measured = 158
```

The result is `accepted` because the measured value is equal to the upper limit.

Tests 1 and 5 verified values outside the accepted interval.

## 9.2 Invalid Input Testing

Test 6 verified that a negative tolerance produces `invalid`.

Test 7 verified that NaN input is rejected.

Test 8 verified that an infinite input is rejected.

## 9.3 Overflow Testing

Tests 9 and 10 verified that finite input values can produce infinite calculated limits.

In Test 9, the upper limit becomes positive infinity.

In Test 10, the lower limit becomes negative infinity.

In both cases, the program returns `invalid`.

## 9.4 Testing Summary

All ten test cases produced the expected results.

**Total test cases:** 10  
**Passed:** 10  
**Failed:** 0

# 10. Manual Testing and Debugging

The program was tested using the IntelliJ IDEA debugger.

Breakpoints were placed before conditional statements to inspect the program execution.

The `Step Over` operation was used to follow the conditional sequence and observe how the program selected the appropriate classification.

Typical and boundary datasets were examined, including:

- A measured value below the lower limit.
- A measured value exactly equal to the lower limit.
- A measured value exactly equal to the upper limit.
- A measured value above the upper limit.

The debugger was used to inspect the input variables and calculated limits during execution.

Screenshots showing the debugging process are included in the following directory:

```text
docs/lab04/assets/
```

**Debugging evidence:**

![debgugtest1](assets/debug01.png)
![debgugtest1_02](assets/debug02.png)
![debgugtest1_03](assets/debug03.png)
![debgugtest2](assets/debugtest2.png)
![debgugtest2](assets/debugtest2_02.png)
![debgugtest2](assets/debugtest2_03.png)


# 11. Conclusion

In this laboratory work, a Java program for part tolerance classification was implemented and tested.

The program calculates the lower and upper limits from the nominal value and the specified tolerances. It then classifies the measured value into one of four categories: `below`, `accepted`, `above`, or `invalid`.

The tests confirmed the correct handling of values inside and outside the accepted interval, inclusive boundaries, invalid numeric inputs, negative tolerances, and arithmetic overflow.

The laboratory work provided practical experience with conditional statements, validation, boundary testing, manual compilation, program execution, and debugging in IntelliJ IDEA.

All ten prepared test cases produced the expected results.