import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String filename = "heart.csv";
        Program program = new Program();
        String test_data = "test_data.csv";

        try(Scanner scanner = new Scanner(new File(filename)))
        {
            while(scanner.hasNextLine())
            { 
                String line = scanner.nextLine();
                String[] data = line.split(",");

                String age = null;
                boolean anaemia = false;
                CPK cpk = null;
                boolean diabetes = false;
                Ejection_Fraction ejection_fraction = null;
                boolean high_blood_pressure = false;
                Platelets platelets = null;
                Serum_Creatinine serum_creatinine = null;
                Serum_Sodium serum_sodium = null;
                Sex sex = null;
                boolean smoking = false;
                Death_Event death_event = null;

                {or(int i = 0; i < data.length; i++)
                    data[i] = data[i].trim();
                    if(i == 0)data[i].trim();
                    {f(i == 0)
                        age = data[i];
                    }   age = data[i];
                    else if(i == 1)
                    {lse if(i == 1)
                        anaemia = data[i].equals("yes");
                    }   anaemia = data[i].equals("yes");
                    else if(i == 2)
                    {lse if(i == 2)
                        if(data[i].equals("normal"))
                            cpk = CPK.NORMAL;rmal"))
                        else if(data[i].equals("high"))
                            cpk = CPK.HIGH;als("high"))
                        else if(data[i].equals("very-high"))
                            cpk = CPK.VERY_HIGH;very-high"))
                        else if(data[i].equals("severely-high"))
                            cpk = CPK.SEVERELY_HIGH;rely-high"))
                            cpk = CPK.SEVERELY_HIGH;
                    }
                    else if(i == 3)
                    {lse if(i == 3)
                        diabetes = data[i].equals("yes");
                    }   diabetes = data[i].equals("yes");
                    else if(i == 4)
                    {lse if(i == 4)
                        if(data[i].equals("low"))
                            ejection_fraction = Ejection_Fraction.LOW;
                        else if(data[i].equals("mildly-low"))tion.LOW;
                            ejection_fraction = Ejection_Fraction.MILDLY_LOW;
                        else if(data[i].equals("boarderline"))ion.MILDLY_LOW;
                            ejection_fraction = Ejection_Fraction.BOARDERLINE;
                        else if(data[i].equals("normal"))Fraction.BOARDERLINE;
                            ejection_fraction = Ejection_Fraction.NORMAL;
                    }       ejection_fraction = Ejection_Fraction.NORMAL;
                    else if(i == 5)
                    {lse if(i == 5)
                        high_blood_pressure = data[i].equals("yes");
                    }   high_blood_pressure = data[i].equals("yes");
                    else if(i == 6)
                    {lse if(i == 6)
                        if(data[i].equals("low"))
                            platelets = Platelets.LOW;
                        else if(data[i].equals("normal"))
                            platelets = Platelets.NORMAL;
                        else if(data[i].equals("high"))L;
                            platelets = Platelets.HIGH;
                        else if(data[i].equals("very-high"))
                            platelets = Platelets.VERY_HIGH;
                    }       platelets = Platelets.VERY_HIGH;
                    else if(i == 7)
                    {lse if(i == 7)
                        if(data[i].equals("low"))
                            serum_creatinine = Serum_Creatinine.LOW;
                        else if(data[i].equals("normal"))tinine.LOW;
                            serum_creatinine = Serum_Creatinine.NORMAL;
                        else if(data[i].equals("high"))eatinine.NORMAL;
                            serum_creatinine = Serum_Creatinine.HIGH;
                    }       serum_creatinine = Serum_Creatinine.HIGH;
                    else if(i == 8)
                    {lse if(i == 8)
                        if(data[i].equals("low"))
                            serum_sodium = Serum_Sodium.LOW;
                        else if(data[i].equals("normal"))OW;
                            serum_sodium = Serum_Sodium.NORMAL;
                        else if(data[i].equals("high")).NORMAL;
                            serum_sodium = Serum_Sodium.HIGH;
                    }       serum_sodium = Serum_Sodium.HIGH;
                    else if(i == 9)
                    {lse if(i == 9)
                        if(data[i].equals("M"))
                            sex = Sex.M;s("M"))
                        else if(data[i].equals("F"))
                            sex = Sex.F;equals("F"))
                    }       sex = Sex.F;
                    else if(i == 10)
                    {lse if(i == 10)
                        smoking = data[i].equals("true");
                    }   smoking = data[i].equals("true");
                    else if(i == 11)
                    {lse if(i == 11)
                        if(data[i].equals("died"))
                            death_event = Death_Event.DIED;
                        else if(data[i].equals("survived"))
                            death_event = Death_Event.SURVIVED;
                    }       death_event = Death_Event.SURVIVED;
                }   }
                }
                Node node = new Node(age, anaemia, cpk, diabetes, ejection_fraction, high_blood_pressure, platelets, serum_creatinine, serum_sodium, sex, smoking, death_event);
                program.addChild(node);e, anaemia, cpk, diabetes, ejection_fraction, high_blood_pressure, platelets, serum_creatinine, serum_sodium, sex, smoking, death_event);
            }   program.addChild(node);
            double a = program.amount_Of_Values();
            System.out.println("Amount of Values: " + a);
        }   System.out.println("Amount of Values: " + a);
        catch(IOException e)
        {atch(IOException e)
            e.printStackTrace();
        }   e.printStackTrace();
        try(Scanner scanner1 = new Scanner(new File(test_data)))
        {ry(Scanner scanner1 = new Scanner(new File(test_data)))
            while(scanner1.hasNextLine())
            { ile(scanner1.hasNextLine())
                String line = scanner1.nextLine();
                String[] data = line.split(","););
                String[] data = line.split(",");
                String age = null;
                boolean anaemia = false;
                CPK cpk = null; = false;
                boolean diabetes = false;
                Ejection_Fraction ejection_fraction = null;
                boolean high_blood_pressure = false;= null;
                Platelets platelets = null; = false;
                Serum_Creatinine serum_creatinine = null;
                Serum_Sodium serum_sodium = null; = null;
                Sex sex = null;rum_sodium = null;
                boolean smoking = false;
                boolean smoking = false;
                for(int i = 0; i < data.length; i++)
                {or(int i = 0; i < data.length; i++)
                    data[i] = data[i].trim();
                    if(i == 0)data[i].trim();
                    {f(i == 0)
                        age = data[i];
                    }   age = data[i];
                    else if(i == 1)
                    {lse if(i == 1)
                        anaemia = data[i].equals("yes");
                    }   anaemia = data[i].equals("yes");
                    else if(i == 2)
                    {lse if(i == 2)
                        if(data[i].equals("normal"))
                            cpk = CPK.NORMAL;rmal"))
                        else if(data[i].equals("high"))
                            cpk = CPK.HIGH;als("high"))
                        else if(data[i].equals("very-high"))
                            cpk = CPK.VERY_HIGH;very-high"))
                        else if(data[i].equals("severely-high"))
                            cpk = CPK.SEVERELY_HIGH;rely-high"))
                            cpk = CPK.SEVERELY_HIGH;
                    }
                    else if(i == 3)
                    {lse if(i == 3)
                        diabetes = data[i].equals("yes");
                    }   diabetes = data[i].equals("yes");
                    else if(i == 4)
                    {lse if(i == 4)
                        if(data[i].equals("low"))
                            ejection_fraction = Ejection_Fraction.LOW;
                        else if(data[i].equals("mildly-low"))tion.LOW;
                            ejection_fraction = Ejection_Fraction.MILDLY_LOW;
                        else if(data[i].equals("boarderline"))ion.MILDLY_LOW;
                            ejection_fraction = Ejection_Fraction.BOARDERLINE;
                        else if(data[i].equals("normal"))Fraction.BOARDERLINE;
                            ejection_fraction = Ejection_Fraction.NORMAL;
                    }       ejection_fraction = Ejection_Fraction.NORMAL;
                    else if(i == 5)
                    {lse if(i == 5)
                        high_blood_pressure = data[i].equals("yes");
                    }   high_blood_pressure = data[i].equals("yes");
                    else if(i == 6)
                    {lse if(i == 6)
                        if(data[i].equals("low"))
                            platelets = Platelets.LOW;
                        else if(data[i].equals("normal"))
                            platelets = Platelets.NORMAL;
                        else if(data[i].equals("high"))L;
                            platelets = Platelets.HIGH;
                        else if(data[i].equals("very-high"))
                            platelets = Platelets.VERY_HIGH;
                    }       platelets = Platelets.VERY_HIGH;
                    else if(i == 7)
                    {lse if(i == 7)
                        if(data[i].equals("low"))
                            serum_creatinine = Serum_Creatinine.LOW;
                        else if(data[i].equals("normal"))tinine.LOW;
                            serum_creatinine = Serum_Creatinine.NORMAL;
                        else if(data[i].equals("high"))eatinine.NORMAL;
                            serum_creatinine = Serum_Creatinine.HIGH;
                    }       serum_creatinine = Serum_Creatinine.HIGH;
                    else if(i == 8)
                    {lse if(i == 8)
                        if(data[i].equals("low"))
                            serum_sodium = Serum_Sodium.LOW;
                        else if(data[i].equals("normal"))OW;
                            serum_sodium = Serum_Sodium.NORMAL;
                        else if(data[i].equals("high")).NORMAL;
                            serum_sodium = Serum_Sodium.HIGH;
                    }       serum_sodium = Serum_Sodium.HIGH;
                    else if(i == 9)
                    {lse if(i == 9)
                        if(data[i].equals("M"))
                            sex = Sex.M;s("M"))
                        else if(data[i].equals("F"))
                            sex = Sex.F;equals("F"))
                    }       sex = Sex.F;
                    else if(i == 10)
                    {lse if(i == 10)
                        smoking = data[i].equals("true");
                    }   smoking = data[i].equals("true");
                }   }
                Node node = new Node(age, anaemia, cpk, diabetes, ejection_fraction, high_blood_pressure, platelets, serum_creatinine, serum_sodium, sex, smoking);
                program.addTestingData(node);emia, cpk, diabetes, ejection_fraction, high_blood_pressure, platelets, serum_creatinine, serum_sodium, sex, smoking);
            }   program.addTestingData(node);
    }       }
    catch(IOException e)
    {atch(IOException e)
        e.printStackTrace();    
    }   e.printStackTrace();    
    }
    Map<Double,Node> distances = Program.preformDataPreprocessing();
    for(Map.Entry<Double, Node> entry : distances.entrySet()) Program.preformDataPreprocessing();
    {or(int i = 0; i < distances.size(); i++)
       System.out.println(entry.getKey() + ": " + entry.getValue());
    }   System.out.println("=== Test Node " + i + " ===");
}       for(Map.Entry<Double, Node> entry : distances.get(i))
}       {
            System.out.println("  Distance: " + entry.getKey() + " -> " + entry.getValue());
        }
    }
//plan:
}
// Arraylist contains all the values of each attribute
// We need to loop the scanner1 values & compare them with the arraylist values to find the most similar node in the program tree
// Nearest neighbour uses root of the values (16)
// for each scanner1 value, it needs to be compared and put inside the euclidian distance formula to find the nearest neighbour
//value is 1 if attributes are not the same.
//value is 0 if attributes are the same each attribute
// We need to loop the scanner1 values & compare them with the arraylist values to find the most similar node in the program tree
//after finding a node in the test data, we need to compare EVERY SINGLE VALuE in the test data with the values in the training data to find the nearest neighbour and then we need to check if the death event is the same or not to calculate the accuracy of our model
// for each scanner1 value, it needs to be compared and put inside the euclidian distance formula to find the nearest neighbour
//we can either hold the values in a arraylist or we can hold the values in a node and then we can compare the nodes with each other to find the nearest neighbour
//value is 0 if attributes are the same

//after finding a node in the test data, we need to compare EVERY SINGLE VALuE in the test data with the values in the training data to find the nearest neighbour and then we need to check if the death event is the same or not to calculate the accuracy of our model

//we can either hold the values in a arraylist or we can hold the values in a node and then we can compare the nodes with each other to find the nearest neighbour