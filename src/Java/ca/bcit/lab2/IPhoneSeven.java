package ca.bcit.lab2;

import java.util.Objects;

/**
 * An IphoneSeven is a type of Iphone that represents the seventh generation of Apple's smartphone device.
 * @author Zhimeng Zheng - A01448516
 * @version 2025-09-11
 */
public class IPhoneSeven extends IPhone {

    private boolean highResolutionCamera;
    private int gigabytesOfMemory;

    /**
     * Constructor for IphoneSeven.
     * the purpose of the IphoneSeven is always "talking and banking" from the parent class
     * @param numberOfMinutesLeftOnPhonePlan the number of minutes left on the phone plan
     * @param carrier the carrier of the IphoneSeven
     * @param highResolutionCamera indicates if the IphoneSeven has a high-resolution camera
     * @param gigabytesOfMemory the amount of memory in gigabytes
     */
    public IPhoneSeven(final double numberOfMinutesLeftOnPhonePlan,
                       final String carrier,
                       final boolean highResolutionCamera,
                       final int gigabytesOfMemory) {
        super(numberOfMinutesLeftOnPhonePlan, carrier);
        this.highResolutionCamera = highResolutionCamera;
        this.gigabytesOfMemory = gigabytesOfMemory;
    }

    /**
     * Indicates if the IphoneSeven has a high-resolution camera.
     * @return true if the IphoneSeven has a high-resolution camera, false otherwise
     */
    public boolean isHighResolutionCamera() {
        return highResolutionCamera;
    }

    /**
     * Gets the amount of memory in gigabytes.
     * @return the amount of memory in gigabytes
     */
    public int getGigabytesOfMemory() {
        return gigabytesOfMemory;
    }

    /**
     * Sets whether the IphoneSeven has a high-resolution camera.
     * @param highResolutionCamera  true if the IphoneSeven has a high-resolution camera, false otherwise
     */
    public void setHighResolutionCamera(final boolean highResolutionCamera) {
        this.highResolutionCamera = highResolutionCamera;
    }

    /**
     * Sets the amount of memory in gigabytes.
     * @param gigabytesOfMemory the amount of memory in gigabytes
     */
    public void setGigabytesOfMemory(final int gigabytesOfMemory) {
        this.gigabytesOfMemory = gigabytesOfMemory;
    }

    @Override
    public void printDetails() {
        super.printDetails();
        System.out.printf("highResolutionCamera: %b, gigabytesOfMemory: %d%n",
                highResolutionCamera, gigabytesOfMemory);
    }

    /**
     * Returns the string representation of the IphoneSeven.
     * @return the string representation of the IphoneSeven
     */
    @Override
    public String toString() {
        return "IPhoneSeven{" +
                "highResolutionCamera=" + highResolutionCamera +
                ", gigabytesOfMemory=" + gigabytesOfMemory +
                "} " + super.toString();
    }

    /**
     * Checks if this IphoneSeven is equal to another object.
     * @param o the object to compare with
     * @return true if the objects are equal, false otherwise
     */
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        IPhoneSeven that = (IPhoneSeven) o;
        return highResolutionCamera == that.highResolutionCamera;
    }

    /**
     * Returns a hash code value for the IphoneSeven.
     * @return a hash code value for the IphoneSeven
     */
    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), highResolutionCamera);
    }


}
