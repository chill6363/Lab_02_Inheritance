import java.util.ArrayList;
import java.util.Collections;

public class InheritanceDemo {
    public static void main(String[] args) {
        Worker w1, w2, w3;
        w1 = new Worker("001", "Frank", "Fort", "Mr.", 1980, 25);
        w2 = new Worker("002", "Jane", "Doe", "Mrs.", 1982, 27.5);
        w3 = new Worker("003", "Hellen", "Swell", "Ms.", 1995, 30);
        SalaryWorker s1, s2, s3;
        s1 = new SalaryWorker("004", "Candace", "Moe", "Ms.", 1960, 50, 104000);
        s2 = new SalaryWorker("005", "Charlie", "Maker", "Mr.", 1970, 60, 124800);
        s3 = new SalaryWorker("006", "Rich", "Evans", "Mr.", 1978, 40, 83200);

        ArrayList<Worker> Jobbers = new ArrayList<Worker>();
        Collections.addAll(Jobbers, w1, w2, w3, s1, s2, s3);
        //System.out.println(Jobbers.toString());

        for(int i = 0; i < 3; i++){
            System.out.println("Week " + (i+1));
            for (int j = 0; j < 6; j++){
                if(i != 1){
                    Jobbers.get(j).displayWeeklyPay(40);
                }
                else{
                    Jobbers.get(j).displayWeeklyPay(50);
                }
            }
            System.out.println("\n");
        }
    }
}
