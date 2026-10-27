/**
 * Contractor: straight pay with a 15% premium on all hours.
 *
 * @author Evan Smiley @004002998
 */
package org.howard.edu.lsp.midterm.inheritance;

public class Contractor extends Employee {

    /**
     * Constructs a Contractor.
     *
     * @param hoursWorked hours worked
     * @param hourlyRate hourly rate
     */
    public Contractor(double hoursWorked, double hourlyRate) {
        super(hoursWorked, hourlyRate);
    }

    /**
     * Calculates pay with a 15% premium.
     *
     * @return the pay amount
     */
    @Override
    public double calculatePay() {
        return hoursWorked * hourlyRate * 1.15;
    }
}
