import java.util.Random;
import java.util.ArrayList;

public class Main {

    record Tuple(boolean Earthquake, boolean Burglar, boolean Alarm) {}


    public static void main(String []args){
        
        Random rand = new Random();
        ArrayList<Tuple> tuples = new ArrayList<>(); //list to store tuples of E, B, and A

        String msg = "\n\n\n";
        System.out.println(msg);
        boolean printTuples = false; //set to true to print all tuples (debugging)
        boolean printfirst100Tuples = false; //set to true to print first 100 tuples (debugging)
        
        boolean Earthquake;
        boolean Burglar;
        boolean Alarm;

        int num_runs = 100000; //100,000 in final
        
        for(int i = 0; i < num_runs; i++){
            Earthquake = rand.nextInt(0, 111) < 1; //odds of earthquake are 1 in 111
            Burglar = rand.nextInt(0, 365) < 1; //odds of burglar are 1 in 365

            if(Earthquake && Burglar){
                Alarm = rand.nextInt(0, 100) < 97; //97% odds of alarm during burglary and earthquake
            }
            else if(Earthquake){
                Alarm = rand.nextInt(0, 100) < 81; //81% odds of alarm during earthquake
            }
            else if(Burglar){
                Alarm = rand.nextInt(0, 100) < 92; //92% odds of alarm during burglary
            }
            else{
                Alarm = rand.nextDouble(0, 100) < 0.95; //0.95% chance of false alarm
            }

            //store a tuple of E, B, and A in a list for later analysis
            tuples.add(new Tuple(Earthquake, Burglar, Alarm));
        }
        //print all tuples
        if (printTuples) {
            for (Tuple t : tuples) {
                System.out.println(t);
            }
        }

        //print first 100 tuples
        if (printfirst100Tuples) {
            for (int i = 0; i < Math.min(100, tuples.size()); i++) {
                System.out.println(tuples.get(i));
            }
        }

        //check tuples based on conditions 
        //1) Among the tuples with A=1, what is the fraction where B=1? and,
        //2) Among the tuples with A=1 and E=1, what is the fraction where B=1?)
        int count_A_B = 0;
        int count_A = 0;
        int count_A_E = 0;
        int count_A_E_B = 0;
        //determine how many tuples with A also have B, and how many tuples with A and E have B
        for (Tuple t : tuples) {
            if (t.Alarm()) {
                count_A++;
                if (t.Burglar()) {
                    count_A_B++;
                }
                if (t.Earthquake()) {
                    count_A_E++;
                    if (t.Burglar()) {
                        count_A_E_B++;
                    }
                }
            }
        }

        if (count_A == 0) {
            System.out.println("There were no tuples with A=1");
        } else {
            double fraction_A_B = (double) count_A_B / count_A;
            System.out.println("The fraction of tuples with A=1 where B=1 is: " + fraction_A_B + ", or about " + String.format("%.2f", fraction_A_B * 100) + " percent ");
        }

        if (count_A_E == 0) {
            System.out.println("There were no tuples with A=1 and E=1");
        } else {
            double fraction_A_E_B = (double) count_A_E_B / count_A_E;
            System.out.println("The fraction of tuples with A=1 and E=1 where B=1 is: " + fraction_A_E_B + ", or about " + String.format("%.2f", fraction_A_E_B * 100) + " percent ");
        }


        /*
        Answers to questions:
        3) Item 1 tells you what portion of days where, given the alarm went off, a burglary occurred. This does not inherently mean it was due to a burglary, as there is a chance of false alarms, and it also does display anything about days when a burglary occured but the alarm did not go off. 
        Item 2 tells you what portion of days where the alarm went off AND there was an earthquake, that a burglary also occurred. 
        4) The first fraction is substantially bigger than the second fraction, which follows logically because the second fraction is a subset of the first fraction, and the second fraction being small on the whole is also intuitive because any day where alarm and earthquake occur, it is more likely that the alarm was triggered by the earthquake than a burglary.
        5) With a larger n, the variability of the results substantially decreases, and the results become more stable. At around 100,000 tuples, the results ranged from roughly 11-15% and 0.13-0.70% for the first and second fractions respectively in about 20 runs. At around 1000 tuples, we ranged from 6.25% to 26.67%, and the second fraction was almost always 0% (likely due to lacking sample data) in about 20 runs.         
        */





        System.out.println(msg);
    }



}
