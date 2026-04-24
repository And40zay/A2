import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class StratifiedFolds {
    static class Patient{
        String age;
        String aniemia;
        String cpk;
        String diabetes;
        String ejection_fraction;
        String high_blood_pressure;
        String platelets;
        String serum_creatinine;
        String serum_sodium;
        String sex;
        String smoking;
        String death_event;

        public Patient(String line)
        {
            String[] parts = line.split(",");
            age = parts[0];
            aniemia = parts[1];
            cpk = parts[2];
            diabetes = parts[3];
            ejection_fraction = parts[4];
            high_blood_pressure = parts[5];
            platelets = parts[6]; 
            serum_creatinine = parts[7];
            serum_sodium = parts[8];
            sex = parts[9];
            smoking = parts[10];
            death_event = parts[11];  

        }
        @Override
        public String toString()
        {
            return age + "," + aniemia + "," + cpk + "," + diabetes + "," + ejection_fraction + "," + high_blood_pressure + "," + platelets + "," + serum_creatinine + "," + serum_sodium + "," + sex + "," + smoking + "," + death_event;
        }
    }
    public static void main(String[] args) throws IOException{
        ArrayList<Patient> allPatients = new ArrayList<>();
        try(BufferedReader br = new BufferedReader(new FileReader("/Users/jake/Desktop/AI-AI/A2/heart.csv")))
        {
            String line;
            while((line = br.readLine()) != null)
            {
                if(!line.trim().isEmpty()) 
                {
                    allPatients.add(new Patient(line));
                }
            }
        }
        ArrayList<Patient> diedPatients = new ArrayList<>();
        ArrayList<Patient> survivedPatients = new ArrayList<>();

        for(Patient p: allPatients)
        {
            if(p.death_event.equals("died"))
            {
                diedPatients.add(p);
            }
            else
            {
                survivedPatients.add(p);
            }
        }
        System.out.println("Died Patients: " + diedPatients.size());
        System.out.println("Survived Patients: " + survivedPatients.size());
        System.out.println("Total Patients: " + allPatients.size());
        System.out.println("Died Percentage: " + (diedPatients.size() * 100.0 / allPatients.size()) + "%"); 

        Collections.shuffle(diedPatients);
        Collections.shuffle(survivedPatients);

        int nFolds = 10;
        ArrayList<ArrayList<Patient>> folds = new ArrayList<>();
        for(int i = 0; i < nFolds; i++)
        {
            folds.add(new ArrayList<>());
        }
        int amountOfDiedPerFold = diedPatients.size()/nFolds;
        int moduliDied = diedPatients.size() % nFolds;
        int diedIndex = 0;

        for(int fold = 0; fold < nFolds; fold++)
        {
           int numDied = amountOfDiedPerFold + (fold < moduliDied ? 1 : 0);

           for(int i = 0; i<numDied; i++)
           {
               folds.get(fold).add(diedPatients.get(diedIndex++));
           }
        }
        
        int amountOfSurvivedPerFold = survivedPatients.size()/nFolds;
        int moduliSurvived = survivedPatients.size() % nFolds;
        int survivedIndex = 0;
        
        for(int fold = 0; fold <nFolds; fold++)
        {
            int numSurvived = amountOfSurvivedPerFold + (fold < moduliSurvived ? 1 : 0);

            for(int i = 0; i<numSurvived; i++)
            {
                folds.get(fold).add(survivedPatients.get(survivedIndex++));
            }
        }
        for(ArrayList<Patient> fold: folds)
        {
            Collections.shuffle(fold);
        }

        try(PrintWriter writer = new PrintWriter("heart-folds.csv"))
        {
            for(int i = 0; i<nFolds; i++)
            {
                writer.println("fold" + (i + 1));

                for(Patient patient: folds.get(i))
                {
                    writer.println(patient.toString());
                }
                if(i<nFolds-1)
                {
                    writer.println();
                }
            }
        }
        System.out.println("Stratified folds created and written to heart-folds.csv");
        System.out.println("\nVerification: ");

        for(int i = 0; i<nFolds; i++)
        {
            List<Patient> fold = folds.get(i);
            int foldDied = 0;

            for(Patient patient: fold)
            {
                if(patient.death_event.equals("died"))
                {
                    foldDied++;
                }
            }
            double ratio = (foldDied * 100.0)/fold.size();

            System.out.printf("Fold %d: %d patients, %d died (%.1f%% died)\n", i+1, fold.size(), foldDied, ratio);
        }
    }
    
}
