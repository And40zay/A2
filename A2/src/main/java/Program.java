import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Map;

enum Age {
    AGE_50_60("[50-60]"),
    AGE_61_70("[61-70]"),
    AGE_71_80("[71-80]"),
    AGE_81_90("[81-90]"),
    AGE_91_100("[91-100]");

    private String ageRange;

    Age(String ageRange) {
        this.ageRange = ageRange;
    }

    public String getAgeRange() {
        return ageRange;
    }
}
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
    boolean aniemia;//done
    CPK cpk;//done
    boolean diabetes;//done
    Ejection_Fraction ejection_fraction;//done
    boolean high_blood_pressure;//done
    Platelets platelets;//done
    Serum_Creatinine serum_creatinine;//done
    Serum_Sodium serum_sodium;//done
    Sex sex;//done
    boolean smoking;//done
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
class DistanceEntry {
    double distance;
    int index;
    Node node;

    public DistanceEntry(double distance, int index, Node node) {
        this.distance = distance;
        this.index = index;
        this.node = node;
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
    private static void sortDistances(ArrayList<DistanceEntry> distances) 
    {
        for(int i = 0; i < distances.size() - 1; i++) 
        {
            for(int j = 0; j < distances.size() - i - 1; j++) 
            {
                DistanceEntry a = distances.get(j);
                DistanceEntry b = distances.get(j + 1);
                
                // Compare by distance first, then by index for ties
                boolean shouldSwap = false;
                if(a.distance > b.distance) 
                {
                    shouldSwap = true;
                } 
                else if(a.distance == b.distance && a.index > b.index) 
                {
                    shouldSwap = true;
                }
                
                if(shouldSwap) 
                {
                    distances.set(j, b);
                    distances.set(j + 1, a);
                }
            }
        }
    }
    public static double Death_Event_died()
    {
        int count_yes = 0;
        for(Node node: training_data)
        {
            if(node.getDeath_event() == Death_Event.DIED)
            {
                count_yes++;
            }
        }
        return count_yes;
    }
    public static double Death_Event_Survived()
    {
        int count_no = 0;
        for(Node node: training_data)
        {
            if(node.getDeath_event() == Death_Event.SURVIVED)
            {
                count_no++;
            }
        }
        return count_no;
    }
    public static double entropy_Death_Event()
    {
        double death_event_died = Death_Event_died();
        double death_event_survived = Death_Event_Survived();
        double total = training_data.size();
        double entropy = -(death_event_died/total) * Math.log(death_event_died/total)/Math.log(2) - (death_event_survived/total) * Math.log(death_event_survived/total)/Math.log(2);
        return entropy;
    }
    public static double age_40_50()
    {
        int count_yes = 0;
        for(Node node: training_data)
        {
            if(node.getAge().equals("[40-50]"))
            {
                count_yes++;
            }
        }
        return count_yes;
    }
    public static double age_51_60()
    {
        int count_yes = 0;
        for(Node node: training_data)
        {
            if(node.getAge().equals("[51-60]"))
            {
                count_yes++;
            }
        }
        return count_yes;
    }
    
    public static double age_61_70()
    {
        int count_yes = 0;
        for(Node node: training_data)
        {
            if(node.getAge().equals("[61-70]"))
            {
                count_yes++;
            }
        }
        return count_yes;
    }
    public static double age70plus()
    {
        int count = 0;
        for(Node node: training_data)
        {
            if(node.getAge().equals("70plus"))
            {
                count++;
            }
        }
        return count;
    }
    public static double entropy_Age()
    {
        double age_40_50 = age_40_50();
        double age_51_60 = age_51_60();
        double age_61_70 = age_61_70();
        double age_70plus = age70plus();
        double total = training_data.size();
        double entropy = -(age_40_50/total) * Math.log(age_40_50/total)/Math.log(2) - (age_51_60/total) * Math.log(age_51_60/total)/Math.log(2) - (age_61_70/total) * Math.log(age_61_70/total)/Math.log(2) - (age_70plus/total) * Math.log(age_70plus/total)/Math.log(2);
        return entropy;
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
    public static double yes_Aniemia()
    {
        int count_yes = 0;
        for(Node node: training_data)
        {
            if(node.getAniemia() == true)
            {
                count_yes++;
            }
        }
        return count_yes;
    }
    public static double no_Aniemia()
    {
        int count_no = 0;
        for(Node node: training_data)
        {
            if(node.getAniemia() == false)
            {
                count_no++;
            }
        }
        return count_no;
    }
    public static double entropy_Aniemia()
    {
        double yes_aniemia = yes_Aniemia();
        double no_aniemia = no_Aniemia();
        double total = training_data.size();
        double entropy = -(yes_aniemia/total) * Math.log(yes_aniemia/total)/Math.log(2) - (no_aniemia/total) * Math.log(no_aniemia/total)/Math.log(2);
        return entropy;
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
    public static double CPK_Normal()
    {
        int count_yes = 0;
        for(Node node: training_data)
        {
            if(node.getCpk() == CPK.NORMAL)
            {
                count_yes++;
            }
        }
        return count_yes;
    }
    public static double CPK_High()
    {
        int count_yes = 0;
        for(Node node: training_data)
        {
            if(node.getCpk() == CPK.HIGH)
            {
                count_yes++;
            }
        }
        return count_yes;
    }
    public static double CPK_Very_High()
    {
        int count_yes = 0;
        for(Node node: training_data)        {
            if(node.getCpk() == CPK.VERY_HIGH)
            {
                count_yes++;
            }
        }
        return count_yes;
    }
    public static double CPK_Severely_High()
    {
        int count_yes = 0;
        for(Node node: training_data)        {
            if(node.getCpk() == CPK.SEVERELY_HIGH)
            {
                count_yes++;
            }
        }        return count_yes;
    }   
    public static double entropy_Cpk()
    {
        double cpk_normal = CPK_Normal();
        double cpk_high = CPK_High();
        double cpk_very_high = CPK_Very_High();
        double cpk_severely_high = CPK_Severely_High();
        double total = training_data.size();
        double entropy = -(cpk_normal/total) * Math.log(cpk_normal/total)/Math.log(2) - (cpk_high/total) * Math.log(cpk_high/total)/Math.log(2) - (cpk_very_high/total) * Math.log(cpk_very_high/total)/Math.log(2) - (cpk_severely_high/total) * Math.log(cpk_severely_high/total)/Math.log(2);
        return entropy;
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
    public static double diabetes_Yes()
    {
        int count_yes = 0;
        for(Node node: training_data)
        {
            if(node.getDiabetes() == true)
            {
                count_yes++;
            }
        }
        return count_yes;
    }
    public static double diabetes_No()
    {
        int count_no = 0;
        for(Node node: training_data)
        {
            if(node.getDiabetes() == false)
            {
                count_no++;
            }
        }
        return count_no;
    }
    public static double entropy_Diabetes()
    {
        double diabetes_yes = diabetes_Yes();
        double diabetes_no = diabetes_No();
        double total = diabetes_yes + diabetes_no;
        double entropy = -(diabetes_yes/total) * Math.log(diabetes_yes/total)/Math.log(2) - (diabetes_no/total) * Math.log(diabetes_no/total)/Math.log(2);
        return entropy;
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
    public double ejection_fraction_Low()
    {
        int count_yes = 0;
        for(Node node: training_data)
        {
            if(node.getEjection_fraction() == Ejection_Fraction.LOW)
            {
                count_yes++;
            }
        }
        return count_yes;
    }
    public double ejection_fraction_Mildly_Low()
    {
        int count_yes = 0;
        for(Node node: training_data)        {
            if(node.getEjection_fraction() == Ejection_Fraction.MILDLY_LOW)
            {
                count_yes++;
            }
        }        
        return count_yes;
    }
    public double ejection_fraction_Boarderline()
    {
        int count_yes = 0;
        for(Node node: training_data)        {
            if(node.getEjection_fraction() == Ejection_Fraction.BOARDERLINE)
            {
                count_yes++;
            }
        }        
        return count_yes;
    }
    public double ejection_fraction_Normal()
    {
        int count_yes = 0;
        for(Node node: training_data)        {
            if(node.getEjection_fraction() == Ejection_Fraction.NORMAL)
            {
                count_yes++;
            }
        }        
        return count_yes;
    }
    public double entropy_Ejection_Fraction()
    {
        double ejection_fraction_low = ejection_fraction_Low();
        double ejection_fraction_mildly_low = ejection_fraction_Mildly_Low();
        double ejection_fraction_boarderline = ejection_fraction_Boarderline();
        double ejection_fraction_normal = ejection_fraction_Normal();
        double total = ejection_fraction_low + ejection_fraction_mildly_low + ejection_fraction_boarderline + ejection_fraction_normal;
        double entropy = -(ejection_fraction_low/total) * Math.log(ejection_fraction_low/total)/Math.log(2) - (ejection_fraction_mildly_low/total) * Math.log(ejection_fraction_mildly_low/total)/Math.log(2) - (ejection_fraction_boarderline/total) * Math.log(ejection_fraction_boarderline/total)/Math.log(2) - (ejection_fraction_normal/total) * Math.log(ejection_fraction_normal/total)/Math.log(2);
        return entropy;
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
    public static double high_blood_pressure_NO()
    {
        int count_no = 0;
        for(Node node: training_data)
        {
            if(node.getHigh_blood_pressure() == false)
            {
                count_no++;
            }
        }
        return count_no;
    }
    public static double high_blood_pressure_Yes()
    {
        int count_yes = 0;
        for(Node node: training_data)
        {
            if(node.getHigh_blood_pressure() == true)
            {
                count_yes++;
            }
        }
        return count_yes;
    }
    public static double high_blood_pressure_Entropy()
    {
        double high_blood_pressure_yes = high_blood_pressure_Yes();
        double high_blood_pressure_no = high_blood_pressure_NO();
        double total = high_blood_pressure_yes + high_blood_pressure_no;
        double entropy = -(high_blood_pressure_yes/total) * Math.log(high_blood_pressure_yes/total)/Math.log(2) - (high_blood_pressure_no/total) * Math.log(high_blood_pressure_no/total)/Math.log(2);
        return entropy;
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
    public static double platelets_Low()
    {
        int count_yes = 0;
        for(Node node: training_data)
        {
            if(node.getPlatelets() == Platelets.LOW)
            {
                count_yes++;
            }
        }
        return count_yes;
    }
    public static double platelets_Normal()
    {
        int count_yes = 0;
        for(Node node: training_data)        {
            if(node.getPlatelets() == Platelets.NORMAL)
            {
                count_yes++;
            }
        }        
        return count_yes;
    }
    public static double platelets_High()
    {
        int count_yes = 0;
        for(Node node: training_data)        {
            if(node.getPlatelets() == Platelets.HIGH)
            {
                count_yes++;
            }
        }        
        return count_yes;
    }
    public static double platelets_Very_High()
    {
        int count_yes = 0;
        for(Node node: training_data)        {
            if(node.getPlatelets() == Platelets.VERY_HIGH)
            {
                count_yes++;
            }
        }        
        return count_yes;
    }  
    public static double entropy_Platelets()
    {
        double platelets_low = platelets_Low();
        double platelets_normal = platelets_Normal();
        double platelets_high = platelets_High();
        double platelets_very_high = platelets_Very_High();
        double total = platelets_low + platelets_normal + platelets_high + platelets_very_high;
        double entropy = -(platelets_low/total) * Math.log(platelets_low/total)/Math.log(2) - (platelets_normal/total) * Math.log(platelets_normal/total)/Math.log(2) - (platelets_high/total) * Math.log(platelets_high/total)/Math.log(2) - (platelets_very_high/total) * Math.log(platelets_very_high/total)/Math.log(2);
        return entropy;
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
    public static double serum_creatinine_Low()
    {
        int count_yes = 0;
        for(Node node: training_data)
        {
            if(node.getSerum_creatinine() == Serum_Creatinine.LOW)
            {
                count_yes++;
            }
        }
        return count_yes;
    }
    public static double serum_creatinine_Normal()
    {
        int count_yes = 0;
        for(Node node: training_data)        {
            if(node.getSerum_creatinine() == Serum_Creatinine.NORMAL)
            {
                count_yes++;
            }
        }        
        return count_yes;
    }
    public static double serum_creatinine_High()
    {
        int count_yes = 0;
        for(Node node: training_data)        {
            if(node.getSerum_creatinine() == Serum_Creatinine.HIGH)
            {
                count_yes++;
            }        }        
        return count_yes;
    }
    public static double entropy_Serum_Creatinine()
    {
        double serum_creatinine_low = serum_creatinine_Low();
        double serum_creatinine_normal = serum_creatinine_Normal();
        double serum_creatinine_high = serum_creatinine_High();
        double total = serum_creatinine_low + serum_creatinine_normal + serum_creatinine_high;
        double entropy = -(serum_creatinine_low/total) * Math.log(serum_creatinine_low/total)/Math.log(2) - (serum_creatinine_normal/total) * Math.log(serum_creatinine_normal/total)/Math.log(2) - (serum_creatinine_high/total) * Math.log(serum_creatinine_high/total)/Math.log(2);
        return entropy;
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
    public static double serum_sodium_Low()
    {
        int count_yes = 0;
        for(Node node: training_data)
        {
            if(node.getSerum_sodium() == Serum_Sodium.LOW)
            {
                count_yes++;
            }
        }
        return count_yes;
    }
    public static double serum_sodium_Normal()
    {
        int count_yes = 0;
        for(Node node: training_data)        
        {
            if(node.getSerum_sodium() == Serum_Sodium.NORMAL)
            {
                count_yes++;
            }        
        }        
        return count_yes;
    }
    public static double serum_sodium_High()    
    {
        int count_yes = 0;
        for(Node node: training_data)        
        {        
            if(node.getSerum_sodium() == Serum_Sodium.HIGH)
            {
                count_yes++;
            }        
        }        
        return count_yes;
    }
    public static double entropy_Serum_Sodium()
    {
        double serum_sodium_low = serum_sodium_Low();
        double serum_sodium_normal = serum_sodium_Normal();
        double serum_sodium_high = serum_sodium_High();
        double total = serum_sodium_low + serum_sodium_normal + serum_sodium_high;
        double entropy = -(serum_sodium_low/total) * Math.log(serum_sodium_low/total)/Math.log(2) - (serum_sodium_normal/total) * Math.log(serum_sodium_normal/total)/Math.log(2) - (serum_sodium_high/total) * Math.log(serum_sodium_high/total)/Math.log(2);
        return entropy;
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
    public static double find_Sex_M()
    {
        int count_yes = 0;
        for(Node node: training_data)
        {
            if(node.getSex() == Sex.M)
            {
                count_yes++;
            }
        }
        return (double)count_yes/training_data.size();
    }
    public static double find_Sex_F()
    {
        int count_yes = 0;
        for(Node node: training_data)
        {
            if(node.getSex() == Sex.F)
            {
                count_yes++;
            }
        }
        return (double)count_yes/training_data.size();
    }
    public static double find_sex_entropy()
    {
        double sex_m = find_Sex_M();
        double sex_f = find_Sex_F();
        double total = sex_f + sex_m;
        double entropy = -(sex_m/total) * Math.log(sex_m/total)/Math.log(2) - (sex_f/total) * Math.log(sex_f/total)/Math.log(2);
        return entropy;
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
    public static double smoking_Yes()
    {
        int count_yes = 0;
        for(Node node: training_data)
        {
            if(node.getSmoking() == true)
            {
                count_yes++;
            }
        }
        return count_yes;
    }
    public static double smoking_No()    
    {
        int count_no = 0;
        for(Node node: training_data)        
        {
            if(node.getSmoking() == false)            
            {
                count_no++; 
            }
        }
        return count_no;
    }
    public static double entropy_Smoking()
    {
        double smoking_yes = smoking_Yes();
        double smoking_no = smoking_No();
        double total = smoking_yes + smoking_no;
        double entropy = -(smoking_yes/total) * Math.log(smoking_yes/total)/Math.log(2) - (smoking_no/total) * Math.log(smoking_no/total)/Math.log(2);
        return entropy;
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
    public static double caluclateDeathEvent_True()
    {
        int count = 0;
        for(Node node: training_data)
        {
            if(node.getDeath_event() == Death_Event.DIED)
            {
                count++;
            }
        }
        return (double)count/training_data.size();
    }
    public static double caluclateDeathEvent_False()
    {
        int count = 0;
        for(Node node: training_data)
        {
            if(node.getDeath_event() == Death_Event.SURVIVED)
            {
                count++;
            }
        }
        return (double)count/training_data.size();
    }
    public static double calculateEntropy()
    {
        //I(x1/d,x2/y) = -(x1/d)ln(x1/d)/ln(2) - (x2/y)ln(x2/y)/ln(2)
        
        double death_event_true = caluclateDeathEvent_True();
        double death_event_false = caluclateDeathEvent_False();
        double entropy = -(death_event_true) * Math.log(death_event_true)/Math.log(2) - (death_event_false) * Math.log(death_event_false)/Math.log(2);
        return entropy;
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
                    count4 = 1;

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
    
    public static double calculateDistance(Node testNode, Node trainNode) {
        int count = 0;

        if(!testNode.getAge().equals(trainNode.getAge()))
            count++;
        if(testNode.getAniemia() != trainNode.getAniemia())
            count++;
        if(testNode.getCpk() != trainNode.getCpk())
            count++;
        if(testNode.getDiabetes() != trainNode.getDiabetes())
            count++;
        if(testNode.getEjection_fraction() != trainNode.getEjection_fraction())
            count++;
        if(testNode.getHigh_blood_pressure() != trainNode.getHigh_blood_pressure())
            count++;
        if(testNode.getPlatelets() != trainNode.getPlatelets())
            count++;
        if(testNode.getSerum_creatinine() != trainNode.getSerum_creatinine())
            count++;
        if(testNode.getSerum_sodium() != trainNode.getSerum_sodium())
            count++;
        if(testNode.getSex() != trainNode.getSex())
            count++;
        if(testNode.getSmoking() != trainNode.getSmoking())
            count++;

        return Math.sqrt(count);
    }


    public ArrayList<String> classify_knn(String training_filename, String testing_filename, int k) {
        ArrayList<String> predictions = new ArrayList<>();

        // For each test node
        for(Node testNode : testing_data) 
        {
            ArrayList<DistanceEntry> distances = new ArrayList<>();

            // Calculate distance to every training node, preserving index for tie-breaking
            for(int i = 0; i < training_data.size(); i++) 
            {
                Node trainNode = training_data.get(i);
                double distance = calculateDistance(testNode, trainNode);
                distances.add(new DistanceEntry(distance, i, trainNode));
            }

            // Sort by distance, then by index (for tie-breaking: lower index has priority)
            sortDistances(distances);

            // Take k nearest neighbors
            int diedCount = 0;
            int survivedCount = 0;

            for(int i = 0; i < k && i < distances.size(); i++) 
            {
                DistanceEntry entry = distances.get(i);
                if(entry.node.getDeath_event() == Death_Event.DIED) 
                {
                    diedCount++;
                } 
                else 
                {
                    survivedCount++;
                }
            }

            // Voting: predict based on majority, ties go to DIED
            if(diedCount >= survivedCount) 
            {
                predictions.add("died");
            } 
            else 
            {
                predictions.add("survived");
            }
        }

        return predictions;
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



//P(survived/age) = P(age = 50-61)* E(survived, died) + P(age = 61-70)* E(survived, died) + P(age = 70-80)* E(survived, died) + P(age = 80-90)* E(survived, died) + P(age = 90-100)* E(survived, died)