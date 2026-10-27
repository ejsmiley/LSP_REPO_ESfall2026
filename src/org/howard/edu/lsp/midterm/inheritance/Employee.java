/**
 * Abstract base for all employee types.
 *
 * @author Evan Smiley @004002998
 */
package org.howard.edu.lsp.midterm.inheritance;

public abstract class Employee {
    /** Hours worked this period. */
    protected final double hoursWorked;
    /** Hourly pay rate. */
    protected final double hourlyRate;

    /**
     * Constructs an Employee.
     *
     * @param hoursWorked hours worked
     * @param hourlyRate hourly rate
     */
    protected Employee(double hoursWorked, double hourlyRate) {
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    /**
     * Returns this employee's pay for the period.
     *
     * @return the pay amount
     */
    public abstract double calculatePay();
}
