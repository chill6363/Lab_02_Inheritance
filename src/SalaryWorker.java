public class SalaryWorker extends Worker {

    private double annualSalary;

    //Constructor

    public SalaryWorker(String ID, String firstName, String lastName, String title, int YOB, double hourlyPayRate, double annualSalary){
        super(ID, firstName, lastName, title, YOB, hourlyPayRate);
        this.annualSalary = annualSalary;
    }

    /**
     * @return Double annualSalary (Annual Salary double of SalaryWorker object)
     */
    public double getAnnualSalary(){
        return annualSalary;
    }

    /**
     * @param annualSalary Double Annual Salary of SalaryWorker object
     */
    public void setAnnualSalary(double annualSalary){
        this.annualSalary = annualSalary;
    }

    //Override Functions
    /**
     * @param hoursWorked Double Hours worked in a week
     * @return Double money earned in a week
     */
    @Override
    public double calculateWeeklyPay(double hoursWorked){
        return annualSalary / 52;
    }

    /**
     * @param hoursWorked Double Hours worked in a week
     */
    @Override
    public void displayWeeklyPay(double hoursWorked){
        double weeklyPay = calculateWeeklyPay(hoursWorked);
        double hoursOvertime = hoursWorked - 40;
        if (hoursOvertime <= 0){
            System.out.println(this.getFullName() + " Worked " + hoursWorked + " regular hours and made: $" + weeklyPay + " (Displayed value is a fraction of total salary)");
        }
        else{
            System.out.println(this.getFullName() + " Worked " + 40.0 + " regular hours and " + hoursOvertime + " overtime hours and made: $" + weeklyPay + " (Displayed value is a fraction of total salary)");
        }
    }

    @Override
    public String toString() {
        return "SalaryWorker{" + "IDNum='" + super.getID() + '\'' + ", firstName='" + super.getFirstName() + '\'' + ", lastName='" + super.getLastName() + '\'' + ", title='" + super.getTitle() + '\'' + ", YOB='" + super.getYOB() + '\'' + ", hourlyPayRate='" + super.getHourlyPayRate() + '\'' + ", annualSalary='" + annualSalary + "'}";
    }
    @Override
    public String toCSVDataString() {
        return super.toCSVDataString() + "," + annualSalary;
    }
    @Override
    public String toXMLDataString() {
        return "<SalaryWorker>" +
                "<ID>" + super.getID() + "</ID>" +
                "<firstName>" + super.getFirstName() + "</firstName>" +
                "<lastName>" + super.getLastName() + "</lastName>" +
                "<title>" + super.getTitle() + "</title>" +
                "<YOB>" + super.getYOB() + "</YOB>" +
                "<hourlyPayRate>" + super.getHourlyPayRate() + "</hourlyPayRate>" +
                "<annualSalary>" + annualSalary + "</annualSalary>" +
                "</SalaryWorker>";
    }
    @Override
    public String toJSONDataString() {
        return "{" +
                "\"ID\":\"" + super.getID() + "\"," +
                "\"firstName\":\"" + super.getFirstName() + "\"," +
                "\"lastName\":\"" + super.getLastName() + "\"," +
                "\"title\":\"" + super.getTitle() + "\"," +
                "\"YOB\":" + super.getYOB() + "\"," +
                "\"hourlyPayRate\":\"" + super.getHourlyPayRate() + "\"," +
                "\"annualSalary\":\"" + annualSalary +
                "}";
    }
}
