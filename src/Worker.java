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

    @Override
    public String toString() {
        return "Worker{" + super.toString() +  " hourlyPayRate=" + hourlyPayRate + "}";
    }
}
