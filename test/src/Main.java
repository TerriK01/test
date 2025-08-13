//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        String[][] speed = {{"129km", "135km", "139km"}, {"155km", "129km", "175km"}, {"129km", "130km", "185km"}, {"195km", "155km", "122km"}};
        String[] months = {" JAN", " FEB", " MAR"};
        String[] cities = {"JHB", "DBE", "CTN", "PE"};

       System.out.println("*********************************************");
       System.out.println("SPEEDING FINES REPORT");
       System.out.println("*********************************************");

        System.out.print("\t\t");
        for (String month : months) {
            System.out.print( month + "\t\t");
        }
        System.out.println();

        for (int i = 0; i < cities.length; i++) {
            System.out.print(cities[i] + "\t\t");
            for (int j = 0; j < months.length; j++) {
                System.out.print(speed[i][j] + "\t\t");
            }
            System.out.println();
        }

        System.out.println("*********************************************");
        System.out.println("SPEEDING FINES STATISTICS");
        System.out.println("*********************************************");

    }
    int value = 0;
    int minimum=0 ;
    int maximum =0;






    }







