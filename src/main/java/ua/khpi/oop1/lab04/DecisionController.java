package ua.khpi.oop1.lab04;

public class DecisionController {

    public static void main(String[] args) {

        double nominal;
        double measured;
        double lowerTolerance;
        double upperTolerance;
        double low;
        double high;

        // Test 1: Below
        System.out.println("Test 1: Below");

        nominal = 100;
        measured = 95;
        lowerTolerance = 2;
        upperTolerance = 3;

        low = nominal - lowerTolerance;
        high = nominal + upperTolerance;

        System.out.println("Nominal: " + nominal);
        System.out.println("Measured: " + measured);
        System.out.println("Low: " + low);
        System.out.println("High: " + high);

        if (Double.isNaN(nominal) || Double.isInfinite(nominal)
                || Double.isNaN(measured) || Double.isInfinite(measured)
                || Double.isNaN(lowerTolerance) || Double.isInfinite(lowerTolerance)
                || Double.isNaN(upperTolerance) || Double.isInfinite(upperTolerance)
                || lowerTolerance < 0 || upperTolerance < 0) {
            System.out.println("Result: invalid");
        } else if (Double.isInfinite(low) || Double.isInfinite(high)) {
            System.out.println("Result: invalid");
        } else {
            if (measured < low) {
                System.out.println("Result: below");
            } else if (measured > high) {
                System.out.println("Result: above");
            } else {
                System.out.println("Result: accepted");
            }
        }

        System.out.println("-------------------------");

        // Test 2: Lower boundary
        System.out.println("Test 2: Lower boundary");

        nominal = 100;
        measured = 98;
        lowerTolerance = 2;
        upperTolerance = 3;

        low = nominal - lowerTolerance;
        high = nominal + upperTolerance;

        System.out.println("Nominal: " + nominal);
        System.out.println("Measured: " + measured);
        System.out.println("Low: " + low);
        System.out.println("High: " + high);

        if (Double.isNaN(nominal) || Double.isInfinite(nominal)
                || Double.isNaN(measured) || Double.isInfinite(measured)
                || Double.isNaN(lowerTolerance) || Double.isInfinite(lowerTolerance)
                || Double.isNaN(upperTolerance) || Double.isInfinite(upperTolerance)
                || lowerTolerance < 0 || upperTolerance < 0) {
            System.out.println("Result: invalid");
        } else if (Double.isInfinite(low) || Double.isInfinite(high)) {
            System.out.println("Result: invalid");
        } else {
            if (measured < low) {
                System.out.println("Result: below");
            } else if (measured > high) {
                System.out.println("Result: above");
            } else {
                System.out.println("Result: accepted");
            }
        }

        System.out.println("-------------------------");

        // Test 3: Accepted
        System.out.println("Test 3: Accepted");

        nominal = 200;
        measured = 201;
        lowerTolerance = 5;
        upperTolerance = 7;

        low = nominal - lowerTolerance;
        high = nominal + upperTolerance;

        System.out.println("Nominal: " + nominal);
        System.out.println("Measured: " + measured);
        System.out.println("Low: " + low);
        System.out.println("High: " + high);

        if (Double.isNaN(nominal) || Double.isInfinite(nominal)
                || Double.isNaN(measured) || Double.isInfinite(measured)
                || Double.isNaN(lowerTolerance) || Double.isInfinite(lowerTolerance)
                || Double.isNaN(upperTolerance) || Double.isInfinite(upperTolerance)
                || lowerTolerance < 0 || upperTolerance < 0) {
            System.out.println("Result: invalid");
        } else if (Double.isInfinite(low) || Double.isInfinite(high)) {
            System.out.println("Result: invalid");
        } else {
            if (measured < low) {
                System.out.println("Result: below");
            } else if (measured > high) {
                System.out.println("Result: above");
            } else {
                System.out.println("Result: accepted");
            }
        }

        System.out.println("-------------------------");

        // Test 4: Upper boundary
        System.out.println("Test 4: Upper boundary");

        nominal = 150;
        measured = 158;
        lowerTolerance = 4;
        upperTolerance = 8;

        low = nominal - lowerTolerance;
        high = nominal + upperTolerance;

        System.out.println("Nominal: " + nominal);
        System.out.println("Measured: " + measured);
        System.out.println("Low: " + low);
        System.out.println("High: " + high);

        if (Double.isNaN(nominal) || Double.isInfinite(nominal)
                || Double.isNaN(measured) || Double.isInfinite(measured)
                || Double.isNaN(lowerTolerance) || Double.isInfinite(lowerTolerance)
                || Double.isNaN(upperTolerance) || Double.isInfinite(upperTolerance)
                || lowerTolerance < 0 || upperTolerance < 0) {
            System.out.println("Result: invalid");
        } else if (Double.isInfinite(low) || Double.isInfinite(high)) {
            System.out.println("Result: invalid");
        } else {
            if (measured < low) {
                System.out.println("Result: below");
            } else if (measured > high) {
                System.out.println("Result: above");
            } else {
                System.out.println("Result: accepted");
            }
        }

        System.out.println("-------------------------");

        // Test 5: Above
        System.out.println("Test 5: Above");

        nominal = 80;
        measured = 90;
        lowerTolerance = 5;
        upperTolerance = 4;

        low = nominal - lowerTolerance;
        high = nominal + upperTolerance;

        System.out.println("Nominal: " + nominal);
        System.out.println("Measured: " + measured);
        System.out.println("Low: " + low);
        System.out.println("High: " + high);

        if (Double.isNaN(nominal) || Double.isInfinite(nominal)
                || Double.isNaN(measured) || Double.isInfinite(measured)
                || Double.isNaN(lowerTolerance) || Double.isInfinite(lowerTolerance)
                || Double.isNaN(upperTolerance) || Double.isInfinite(upperTolerance)
                || lowerTolerance < 0 || upperTolerance < 0) {
            System.out.println("Result: invalid");
        } else if (Double.isInfinite(low) || Double.isInfinite(high)) {
            System.out.println("Result: invalid");
        } else {
            if (measured < low) {
                System.out.println("Result: below");
            } else if (measured > high) {
                System.out.println("Result: above");
            } else {
                System.out.println("Result: accepted");
            }
        }

        System.out.println("-------------------------");

        // Test 6: Negative tolerance
        System.out.println("Test 6: Negative tolerance");

        nominal = 120;
        measured = 125;
        lowerTolerance = -3;
        upperTolerance = 5;

        low = nominal - lowerTolerance;
        high = nominal + upperTolerance;

        System.out.println("Nominal: " + nominal);
        System.out.println("Measured: " + measured);
        System.out.println("Low: " + low);
        System.out.println("High: " + high);

        if (Double.isNaN(nominal) || Double.isInfinite(nominal)
                || Double.isNaN(measured) || Double.isInfinite(measured)
                || Double.isNaN(lowerTolerance) || Double.isInfinite(lowerTolerance)
                || Double.isNaN(upperTolerance) || Double.isInfinite(upperTolerance)
                || lowerTolerance < 0 || upperTolerance < 0) {
            System.out.println("Result: invalid");
        } else if (Double.isInfinite(low) || Double.isInfinite(high)) {
            System.out.println("Result: invalid");
        } else {
            if (measured < low) {
                System.out.println("Result: below");
            } else if (measured > high) {
                System.out.println("Result: above");
            } else {
                System.out.println("Result: accepted");
            }
        }

        System.out.println("-------------------------");

        // Test 7: NaN input
        System.out.println("Test 7: NaN input");

        nominal = Double.NaN;
        measured = 50;
        lowerTolerance = 2;
        upperTolerance = 3;

        low = nominal - lowerTolerance;
        high = nominal + upperTolerance;

        System.out.println("Nominal: " + nominal);
        System.out.println("Measured: " + measured);
        System.out.println("Low: " + low);
        System.out.println("High: " + high);

        if (Double.isNaN(nominal) || Double.isInfinite(nominal)
                || Double.isNaN(measured) || Double.isInfinite(measured)
                || Double.isNaN(lowerTolerance) || Double.isInfinite(lowerTolerance)
                || Double.isNaN(upperTolerance) || Double.isInfinite(upperTolerance)
                || lowerTolerance < 0 || upperTolerance < 0) {
            System.out.println("Result: invalid");
        } else if (Double.isInfinite(low) || Double.isInfinite(high)) {
            System.out.println("Result: invalid");
        } else {
            if (measured < low) {
                System.out.println("Result: below");
            } else if (measured > high) {
                System.out.println("Result: above");
            } else {
                System.out.println("Result: accepted");
            }
        }

        System.out.println("-------------------------");

        // Test 8: Infinite input
        System.out.println("Test 8: Infinite input");

        nominal = 70;
        measured = Double.POSITIVE_INFINITY;
        lowerTolerance = 2;
        upperTolerance = 3;

        low = nominal - lowerTolerance;
        high = nominal + upperTolerance;

        System.out.println("Nominal: " + nominal);
        System.out.println("Measured: " + measured);
        System.out.println("Low: " + low);
        System.out.println("High: " + high);

        if (Double.isNaN(nominal) || Double.isInfinite(nominal)
                || Double.isNaN(measured) || Double.isInfinite(measured)
                || Double.isNaN(lowerTolerance) || Double.isInfinite(lowerTolerance)
                || Double.isNaN(upperTolerance) || Double.isInfinite(upperTolerance)
                || lowerTolerance < 0 || upperTolerance < 0) {
            System.out.println("Result: invalid");
        } else if (Double.isInfinite(low) || Double.isInfinite(high)) {
            System.out.println("Result: invalid");
        } else {
            if (measured < low) {
                System.out.println("Result: below");
            } else if (measured > high) {
                System.out.println("Result: above");
            } else {
                System.out.println("Result: accepted");
            }
        }

        System.out.println("-------------------------");

        // Test 9: Upper bound overflow
        System.out.println("Test 9: Upper bound overflow");

        nominal = Double.MAX_VALUE;
        measured = 10;
        lowerTolerance = 0;
        upperTolerance = Double.MAX_VALUE;

        low = nominal - lowerTolerance;
        high = nominal + upperTolerance;

        System.out.println("Nominal: " + nominal);
        System.out.println("Measured: " + measured);
        System.out.println("Low: " + low);
        System.out.println("High: " + high);

        if (Double.isNaN(nominal) || Double.isInfinite(nominal)
                || Double.isNaN(measured) || Double.isInfinite(measured)
                || Double.isNaN(lowerTolerance) || Double.isInfinite(lowerTolerance)
                || Double.isNaN(upperTolerance) || Double.isInfinite(upperTolerance)
                || lowerTolerance < 0 || upperTolerance < 0) {
            System.out.println("Result: invalid");
        } else if (Double.isInfinite(low) || Double.isInfinite(high)) {
            System.out.println("Result: invalid");
        } else {
            if (measured < low) {
                System.out.println("Result: below");
            } else if (measured > high) {
                System.out.println("Result: above");
            } else {
                System.out.println("Result: accepted");
            }
        }

        System.out.println("-------------------------");

        // Test 10: Lower bound overflow
        System.out.println("Test 10: Lower bound overflow");

        nominal = -Double.MAX_VALUE;
        measured = 10;
        lowerTolerance = Double.MAX_VALUE;
        upperTolerance = 0;

        low = nominal - lowerTolerance;
        high = nominal + upperTolerance;

        System.out.println("Nominal: " + nominal);
        System.out.println("Measured: " + measured);
        System.out.println("Low: " + low);
        System.out.println("High: " + high);

        if (Double.isNaN(nominal) || Double.isInfinite(nominal)
                || Double.isNaN(measured) || Double.isInfinite(measured)
                || Double.isNaN(lowerTolerance) || Double.isInfinite(lowerTolerance)
                || Double.isNaN(upperTolerance) || Double.isInfinite(upperTolerance)
                || lowerTolerance < 0 || upperTolerance < 0) {
            System.out.println("Result: invalid");
        } else if (Double.isInfinite(low) || Double.isInfinite(high)) {
            System.out.println("Result: invalid");
        } else {
            if (measured < low) {
                System.out.println("Result: below");
            } else if (measured > high) {
                System.out.println("Result: above");
            } else {
                System.out.println("Result: accepted");
            }
        }

        System.out.println("-------------------------");
    }
}