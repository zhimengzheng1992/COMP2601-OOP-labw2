package ca.bcit.lab2;

import java.util.Objects;

/**
 * An Iphone is a type of IDevice that represents Apple's smartphone device.
 * @author Zhimeng Zheng - A01448516
 * @version 2025-09-11
 */
public class IPhone extends IDevice {

    private double numberOfMinutesLeftOnPhonePlan;
    private String carrier;

    /**
     * Constructor for Iphone.
     * the purpose of the Iphone is always "talking and banking"
     * @param numberOfMinutesLeftOnPhonePlan the number of minutes left on the phone plan
     * @param carrier the carrier of the Iphone
     */
    public IPhone(final double numberOfMinutesLeftOnPhonePlan, final String carrier) {
        super("talking and banking");
        this.numberOfMinutesLeftOnPhonePlan = numberOfMinutesLeftOnPhonePlan;
        this.carrier = carrier;
    }

    /**
     * Gets the number of minutes left on the phone plan.
     * @return the number of minutes left on the phone plan
     */
    public double getNumberOfMinutesLeftOnPhonePlan() {
        return numberOfMinutesLeftOnPhonePlan;
    }

    /**
     * Sets the number of minutes left on the phone plan.
     * @param numberOfMinutesLeftOnPhonePlan the number of minutes left on the phone plan
     */
    public void setNumberOfMinutesLeftOnPhonePlan(double numberOfMinutesLeftOnPhonePlan) {
        this.numberOfMinutesLeftOnPhonePlan = numberOfMinutesLeftOnPhonePlan;
    }

    /**
     * Gets the carrier of the Iphone.
     * @return the carrier of the Iphone
     */
    public String getCarrier() {
        return carrier;
    }

    /**
     * Sets the carrier of the Iphone.
     * @param carrier the carrier of the Iphone
     */
    public void setCarrier(String carrier) {
        this.carrier = carrier;
    }

    /**
     * Gets the purpose of the Iphone.
     * @return the purpose of the Iphone
     */
    @Override
    public String getPurpose() {
        return "the purpose of this iDevice is \"" + super.getPurpose() + "\"";
    }

    /**
     * Prints out all the Iphone’s instance variables.
     */
    @Override
    public void printDetails() {
        System.out.printf("numberOfMinutesLeftOnPhonePlan: %.2f, carrier: %s%n",
                numberOfMinutesLeftOnPhonePlan, carrier);
    }

    /**
     * Returns a string representation of the Iphone.
     * @return a string representation of the Iphone
     */
    @Override
    public String toString() {
        return "IPhone{" +
                "numberOfMinutesLeftOnPhonePlan=" + numberOfMinutesLeftOnPhonePlan +
                ", carrier='" + carrier + '\'' +
                "} " + super.toString();
    }

    /**
     * Checks if this Iphone is equal to another object.
     * @param o the object to compare with
     * @return true if the objects are equal, false otherwise
     */
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        IPhone iphone = (IPhone) o;
        return Double.compare(numberOfMinutesLeftOnPhonePlan, iphone.numberOfMinutesLeftOnPhonePlan) == 0;
    }

    /**
     * Returns the hash code of the Iphone.
     * @return the hash code of the Iphone
     */
    @Override
    public int hashCode() {
        return Objects.hashCode(numberOfMinutesLeftOnPhonePlan);
    }
}
