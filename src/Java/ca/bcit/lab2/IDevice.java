package ca.bcit.lab2;
import java.util.Objects;

/**
 * An abstract class representing a generic device with a purpose.
 * @author Zhimeng Zheng - A01448516
 * @version 2025-09-11
 */
public abstract class IDevice {

    private final String purpose;

    /**
     * Constructor for IDevice.
     * @param purpose the purpose of the device
     */
    protected IDevice(final String purpose) {
        this.purpose = purpose;
    }


    /**
     * Gets the purpose of the device.
     * @return the purpose of the device
     */
    public String getPurpose() {
        return purpose;
    }

    /**
     * Prints out the child class’s instance variables.
     */
    public abstract void printDetails();

    /**
     * Returns a string representation of the device.
     * @return a string representation of the device
     */
    @Override
    public String toString() {
        return "IDevice{" +
                "purpose='" + purpose + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        IDevice iDevice = (IDevice) o;
        return Objects.equals(purpose, iDevice.purpose);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(purpose);
    }
}
