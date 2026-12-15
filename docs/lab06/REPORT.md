# Laboratory Work 6 Report

**Course:** Object-Oriented Programming in Java – Part 1  
**Laboratory Work:** No. 6 – Decomposing a Console Program into Methods  
**Variant:** 10  
**Student:** [ILIYAS DERFOUFI]  
**Group:** [ КН-925і.е]  
**Date:** [12/15/26]

---

## 1. Environment setup

Complete this section with the environment you actually used.

| Component | Version / Details |
|---|---|
| Operating system | [Your operating system] |
| Java Development Kit | JDK 21 – [Exact version] |
| Programming language | Java |
| IDE | [IntelliJ IDEA version / other] |
| Version control | Git – [Exact version] |
| Repository | [https://github.com/iliyasderfoufi-pixel/derfoufi-khpi-oop-java-1] |
| Working branch | `lab06` |

The project follows the required package structure:

`src/main/java/ua/khpi/oop1/lab06/`

The Java source file is `Main.java`, and its package declaration is:

`ua.khpi.oop1.lab06`

Compilation and execution are performed using the Java command-line tools. Compiled `.class` files are placed in the `out/` directory, which is not included in version control.

## 2. Purpose

The purpose of this laboratory work is to practice decomposing a console application into separate methods with clearly defined responsibilities, parameters, and return values.

The work focuses on separating input, validation, calculation, and presentation. It also requires checking the numerical calculations independently of console input and output.

## 3. Required-level assignment (task description)

**Variant 10 – Temperature conversion**

The task is to develop a console application that converts temperatures between three measurement units:

- Celsius (°C)
- Fahrenheit (°F)
- Kelvin (K)

The application must allow the user to select the original temperature unit, enter a temperature, and select the target unit.

The program must use separate methods for the conversion operations and reject temperatures below absolute zero.

The absolute-zero limits are:

| Unit | Minimum valid temperature |
|---|---:|
| Celsius | −273.15 °C |
| Fahrenheit | −459.67 °F |
| Kelvin | 0 K |

## 4. Problem analysis

The application receives three main inputs:

1. The original temperature unit.
2. The numerical temperature value.
3. The target temperature unit.

Before performing a conversion, the program must verify that both selected units are supported and that the input temperature is valid for its original unit.

The input temperature must also be a finite numerical value. Values such as `NaN`, `Infinity`, and `-Infinity` must be rejected.

If the original and target units are identical, the program reports that no conversion is required.

The conversion result must be finite before it is displayed.

### Conversion formulas

The implementation uses the following formulas:

**Celsius to Fahrenheit**

`F = C × 9 / 5 + 32`

**Fahrenheit to Celsius**

`C = (F − 32) × 5 / 9`

**Celsius to Kelvin**

`K = C + 273.15`

**Kelvin to Celsius**

`C = K − 273.15`

Conversions between other units can be performed through the Celsius conversion method.

## 5. Class structure

The application is implemented in one Java class:

`Main`

The methods are organized according to their responsibilities.

| Method | Responsibility |
|---|---|
| `inputUnit(Scanner scanner)` | Reads the original temperature unit. |
| `inputTemperature(Scanner scanner)` | Reads the temperature value. |
| `convertTo(Scanner scanner)` | Reads the target temperature unit. |
| `isValidTemperature(double temperature, int unit)` | Checks whether the input is finite and above the absolute-zero limit. |
| `convertToCelsius(int unit, double temperature)` | Converts the input value to Celsius. |
| `convertToFahrenheit(int unit, double temperature)` | Converts the input value to Fahrenheit. |
| `convertToKelvin(int unit, double temperature)` | Converts the input value to Kelvin. |
| `displayResult(double result, int convert)` | Displays the converted temperature with its unit. |
| `main(String[] args)` | Controls the execution sequence and coordinates the methods. |

A single `Scanner` instance is created in `main()` and passed to the input methods as a parameter.

## 6. Algorithms and program description

The program follows this execution sequence:

1. Create a `Scanner` object for reading console input.
2. Read the original temperature unit.
3. Read the temperature value.
4. Read the target temperature unit.
5. Check whether both unit selections are valid.
6. Validate the input temperature, including its finite numerical value and absolute-zero limit.
7. Check whether the original and target units are identical.
8. Call the appropriate conversion method.
9. Check whether the calculated result is finite.
10. Display the result with the correct temperature unit.

The `main()` method coordinates these operations, while the separate methods perform input, validation, calculation, and presentation.

### Validation and error handling

The program uses early `return` statements in `main()` when an invalid condition is detected. This prevents the application from continuing to a conversion operation when its input is not valid.

The validation method returns a Boolean value:

- `true` – the input temperature is valid.
- `false` – the input temperature is invalid.

## 7. Testing and dataset design

Testing must cover typical conversions, boundary values, invalid temperatures, and direct calls to the calculation and validation methods without console input.

**Important:** Fill in the Actual and Status columns only after running the tests and observing the real output.

### 7.1 Conversion tests

| No. | Input | Expected result | Actual result | Status |
|---:|---|---|---|---|
| 1 | 0 °C → °F | 32 °F | [Actual] | [PASS/FAIL] |
| 2 | 25 °C → K | 298.15 K | [Actual] | [PASS/FAIL] |
| 3 | 32 °F → °C | 0 °C | [Actual] | [PASS/FAIL] |
| 4 | 32 °F → K | 273.15 K | [Actual] | [PASS/FAIL] |
| 5 | 300 K → °C | 26.85 °C | [Actual] | [PASS/FAIL] |
| 6 | 273.15 K → °F | 32 °F | [Actual] | [PASS/FAIL] |

**Screenshot 1 – Conversion tests**

[Insert screenshot of the direct conversion-method tests here.]

Suggested image path:

`docs/lab06/assets/test-conversions.png`

![Conversion tests](assets/C%20to%20F%20.png)
![Conversion tests](assets/C%20TO%20K%20.png)
![Conversion tests](assets/F%20to%20C.png)
![Conversion tests](assets/F%20to%20K.png)
![Conversion tests](assets/K%20to%20C.png)
![Conversion tests](assets/K%20to%20F%20.png)


### 7.2 Boundary-value tests

| No. | Input | Expected result | Actual result | Status |
|---:|---|---|---|---|
| 1 | −273.15 °C | Valid | [Actual] | [PASS/FAIL] |
| 2 | −274 °C | Rejected | [Actual] | [PASS/FAIL] |
| 3 | −459.67 °F | Valid | [Actual] | [PASS/FAIL] |
| 4 | −460 °F | Rejected | [Actual] | [PASS/FAIL] |
| 5 | 0 K | Valid | [Actual] | [PASS/FAIL] |
| 6 | −1 K | Rejected | [Actual] | [PASS/FAIL] |

**Screenshot 2 – Absolute-zero validation**

[Insert screenshot showing the boundary-value validation tests here.]

Suggested image path:

`docs/lab06/assets/test-boundaries.png`

![Boundary validation tests](assets/1.png)
![Boundary validation tests](assets/2.png)
![Boundary validation tests](assets/3.png)
![Boundary validation tests](assets/4.png)
![Boundary validation tests](assets/5.png)
![Boundary validation tests](assets/6.png)

### 7.3 Invalid numerical values

| No. | Input | Expected result | Actual result | Status |
|---:|---|---|---|---|
| 1 | `NaN` | Rejected | [Actual] | [PASS/FAIL] |
| 2 | `Infinity` | Rejected | [Actual] | [PASS/FAIL] |
| 3 | `-Infinity` | Rejected | [Actual] | [PASS/FAIL] |

**Screenshot 3 – Invalid numerical values**

[Insert screenshot showing the rejection of non-finite numerical values here.]

Suggested image path:

`docs/lab06/assets/test-invalid-values.png`

![Invalid numerical values](assets/test-invalid-values.png)

### 7.4 Console application tests

Test the complete application through the console, including:

- A normal conversion.
- An invalid unit selection.
- A temperature below absolute zero.
- Selecting the same original and target unit.
- A valid conversion with the correct displayed unit.

**Screenshot 4 – Complete program execution**

[Insert screenshot of the running console application here.]

Suggested image path:

`docs/lab06/assets/program-execution.png`

![Program execution](assets/K%20to%20F%20.png)

### 7.5 Testing summary

Complete this paragraph after running your tests:

The conversion methods were checked using direct method calls without console input. The tests included typical conversion values, absolute-zero boundaries, and invalid numerical values. The complete console application was also executed to verify the interaction between input, validation, calculation, and presentation.

**Actual testing outcome:** [Summarize which tests passed, which failed, and any corrections made.]

## 8. Conclusions

Complete this section in your own words after verifying the final implementation.

In your conclusion, describe:

- How the application was decomposed into methods.
- How parameters and return values are used to transfer data between methods.
- How input validation prevents invalid temperatures from being converted.
- How direct method calls helped verify the numerical calculations independently of console input.
- What you learned about method responsibilities and program structure during this laboratory work.

## 9. Git and GitHub submission

| Item | Information |
|---|---|
| Repository | [GitHub repository URL] |
| Working branch | `lab06` |
| Report location | `docs/lab06/REPORT.md` |
| Pull Request | [Pull Request URL] |
| Merge status | [Pending / Merged, according to instructor's procedure] |

The source code and report should be committed to the `lab06` branch. The report must also be linked from the repository's root `README.md`.

Compiled files, generated IDE files, and other unnecessary generated files must not be included in the repository.

---

**End of report**