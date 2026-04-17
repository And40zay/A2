import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.AbstractMap;

enum CPK {
    NORMAL,
    HIGH,
    VERY_HIGH,
    SEVERELY_HIGH;
}

enum Ejection_Fraction {
    LOW,
    MILDLY_LOW,
    BOARDERLINE,
    NORMAL;
}

enum Sex {
    M,
    F;
}

enum Platelets {
    LOW,
    NORMAL,
    HIGH,
    VERY_HIGH;
}

enum Serum_Creatinine {
    LOW,
    NORMAL,
    HIGH;
}

enum Serum_Sodium {
    LOW,
    NORMAL,
    HIGH;
}

enum Death_Event {
    DIED,
    SURVIVED;
}

class Node {
    String age;
    boolean aniemia;
    CPK cpk;
    boolean diabetes;
    Ejection_Fraction ejection_fraction;
    boolean high_blood_pressure;
    Platelets platelets;
    Serum_Creatinine serum_creatinine;
    Serum_Sodium serum_sodium;
    Sex sex;
    boolean smoking;
    Death_Event death_event;

    public Node(String age,boolean aniemia,CPK cpk, boolean diabetes,Ejection_Fraction ejection_fraction, boolean high_blood_pressure, Platelets platelets, Serum_Creatinine serum_creatinine,Serum_Sodium serum_sodium,Sex sex, boolean smoking,Death_Event death_event) 
    {
        this.age = age;
        this.aniemia = aniemia;
        this.cpk = cpk;
        this.diabetes = diabetes;
        this.ejection_fraction = ejection_fraction;
        this.high_blood_pressure = high_blood_pressure;
        this.platelets = platelets;
        this.serum_creatinine = serum_creatinine;
        this.serum_sodium = serum_sodium;
        this.sex = sex;
        this.smoking = smoking;
        this.death_event = death_event;
    }
    public Node(String age,boolean aniemia,CPK cpk, boolean diabetes,Ejection_Fraction ejection_fraction, boolean high_blood_pressure, Platelets platelets, Serum_Creatinine serum_creatinine,Serum_Sodium serum_sodium,Sex sex, boolean smoking)
    {
        this.age = age;
        this.aniemia = aniemia;
        this.cpk = cpk;
        this.diabetes = diabetes;
        this.ejection_fraction = ejection_fraction;
        this.high_blood_pressure = high_blood_pressure;
        this.platelets = platelets;
        this.serum_creatinine = serum_creatinine;
        this.serum_sodium = serum_sodium;
        this.sex = sex;
        this.smoking = smoking;
    }

    public String getAge() {
        return age;
    }

    public boolean getAniemia() {
        return aniemia;
    }

    public boolean getHigh_blood_pressure() {
        return high_blood_pressure;
    }

    public CPK getCpk() {
        return cpk;
    }

    public boolean getDiabetes() {
        return diabetes;
    }

    public Ejection_Fraction getEjection_fraction() {
        return ejection_fraction;
    }

    public Sex getSex() {
        return sex;
    }

    public Platelets getPlatelets() {
        return platelets;
    }

    public Serum_Creatinine getSerum_creatinine() {
        return serum_creatinine;
    }

    public Serum_Sodium getSerum_sodium() {
        return serum_sodium;
    }

    public boolean getSmoking() {
        return smoking;
    }

    public Death_Event getDeath_event() {
        return death_event;
    }
    public String toString() {
        return "Death Event: " + death_event;
    }
}

public class Program {
    Node root;
    static ArrayList<Node> training_data = new ArrayList<>();
    static ArrayList<Node> testing_data = new ArrayList<>();

    public Program() {
        this.root = null;
    }
    public void addTestingData(Node node) {
        testing_data.add(node);
    }

