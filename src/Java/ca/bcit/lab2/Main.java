package ca.bcit.lab2;
/**
 * Main class to test the functionality of IPod, IPad, IPhone, and IPhoneSeven classes.
 * @author Zhimeng Zheng - A01448516
 * @version 2025-09-11
 */
public class Main {
    /**
     * The main method to run the program.
     * @param args command line arguments (not used)
     */
    public static void main(final String[] args) {

        final IPod myIPod;
        final IPad myIPad;
        final IPhone myIPhone;
        final IPhoneSeven myIPhoneSeven;

        myIPod = new IPod(5000, 95.0);
        myIPad = new IPad(true, "iPadOS 18.0");
        myIPhone= new IPhone(120.0, "TELUS");
        myIPhoneSeven = new IPhoneSeven(60.0,
                "Rogers",
                true,
                128);

        System.out.println(myIPod);
        System.out.println(myIPad);
        System.out.println(myIPhone);
        System.out.println(myIPhoneSeven);
        System.out.println("-".repeat(50));

        myIPod.printDetails();
        myIPad.printDetails();
        myIPhone.printDetails();
        myIPhoneSeven.printDetails();
        System.out.println("-".repeat(50));

        System.out.println(myIPad.getPurpose());
        System.out.println(myIPhone.getPurpose());
        System.out.println(myIPhoneSeven.getPurpose());
        System.out.println(myIPod.getPurpose());
        System.out.println("-".repeat(50));


        System.out.println("ipod equals? " +
                myIPod.equals(new IPod(5000, 80.0)));

        System.out.println("ipad equals? " +
                myIPad.equals(new IPad(false, "iPadOS 18.0")));

        System.out.println("iphone equals? " +
                myIPhone.equals(new IPhone(120.0, "Bell")));

        System.out.println("seven equals? " +
                myIPhoneSeven.equals(new IPhoneSeven(60.0,
                        "Rogers",
                        true,
                        64)));
    }
}
