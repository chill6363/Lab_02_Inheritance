import java.util.Calendar;

public class Person {
    private String ID;
    private String firstName;
    private String lastName;
    private String title;
    private int YOB;

    //Constructor

    public Person(String ID, String firstName, String lastName, String title, int YOB) {
        this.ID = ID;
        this.firstName = firstName;
        this.lastName = lastName;
        this.title = title;
        this.YOB = YOB;
    }

    //Getters
    /**
     * @return String ID (ID number of Person object)
     */
    public String getID() {
        return ID;
    }
    /**
     * @return String firstName (First name of Person object)
     */
    public String getFirstName() {
        return firstName;
    }
    /**
     * @return String lastName (Last name of Person object)
     */
    public String getLastName() {
        return lastName;
    }
    /**
     * @return String title (Prefix of Person object)
     */
    public String getTitle() {
        return title;
    }
    /**
     * @return YOB (Year of Birth of Person object)
     */
    public int getYOB() {
        return YOB;
    }

    //Setters
    /**
     * @param ID String ID number of Person object
     */
    public void setID(String ID) {
        this.ID = ID;
    }
    /**
     * @param firstName String First name of Person object
     */
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
    /**
     * @param lastName String Last name of Person object
     */
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
    /**
     * @param title String Prefix of Person object
     */
    public void setTitle(String title) {
        this.title = title;
    }
    /**
     * @param YOB int Year of Birth of Person object
     */
    public void setYOB(int YOB) {
        this.YOB = YOB;
    }

    @Override
    public String toString() {
        return "Person{" + "IDNum='" + ID + '\'' + ", firstName='" + firstName + '\'' + ", lastName='" + lastName + '\'' + ", title='" + title + '\'' + ", YOB=" + YOB + '}';
    }

    public String toCSVDataString(){
        return ID + "," + firstName + "," + lastName + "," + title + "," + YOB;
    }

    public String getFullName(){
        return firstName + " " + lastName;
    }

    public String getFormalName(){
        return title + " " + firstName + " " + lastName;
    }
    public int getAge(){
        int currentYear = Calendar.YEAR;
        return currentYear - YOB;
    }
    public String toXMLDataString(){
        return "<Person>" +
                "<ID>" + ID + "</ID>" +
                "<firstName>" + firstName + "</firstName>" +
                "<lastName>" + lastName + "</lastName>" +
                "<title>" + title + "</title>" +
                "<YOB>" + YOB + "</YOB>" +
                "</Person>";
    }

    public String toJSONDataString(){
        return "{" +
                "\"ID\":\"" + ID + "\"," +
                "\"firstName\":\"" + firstName + "\"," +
                "\"lastName\":\"" + lastName + "\"," +
                "\"title\":\"" + title + "\"," +
                "\"YOB\":" + YOB +
                "}";
    }

}