# Laboratory Work No. 5 Report
## Iterative Processing of Sequences

**Course:** Object-Oriented Programming in Java – Part 1  
**Laboratory Work:** No. 5 – Iterative Processing of Sequences  
**Student:** [ILIYAS DERFOUFI]  
**Group:** [КН-925і.е]  
**Assigned Variant:** 10  
**Programming Language:** Java  
**JDK Version:** 21  
**Academic Institution:** National Technical University "Kharkiv Polytechnic Institute"  
**Academic Year:** 2026

---

## 1. Environment Setup

The laboratory work was implemented using Java Development Kit (JDK) 21.

The source code is stored in the required package and directory structure:

```text
src/
└── main/
    └── java/
        └── ua/
            └── khpi/
                └── oop1/
                    └── lab05/
                        └── Main.java
```

The package declaration used in the source file is:

```java
package ua.khpi.oop1.lab05;
```

The program was compiled and executed manually from the command line using `javac` and `java`, as required for Laboratory Works 1–9.

**Compilation command:**

```bash
javac -encoding UTF-8 -d out src/main/java/ua/khpi/oop1/lab05/Main.java
```

**Execution command:**

```bash
java -cp out ua.khpi.oop1.lab05.Main
```

The compiled `.class` files are stored in the `out/` directory.

**Development environment:**
- Operating System: [Windows]
- JDK: Java SE 21
- Git version: [2.55.0.windows.5]

---

## 2. Purpose

The purpose of this laboratory work is to study iterative processing of sequences and develop an understanding of loop state, iteration, update operations, and termination conditions.

The assigned task involves processing the decimal digits of a non-negative integer using a loop.

The program must:
- Count the even decimal digits.
- Count the odd decimal digits.
- Reverse the order of the decimal digits to form a new number.
- Handle zero as a special boundary case.
- Validate the input according to the specified numerical range.

---

## 3. Required Level: Main Variant 10

### 3.1 Problem Statement

According to Variant 10, the input is a non-negative integer not greater than `999,999,999`.

The program must count its even and odd decimal digits and reverse their order to form a number.

For an input equal to zero, the required output is:
- Even digits: 1
- Odd digits: 0
- Reversed number: 0

### 3.2 Input Constraints

The valid input range is:

\[
0 untill 999999999
\]

The program checks the input before starting the calculation.

Values below zero or above the maximum permitted value are rejected, and the user is asked to enter another number.

### 3.3 Expected Output

For a valid input, the program displays three results:

1. The number of even decimal digits.
2. The number of odd decimal digits.
3. The reversed number.

For example, given the input:

```text
123456
```

The expected result is:

```text
Even = 3
Odd = 3
Reverse number = 654321
```

---

## 4. Advanced Level: Assigned Problem B (Optional)

Variant 10 is an even-numbered variant. According to the laboratory instructions, the corresponding optional advanced assignment is Problem B.

**Status:** NOT IMPLEMENTED 

If the advanced assignment is completed, describe its implementation, algorithm, input constraints, and verification results in this section.

If it is not completed, retain this section to indicate that the optional advanced level was not included in the submission.

---

## 5. Problem Analysis

The main task is to process the digits of an integer without using arrays or collections.

The algorithm processes the number from right to left.

The last decimal digit is extracted using the remainder operator `% 10`.

After processing the digit, integer division by 10 removes the last digit from the original number.

The algorithm repeats these operations until the remaining number becomes zero.

### 5.1 Digit Extraction

The expression:

```java
int digit = number % 10;
```

extracts the last decimal digit.

For example:

```text
number = 123456
digit = 123456 % 10 = 6
```

### 5.2 Even and Odd Digit Counting

A digit is even when its remainder after division by 2 is zero.

```java
if (digit % 2 == 0) {
    even++;
} else {
    odd++;
}
```

The variable `even` counts even digits, while `odd` counts odd digits.

### 5.3 Number Reversal

The reversed number is constructed using:

```java
reversed = reversed * 10 + digit;
```

Multiplication by 10 shifts the previously constructed number one decimal position to the left. Adding the extracted digit places the new digit at the end.

For example:

```text
Initial reversed = 0

After digit 6: reversed = 6
After digit 5: reversed = 65
After digit 4: reversed = 654
```

The same operation continues until all digits have been processed.

### 5.4 Removing the Processed Digit

The expression:

```java
number = number / 10;
```

removes the last digit because integer division discards the fractional part.

For example:

```text
123456 / 10 = 12345
```

This operation allows the loop to progress towards its termination condition.

---

## 6. Class Structure

The implementation uses one Java class named `Main`.

The class contains two methods:

### 6.1 main() Method

The `main()` method is the program entry point.

Its responsibilities are:
- Create a `Scanner` object.
- Read the user's input.
- Validate the input range.
- Handle the special zero case.
- Call the calculation method.
- Display the returned result.