    public void addChild(Node node) {
        training_data.add(node);
    }
    public static double amount_Of_Values()
    {
        int count = 0;
        for(Node node: training_data)
        {
            count++;
        }
        double a = (int)count;
        double b = Math.sqrt(a);
        return Math.floor(b);

    }
    public static ArrayList<String> findAgeValue()
    {
        ArrayList<String> age_list = new ArrayList<>();
        for(Node node: training_data)
        {
            String age = node.getAge();
            age_list.add(age);
        }
        return age_list;
    }
    public static ArrayList<Boolean> findAniemiaValue()
    {
        ArrayList<Boolean> aniemia_list = new ArrayList<>();
        for(Node node: training_data)
        {
            boolean aniemia = node.getAniemia();
            aniemia_list.add(aniemia);
        }
        return aniemia_list;
    }
    public static ArrayList<CPK> findCpkValue()
    {
        ArrayList<CPK> cpk_list = new ArrayList<>();
        for(Node node: training_data)        {
            CPK cpk = node.getCpk();
            cpk_list.add(cpk);
        }
        return cpk_list;
    }
    public static ArrayList<Boolean> findDiabetesValue()
    {
        ArrayList<Boolean> diabetes_list = new ArrayList<>();
        for(Node node: training_data)        {
            boolean diabetes = node.getDiabetes();
            diabetes_list.add(diabetes);
        }
        return diabetes_list;
    }
    public static ArrayList<Ejection_Fraction> findEjectionFractionValue()
    {
        ArrayList<Ejection_Fraction> ejection_fraction_list = new ArrayList<>();
        for(Node node: training_data)        {
            Ejection_Fraction ejection_fraction = node.getEjection_fraction();
            ejection_fraction_list.add(ejection_fraction);
        }
        return ejection_fraction_list;
    }
    public static ArrayList<Boolean> findHighBloodPressureValue()
    {
        ArrayList<Boolean> high_blood_pressure_list = new ArrayList<>();
        for(Node node: training_data)        {
            boolean high_blood_pressure = node.getHigh_blood_pressure();
            high_blood_pressure_list.add(high_blood_pressure);
        }
        return high_blood_pressure_list;
    }
    public static ArrayList<Platelets> findPlateletsValue()
    {
        ArrayList<Platelets> platelets_list = new ArrayList<>();
        for(Node node: training_data)        {
            Platelets platelets = node.getPlatelets();
            platelets_list.add(platelets);
        }
        return platelets_list;
    }
    public static ArrayList<Serum_Creatinine> findSerumCreatinineValue()
    {
        ArrayList<Serum_Creatinine> serum_creatinine_list = new ArrayList<>();
        for(Node node: training_data)        {
            Serum_Creatinine serum_creatinine = node.getSerum_creatinine();
            serum_creatinine_list.add(serum_creatinine);
        }
        return serum_creatinine_list;
    }
    public static ArrayList<Serum_Sodium> findSerumSodiumValue()
    {
        ArrayList<Serum_Sodium> serum_sodium_list = new ArrayList<>();
        for(Node node: training_data)        {
            Serum_Sodium serum_sodium = node.getSerum_sodium();
            serum_sodium_list.add(serum_sodium);
        }
        return serum_sodium_list;
    } 
    public static ArrayList<Sex> findSexValue()
    {
        ArrayList<Sex> sex_list = new ArrayList<>();
        for(Node node: training_data)        {
            Sex sex = node.getSex();
            sex_list.add(sex);
        }
        return sex_list;
    }
    public static ArrayList<Boolean> findSmokingValue()
    {
        ArrayList<Boolean> smoking_list = new ArrayList<>();
        for(Node node: training_data)        {
            boolean smoking = node.getSmoking();
            smoking_list.add(smoking);
        }
        return smoking_list;
    }
    public static ArrayList<Death_Event> findDeathEventValue()
    {
        ArrayList<Death_Event> death_event_list = new ArrayList<>();
        for(Node node: training_data)        {
            Death_Event death_event = node.getDeath_event();
            death_event_list.add(death_event);
        }
        return death_event_list;
    }
    public static ArrayList<ArrayList<Map.Entry<Double, Node>>> preformDataPreprocessing()
    {
        ArrayList<ArrayList<Map.Entry<Double, Node>>> all_distances = new ArrayList<>();
        for(Node node: testing_data)
        {
            ArrayList<Map.Entry<Double, Node>> distances_for_test_node = new ArrayList<>();
            for(Node child: training_data)
            {
                int count = 0;
                int count1 = 0;
                int count2 = 0;
                int count3 = 0;
                int count4 = 0;
                int count5 = 0;
                int count6 = 0;
                int count7 = 0;
                int count8 = 0;
                int count9 = 0;
                int count10 = 0;

                if(!node.getAge().equals(child.getAge()))
                    count = 1;

                if(node.getAniemia() != child.getAniemia())
                    count1 = 1;

                if(node.getCpk() != child.getCpk())
                    count2 = 1;

                if(node.getDiabetes() != child.getDiabetes())
                    count3 = 1;

                if(node.getEjection_fraction() != child.getEjection_fraction())
                    count4 = 1; System.out.println(entry.getKey() + entry.getValue());

                if(node.getHigh_blood_pressure() != child.getHigh_blood_pressure())
                    count5 = 1;

                if(node.getPlatelets() != child.getPlatelets())
                    count6 = 1;

                if(node.getSerum_creatinine() != child.getSerum_creatinine())
                    count7 = 1;

                if(node.getSerum_sodium() != child.getSerum_sodium())
                    count8 = 1;

                if(node.getSex() != child.getSex())
                    count9 = 1;

                if(node.getSmoking() != child.getSmoking())
                    count10 = 1;

                double euclidianDistance = Math.sqrt(count + count1 + count2 + count3 + count4 + count5 + count6 + count7 + count8 + count9 + count10);
                distances_for_test_node.add(new AbstractMap.SimpleEntry<>(euclidianDistance, child));
            }
            all_distances.add(distances_for_test_node);
        }
        return all_distances;
    }

    public ArrayList<String> classify_knn(String training_filename, String testing_filename, int k) {
        preformDataPreprocessing();
        k = (int)amount_Of_Values();
        return new ArrayList<>();
    }

    public ArrayList<String> classify_dt(String training_filename, String testing_filename) {
        return new ArrayList<>();
    }

    public ArrayList<String> classify_knnplus(String training_filename, String testing_filename, int k) {
        return new ArrayList<>();
    }

    public ArrayList<String> classify_dtplus(String training_filename, String testing_filename) {
        return new ArrayList<>();
    }
}

