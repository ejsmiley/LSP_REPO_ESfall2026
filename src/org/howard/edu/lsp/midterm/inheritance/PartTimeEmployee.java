/**
 * Part-time employee: straight hourly pay.
 *
 * @author Evan Smiley @004002998
 */
package org.howard.edu.lsp.midterm.inheritance;

public class PartTimeEmployee extends Employee {

    /**
     * Constructs a PartTimeEmployee.
     *
     * @param hoursWorked hours worked
     * @param hourlyRate hourly rate
     */
    public PartTimeEmployee(double hoursWorked, double hourlyRate) {
        super(hoursWorked, hourlyRate);
    }

    /**
     * Calculates straight pay.
     *
     * @return the pay amount
     */
    @Override
    public double calculatePay() {
        return hoursWorked * hourlyRate;
    }
}
