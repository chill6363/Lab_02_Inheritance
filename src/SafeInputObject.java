import java.util.Scanner;

public class SafeInputObject {
    Scanner pipe;

    public SafeInputObject() {
        pipe = new Scanner(System.in);
    }
    public SafeInputObject(Scanner in) {
        this.pipe = in;
    }

    /**
     * @param prompt prompt for the user
     * @param low the low value for the range
     * @param high the high value for the range
     * @return a valid int with constraints
     */
    public int getRangedInt(String prompt, int low, int high){
        boolean done = false;
        int retValue = 0;
        String trash = "";

        do{
            System.out.print("\n" + prompt + "[" + low + " - " + high + "]: ");
            if(pipe.hasNext()){
                retValue = pipe.nextInt();
                if(retValue >= low && retValue <= high){
                    done = true;
                }
                else{
                    trash = pipe.nextLine();
                    System.out.println("You must enter a valid int [" + low + " - " + high + "].");
                }
            }
        }while(!done);
        pipe.nextLine();
        return retValue;
    }

    /**
     * @param prompt prompt for the user
     * @return a valid double with no constraints
     */
    public double getDouble(String prompt){
        boolean done = false;
        double retValue = 0;
        String trash = "";
        do{
            System.out.print("\n" + prompt + ": ");
            if(pipe.hasNextDouble()){
                retValue = pipe.nextDouble();
                pipe.nextLine();
                done = true;
            }
            else{
                trash = pipe.nextLine();
                System.out.println("Your input (" + trash + ") is invalid. Please input a valid double.");
            }
        }while(!done);
        pipe.nextLine();
        return retValue;
    }

    /**
     * @param prompt prompt for the user
     * @param low the low value for the range
     * @param high the high value for the range
     * @return a valid double with constraints
     */
    public double getRangedDouble(String prompt, double low, double high){
        boolean done = false;
        double retValue = 0;
        String trash = "";

        do{
            System.out.print("\n" + prompt + "[" + low + " - " + high + "]: ");
            retValue = pipe.nextDouble();
            if(retValue >= low && retValue <= high){
                done = true;
            }
            else{
                trash = pipe.nextLine();
                System.out.println("You must enter a valid double [" + low + " - " + high + "].");
            }
        }while(!done);
        pipe.nextLine();
        return retValue;
    }

    /**
     * @param prompt prompt for the user
     * @return a String response that is not zero length
     */
    public boolean getYNConfirm(String prompt){
        boolean done = false;
        String userInput = "";
        do {
            System.out.print("\n" + prompt + ": ");
            userInput = pipe.nextLine();
            if (userInput.equalsIgnoreCase("y") || (userInput.equalsIgnoreCase("n"))){
                done = true;
            }
            else{
                System.out.println("Your input (" + userInput + ") is invalid.");
            }
        }while(!done);
        pipe.nextLine();
        return userInput.equalsIgnoreCase("y");
    }

    /**
     * @param prompt prompt for the user
     * @param regEx regEx pattern
     * @return a String response that is not zero length
     */
    public String getRegExString(String prompt, String regEx){
        String retString = "";
        boolean done = false;
        do {
            System.out.print("\n" + prompt + regEx + ": ");
            retString = pipe.nextLine();
            if(retString.matches(regEx)){
                done = true;
            }
            else{
                System.out.println("Your input (" + retString + ") is invalid.");
            }
        }while(!done);
        pipe.nextLine();
        return retString;
    }

    /**
     * @param prompt prompt for the user
     * @return a String response that is not zero length
     */
    public String getNonZeroLenString(String prompt)
    {
        String retString = ""; // Set this to zero length. Loop runs until it isn't
        do {
            System.out.print("\n" + prompt + ": "); // show prompt add space
            retString = pipe.nextLine();
        }while(retString.length() == 0);
        pipe.nextLine();
        return retString;
    }
}
