/**
 * Full-time employee: straight pay up to 40 hours, 1.5x overtime beyond 40.
 *
 * @author Evan Smiley @004002998
 */
package org.howard.edu.lsp.midterm.inheritance;

public class FullTimeEmployee extends Employee {

    /**
     * Constructs a FullTimeEmployee.
     *
     * @param hoursWorked hours worked
     * @param hourlyRate hourly rate
     */
    public FullTimeEmployee(double hoursWorked, double hourlyRate) {
        super(hoursWorked, hourlyRate);
    }

    /**
     * Calculates pay with overtime beyond 40 hours.
     *
     * @return the pay amount
     */
    @Override
    public double calculatePay() {
        if (hoursWorked <= 40) {
            return hoursWorked * hourlyRate;
        }
        return 40 * hourlyRate + (hoursWorked - 40) * hourlyRate * 1.5;
    }
}
