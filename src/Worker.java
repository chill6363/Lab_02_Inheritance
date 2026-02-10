public class Worker extends Person{

    private double hourlyPayRate;

    //Constructor

    public Worker(String ID, String firstName, String lastName, String title, int YOB, double hourlyPayRate) {
        super(ID, firstName, lastName, title, YOB);
        this.hourlyPayRate = hourlyPayRate;
    }

    /**
     * @return Double hourlyPayRate (Pay Rate double of Worker object)
     */
    public double getHourlyPayRate() {
        return hourlyPayRate;
    }

    /**
     * @param hourlyPayRate Double Pay Rate of Worker object
     */
    public void setHourlyPayRate(double hourlyPayRate) {
        this.hourlyPayRate = hourlyPayRate;
    }

    /**
     * @param hoursWorked Double Hours worked in a week
     * @return Double money earned in a week
     */
    public double calculateWeeklyPay(double hoursWorked){
        double hoursOvertime = hoursWorked - 40;
        if (hoursOvertime <= 0){
            return hoursWorked * hourlyPayRate;
        }
        else{
            return (40 * hourlyPayRate) + (hoursOvertime * (hourlyPayRate * 1.5));
        }
    }

    /**
     * @param hoursWorked Double Hours worked in a week
     */
    public void displayWeeklyPay(double hoursWorked){
        double weeklyPay = calculateWeeklyPay(hoursWorked);
        double hoursOvertime = hoursWorked - 40;
        if (hoursOvertime <= 0){
            System.out.println("Regular Hours Worked: " + hoursWorked);
            System.out.println("Weekly Pay: " + weeklyPay);
        }
        else{
            System.out.println("Regular Hours Worked: " + hoursWorked);
            System.out.println("Overtime Hours Worked: " + hoursOvertime);
            System.out.println("Weekly Pay: " + weeklyPay);
        }
    }

    //Override Functions

    @Override
    public String toString() {
        return "Worker{" + "IDNum='" + super.getID() + '\'' + ", firstName='" + super.getFirstName() + '\'' + ", lastName='" + super.getLastName() + '\'' + ", title='" + super.getTitle() + '\'' + ", YOB='" + super.getYOB() + '\'' + ", hourlyPayRate='" + hourlyPayRate + "'}";
    }
    @Override
    public String toCSVDataString() {
        return super.toCSVDataString() + "," + hourlyPayRate;
    }
    @Override
    public String toXMLDataString() {
        return "<Worker>" +
                "<ID>" + super.getID() + "</ID>" +
                "<firstName>" + super.getFirstName() + "</firstName>" +
                "<lastName>" + super.getLastName() + "</lastName>" +
                "<title>" + super.getTitle() + "</title>" +
                "<YOB>" + super.getYOB() + "</YOB>" +
                "<hourlyPayRate>" + hourlyPayRate + "</hourlyPayRate>" +
                "</Worker>";
    }
    @Override
    public String toJSONDataString() {
        return "{" +
                "\"ID\":\"" + super.getID() + "\"," +
                "\"firstName\":\"" + super.getFirstName() + "\"," +
                "\"lastName\":\"" + super.getLastName() + "\"," +
                "\"title\":\"" + super.getTitle() + "\"," +
                "\"YOB\":" + super.getYOB() + "\"," +
                "\"hourlyPayRate\":\"" + hourlyPayRate +
                "}";
    }
}
