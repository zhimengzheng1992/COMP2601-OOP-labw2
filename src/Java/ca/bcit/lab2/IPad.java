package ca.bcit.lab2;

import java.util.Objects;

/**
 * An Ipad is a type of IDevice that represents Apple's tablet device.
 * @author Zhimeng Zheng - A01448516
 * @version 2025-09-11
 */
public class IPad extends IDevice {

    private boolean hasACase;
    private String operatingSystemVersion;


    /**
     * Constructor for Ipad.
     * the purpose of the Ipad is always "playing"
     * @param hasACase indicates if the Ipad has a protective case
     * @param operatingSystemVersion the version of the operating system installed on the Ipad
     */
    public IPad(final boolean hasACase, final String operatingSystemVersion) {
        super("playing");
        this.hasACase = hasACase;
        this.operatingSystemVersion = operatingSystemVersion;
    }

    /**
     * Indicates if the Ipad has a protective case.
     * @return true if the Ipad has a case, false otherwise
     */
    public boolean hasACase() {
        return hasACase;
    }

    /**
     * Sets whether the Ipad has a protective case.
     * @param hasACase true if the Ipad has a case, false otherwise
     */
    public void setHasACase(boolean hasACase) {
        this.hasACase = hasACase;
    }

    /**
     * Gets the version of the operating system installed on the Ipad.
     * @return the operating system version
     */
    public String getOperatingSystemVersion() {
        return operatingSystemVersion;
    }

    /**
     * Sets the version of the operating system installed on the Ipad.
     * @param operatingSystemVersion the operating system version
     */
    public void setOperatingSystemVersion(String operatingSystemVersion) {
        this.operatingSystemVersion = operatingSystemVersion;
    }

    /**
     * Gets the purpose of the Ipad.
     * @return the purpose of the Ipad
     */
    @Override
    public String getPurpose() {
        return "the purpose of this iDevice is \"" + super.getPurpose() + "\"";
    }

    /**
     * Prints out all the Ipad’s instance variables.
     */
    @Override
    public void printDetails() {
        System.out.printf("hasACase: %b, operatingSystemVersion: %s%n",
                hasACase, operatingSystemVersion);
    }

    /**
     * Returns a string representation of the Ipad.
     * @return a string representation of the Ipad
     */
    @Override
    public String toString() {
        return "IPad{" +
                "hasACase=" + hasACase +
                ", operatingSystemVersion='" + operatingSystemVersion + '\'' +
                "} " + super.toString();
    }

    /**
     * Checks if this Ipad is equal to another object.
     * @param o the object to compare with
     * @return true if the objects are equal, false otherwise
     */
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        IPad ipad = (IPad) o;
        return Objects.equals(operatingSystemVersion, ipad.operatingSystemVersion);
    }

    /**
     * Returns the hash code of the Ipad.
     * @return the hash code of the Ipad
     */
    @Override
    public int hashCode() {
        return Objects.hashCode(operatingSystemVersion);
    }
}
