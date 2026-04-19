import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String filename = "/Users/jake/Desktop/AI-AI/A2/heart.csv";
        String test_data = "/Users/jake/Desktop/AI-AI/A2/test_data.csv";
        Program program = new Program();

        // Read training data
        try (Scanner scanner = new Scanner(new File(filename))) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] data = line.split(",");
                String age = data[0].trim();
                boolean anaemia = data[1].trim().equals("yes");
                CPK cpk = null;
                switch (data[2].trim()) {
                    case "normal": cpk = CPK.NORMAL; break;
                    case "high": cpk = CPK.HIGH; break;
                    case "very-high": cpk = CPK.VERY_HIGH; break;
                    case "severely-high": cpk = CPK.SEVERELY_HIGH; break;
                }
                boolean diabetes = data[3].trim().equals("yes");
                Ejection_Fraction ejection_fraction = null;
                switch (data[4].trim()) {
                    case "low": ejection_fraction = Ejection_Fraction.LOW; break;
                    case "mildly-low": ejection_fraction = Ejection_Fraction.MILDLY_LOW; break;
                    case "borderline":
                    case "boarderline": ejection_fraction = Ejection_Fraction.BOARDERLINE; break;
                    case "normal": ejection_fraction = Ejection_Fraction.NORMAL; break;
                }
                boolean high_blood_pressure = data[5].trim().equals("yes");
                Platelets platelets = null;
                switch (data[6].trim()) {
                    case "low": platelets = Platelets.LOW; break;
                    case "normal": platelets = Platelets.NORMAL; break;
                    case "high": platelets = Platelets.HIGH; break;
                    case "very-high": platelets = Platelets.VERY_HIGH; break;
                }
                Serum_Creatinine serum_creatinine = null;
                switch (data[7].trim()) {
                    case "low": serum_creatinine = Serum_Creatinine.LOW; break;
                    case "normal": serum_creatinine = Serum_Creatinine.NORMAL; break;
                    case "high": serum_creatinine = Serum_Creatinine.HIGH; break;
                }
                Serum_Sodium serum_sodium = null;
                switch (data[8].trim()) {
                    case "low": serum_sodium = Serum_Sodium.LOW; break;
                    case "normal": serum_sodium = Serum_Sodium.NORMAL; break;
                    case "high": serum_sodium = Serum_Sodium.HIGH; break;
                }
                Sex sex = null;
                switch (data[9].trim()) {
                    case "M": sex = Sex.M; break;
                    case "F": sex = Sex.F; break;
                }
                boolean smoking = data[10].trim().equals("yes") || data[10].trim().equals("true");
                Death_Event death_event = null;
                if (data.length > 11) {
                    death_event = data[11].trim().equalsIgnoreCase("died") ? Death_Event.DIED : Death_Event.SURVIVED;
                }
                Node node = new Node(age, anaemia, cpk, diabetes, ejection_fraction, high_blood_pressure, platelets, serum_creatinine, serum_sodium, sex, smoking, death_event);
                program.addChild(node);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Read test data
        try (Scanner scanner1 = new Scanner(new File(test_data))) {
            while (scanner1.hasNextLine()) {
                String line = scanner1.nextLine();
                String[] data = line.split(",");
                String age = data[0].trim();
                boolean anaemia = data[1].trim().equals("yes");
                CPK cpk = null;
                switch (data[2].trim()) {
                    case "normal": cpk = CPK.NORMAL; break;
                    case "high": cpk = CPK.HIGH; break;
                    case "very-high": cpk = CPK.VERY_HIGH; break;
                    case "severely-high": cpk = CPK.SEVERELY_HIGH; break;
                }
                boolean diabetes = data[3].trim().equals("yes");
                Ejection_Fraction ejection_fraction = null;
                switch (data[4].trim()) {
                    case "low": ejection_fraction = Ejection_Fraction.LOW; break;
                    case "mildly-low": ejection_fraction = Ejection_Fraction.MILDLY_LOW; break;
                    case "borderline":
                    case "boarderline": ejection_fraction = Ejection_Fraction.BOARDERLINE; break;
                    case "normal": ejection_fraction = Ejection_Fraction.NORMAL; break;
                }
                boolean high_blood_pressure = data[5].trim().equals("yes");
                Platelets platelets = null;
                switch (data[6].trim()) {
                    case "low": platelets = Platelets.LOW; break;
                    case "normal": platelets = Platelets.NORMAL; break;
                    case "high": platelets = Platelets.HIGH; break;
                    case "very-high": platelets = Platelets.VERY_HIGH; break;
                }
                Serum_Creatinine serum_creatinine = null;
                switch (data[7].trim()) {
                    case "low": serum_creatinine = Serum_Creatinine.LOW; break;
                    case "normal": serum_creatinine = Serum_Creatinine.NORMAL; break;
                    case "high": serum_creatinine = Serum_Creatinine.HIGH; break;
                }
                Serum_Sodium serum_sodium = null;
                switch (data[8].trim()) {
                    case "low": serum_sodium = Serum_Sodium.LOW; break;
                    case "normal": serum_sodium = Serum_Sodium.NORMAL; break;
                    case "high": serum_sodium = Serum_Sodium.HIGH; break;
                }
                Sex sex = null;
                switch (data[9].trim()) {
                    case "M": sex = Sex.M; break;
                    case "F": sex = Sex.F; break;
                }
                boolean smoking = data[10].trim().equals("yes") || data[10].trim().equals("true");
                Node node = new Node(age, anaemia, cpk, diabetes, ejection_fraction, high_blood_pressure, platelets, serum_creatinine, serum_sodium, sex, smoking);
                program.addTestingData(node);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        Map<String, Death_Event> decisionTree1 = program.findAgeValue();
        for (Map.Entry<String, Death_Event> entry : decisionTree1.entrySet()) {
            System.out.println("Age: " + entry.getKey() + " => Death Event: " + entry.getValue());
        }
        // Run KNN classification
        int k = (int) program.amount_Of_Values(); // sqrt of training data size
        ArrayList<String> knnResults = program.classify_knn(filename, test_data, k);
        
        // Print only the results in requested format
        System.out.println("=== KNN Classification Results (k=" + k + ") ===");
        for (int i = 0; i < knnResults.size(); i++) {
            System.out.println("Test_data" + (i + 1) + ": " + knnResults.get(i));
        }
    }
}