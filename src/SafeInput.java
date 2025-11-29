import java.util.Scanner;

public class SafeInput {

    public static String getNonZeroLenString(Scanner pipe, String prompt) {
        String retString = "";

        do {
            System.out.print("\n" + prompt + ": ");
            retString = pipe.nextLine();

            if (retString.isEmpty()) {
                System.out.println("You must enter at least one character.");
            }

        } while (retString.isEmpty());

        return retString;
    }

    public static int getInt(Scanner pipe, String prompt) {
        int retInt = 0;
        String trash = "";
        boolean done = false;

        do {
            System.out.print("\n" + prompt + ": ");
            if (pipe.hasNextInt()) {
                retInt = pipe.nextInt();
                pipe.nextLine(); // clear buffer
                done = true;
            } else {
                trash = pipe.nextLine();
                System.out.println("You must enter a valid integer, not: " + trash);
            }
        } while (!done);

        return retInt;
    }

    public static double getDouble(Scanner pipe, String prompt) {
        double retVal = 0;
        String trash = "";
        boolean done = false;

        do {
            System.out.print("\n" + prompt + ": ");
            if (pipe.hasNextDouble()) {
                retVal = pipe.nextDouble();
                pipe.nextLine(); // clear buffer
                done = true;
            } else {
                trash = pipe.nextLine();
                System.out.println("You must enter a valid double, not: " + trash);
            }
        } while (!done);

        return retVal;
    }

    public static int getRangedInt(Scanner pipe, String prompt, int low, int high) {
        int retInt = 0;
        String trash = "";
        boolean done = false;

        do {
            System.out.print("\n" + prompt + " [" + low + " - " + high + "]: ");
            if (pipe.hasNextInt())
            {
                retInt = pipe.nextInt();
                pipe.nextLine(); // clear buffer
                if (retInt < low || retInt > high)
                {
                    System.out.println("You must enter a value between " + low + " and " + high + ", not: " + retInt);
                }
                else
                {
                    done = true;
                }
            } else
            {
                trash = pipe.nextLine();
                System.out.println("You must enter a valid integer value, not: " + trash);
            }
        } while (!done);

        return retInt;
    }

    public static double getRangedDouble(Scanner pipe, String prompt, double low, double high) {
        double retVal = 0;
        String trash = "";
        boolean done = false;

        do {
            System.out.print("\n" + prompt + " [" + low + " - " + high + "]: ");
            if (pipe.hasNextDouble()) {
                retVal = pipe.nextDouble();
                pipe.nextLine(); // clear buffer
                if (retVal < low || retVal > high) {
                    System.out.println("You must enter a value between " + low + " and " + high + ", not: " + retVal);
                } else {
                    done = true;
                }
            } else {
                trash = pipe.nextLine();
                System.out.println("You must enter a valid double value, not: " + trash);
            }
        } while (!done);

        return retVal;
    }

    public static boolean getYNConfirm(Scanner pipe, String prompt) {
        String response = "";
        boolean retVal = false;
        boolean done = false;

        do {
            System.out.print("\n" + prompt + " [Y/N]: ");
            response = pipe.nextLine().trim().toUpperCase();

            if (response.equals("Y")) {
                retVal = true;
                done = true;
            } else if (response.equals("N")) {
                retVal = false;
                done = true;
            } else {
                System.out.println("You must enter 'Y' for yes or 'N' for no, not: " + response);
            }
        } while (!done);

        return retVal;
    }

    public static String getRegExString(Scanner pipe, String prompt, String regEx) {
        String retString = "";
        boolean done = false;

        do {
            System.out.print("\n" + prompt + ": ");
            retString = pipe.nextLine();

            if (retString.matches(regEx)) {
                done = true;
            } else {
                System.out.println("You must enter a value that matches the pattern: " + regEx);
            }
        } while (!done);

        return retString;
    }

    public static String prettyHeader(Scanner in, String prompt) {
        final int TOTAL_WIDTH = 60;
        final int BORDER_WIDTH = 3;

        System.out.print(prompt + ": ");
        String msg = in.nextLine();

        for (int i = 0; i < TOTAL_WIDTH; i++) {
            System.out.print("*");
        }
        System.out.println();

        int spaceForText = TOTAL_WIDTH - (BORDER_WIDTH * 2);
        int paddingTotal = spaceForText - msg.length();
        int paddingLeft = paddingTotal / 2;
        int paddingRight = paddingTotal - paddingLeft;

        for (int i = 0; i < BORDER_WIDTH; i++) {
            System.out.print("*");
        }
        for (int i = 0; i < paddingLeft; i++) {
            System.out.print(" ");
        }
        System.out.print(msg);
        for (int i = 0; i < paddingRight; i++) {
            System.out.print(" ");
        }
        for (int i = 0; i < BORDER_WIDTH; i++) {
            System.out.print("*");
        }
        System.out.println();

        for (int i = 0; i < TOTAL_WIDTH; i++) {
            System.out.print("*");
        }
        System.out.println();
        return msg;
    }
}