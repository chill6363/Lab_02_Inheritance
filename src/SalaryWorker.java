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

    @Override
    public String toString(){
        return "Salary Worker";
    }
}