### 6.2 processNumber() Method

The `processNumber()` method performs the main calculation.

It receives the input integer as a parameter and processes its digits.

It uses the following variables:

| Variable | Type | Purpose |
|---|---|---|
| `number` | int | Remaining number to process |
| `digit` | int | Currently extracted digit |
| `even` | int | Count of even digits |
| `odd` | int | Count of odd digits |
| `reversed` | int | Number constructed in reverse order |

The method returns the calculated result to the calling method.

---

## 7. Algorithms and Program Description

### 7.1 Loop Selection

A `while` loop was selected because the number of iterations depends on the number of decimal digits in the input.

The number of iterations is not explicitly specified in advance.

The loop continues while the remaining number is greater than zero.

```java
while (number > 0) {
    // Process the current digit
}
```

### 7.2 Initial State

Before the loop starts, the counters and reversed-number accumulator are initialized:

```java
int even = 0;
int odd = 0;
int reversed = 0;
```

Both counters start at zero because no digits have been processed yet.

The reversed-number accumulator also starts at zero.

### 7.3 Update Step

During each iteration:
1. Extract the last digit.
2. Determine whether it is even or odd.
3. Increment the corresponding counter.
4. Add the digit to the reversed number.
5. Remove the processed digit from the original number.

### 7.4 Termination Condition

The loop terminates when:

```java
number > 0
```

becomes false.

After each iteration, integer division by 10 reduces the remaining number.

Eventually, the number becomes zero, and the loop stops.

### 7.5 Special Case: Zero

When the original input is zero, the loop condition is false immediately.

Therefore, the program handles zero separately to produce the required result:

```text
Even = 1
Odd = 0
Reverse number = 0
```

### 7.6 Iteration Trace

The following example demonstrates the internal state changes when processing the input `123456`.

**[![Iteration Trace Table](assets/iteration-trace.jpg)]**

*Suggested image filename: `iteration-trace.png`*

The trace records:
- Iteration number.
- Number before processing.
- Extracted digit.
- Even-digit counter.
- Odd-digit counter.
- Reversed number.
- Number after processing.

The trace demonstrates six consecutive iterations.

At the end of the sixth iteration, the remaining number becomes zero and the loop terminates.

---

## 8. Testing and Dataset Design

The program was tested using typical, boundary, and invalid input values.

The expected results were compared with the actual results displayed by the program.

### 8.1 Test Cases

| Test | Input | Expected Result |
|---|---:|---|
| Typical input | 123456 | Even = 3, Odd = 3, Reverse = 654321 |
| Lower boundary | 0 | Even = 1, Odd = 0, Reverse = 0 |
| Upper boundary | 999999999 | Even = 0, Odd = 9, Reverse = 999999999 |
| Invalid input | -5 | Input rejected |
| Invalid input | 1000000000 | Input rejected |

### 8.2 Actual Results

The program was executed with the test values listed above.

The user interface displayed the corresponding results, and the invalid numerical values were rejected by the input-validation loop.

**![typical](assets/typical.png)

*Suggested filename: `test-typical.png`*

**![zero](assets/boundry.png)

*Suggested filename: `test-zero.png`*

**![zero](assets/boundry1.png)

*Suggested filename: `test-upper-boundary.png`*

**![negative](assets/invalid.png)

*Suggested filename: `test-negative.png`*

### 8.3 Test Verification

The test cases cover:
- A typical multi-digit input.
- The special zero case.
- The maximum permitted input.
- A negative value outside the permitted range.
- A value exceeding the maximum permitted range.

**Verification status:** [CONFIRM THAT ALL ACTUAL RESULTS MATCHED THE EXPECTED RESULTS]

---

## 9. Conclusions

In this laboratory work, an iterative algorithm for processing decimal digits was implemented using Java.

The program validates the input, counts even and odd digits, and constructs the reversed number using arithmetic operations.

A `while` loop was used to process the digits sequentially without arrays or collections.

The implementation also demonstrates how loop variables change during each iteration and how the termination condition is reached.

The program was tested with typical, boundary, and invalid numerical inputs.

This laboratory work provided practical experience with:
- Iterative processing using `while`.
- Remainder and integer division operators.
- Counters and accumulators.
- Input validation.
- Method calls and returned values.
- Loop tracing and result verification.

---

## 10. Git and GitHub Submission

**Repository:** [https://github.com/iliyasderfoufi-pixel/derfoufi-khpi-oop-java-1]

**Branch:** `lab05`

**Source directory:**

```text
src/main/java/ua/khpi/oop1/lab05/
```

**Report location:**

```text
docs/lab05/REPORT.md
```

**Trace and test images:**

```text
docs/lab05/assets/
```


The laboratory work should be submitted through a Pull Request from the `lab05` branch to the `main` branch, following the instructor's Git workflow.

