package ca.bcit.lab2;

import java.util.Objects;

/**
 * An Ipod is a type of IDevice that represents Apple's portable media player device.
 * @author Zhimeng Zheng - A01448516
 * @version 2025-09-11
 */
public class IPod extends IDevice {

    private int numberOfSongsStored;
    private double maximumVolumeInDecibels;

    /**
     * Constructor for Ipod.
     * the purpose of the Ipod is always "music"
     * @param numberOfSongsStored the number of songs stored on the Ipod
     * @param maximumVolumeInDecibels the maximum volume of the Ipod in decibels
     */
    public IPod(final int numberOfSongsStored, final double maximumVolumeInDecibels) {
        super("music");
        this.numberOfSongsStored = numberOfSongsStored;
        this.maximumVolumeInDecibels = maximumVolumeInDecibels;
    }

    /**
     * Gets the number of songs stored.
     * @return the number of songs stored
     */
    public int getNumberOfSongsStored() {
        return numberOfSongsStored;
    }

    /**
     * Gets the maximum volume in decibels.
     * @return the maximum volume in decibels
     */
    public double getMaximumVolumeInDecibels() {
        return maximumVolumeInDecibels;
    }

    /**
     * Sets the number of songs stored.
     * @param numberOfSongsStored the number of songs stored
     */
    public void setNumberOfSongsStored(final int numberOfSongsStored) {
        this.numberOfSongsStored = numberOfSongsStored;
    }

    /**
     * Sets the maximum volume in decibels.
     * @param maximumVolumeInDecibels the maximum volume in decibels
     */
    public void setMaximumVolumeInDecibels(final double maximumVolumeInDecibels) {
        this.maximumVolumeInDecibels = maximumVolumeInDecibels;
    }

    @Override
    public String getPurpose() {
        return "the purpose of this iDevice is \"" + super.getPurpose() + "\"";
    }

    /**
     * Prints out all the Ipod’s instance variables.
     */
    @Override
    public void printDetails() {
        System.out.printf("Number of Songs Stored: %d%nMaximum Volume (dB): %.2f%n",
                numberOfSongsStored, maximumVolumeInDecibels);
    }

    /**
     * Returns the string representation of the Ipod.
     * @return the string representation of the Ipod
     */
    @Override
    public String toString() {
        return "IPod{" +
                "numberOfSongsStored=" + numberOfSongsStored +
                ", maximumVolumeInDecibels=" + maximumVolumeInDecibels +
                "} " + super.toString();
    }

    /**
     * Checks if this Ipod is equal to another object.
     * @param o the object to compare with
     * @return true if the objects are equal, false otherwise
     */
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        IPod ipod = (IPod) o;
        return numberOfSongsStored == ipod.numberOfSongsStored;
    }

    /**
     * Returns the hash code of the Ipod.
     * @return the hash code of the Ipod
     */
    @Override
    public int hashCode() {
        return Objects.hashCode(numberOfSongsStored);
    }
}
