import java.io.File;
import java.io.IOException;
import java.util.Scanner;
import java.util.LinkedList;
import java.util.Queue;

public class prog1060hqueue {
    public static void main(String[] args) {
        try {
            var invntory = new Scanner(new File("Langdat/invntory.dat"));
            var transact = new Scanner(new File("Langdat/transact.dat"));
            String[] SC = new String[100];
            Queue<String> names = new LinkedList<>();
            Double[] SCMI = new Double[100];
            Queue<Double> mileage = new LinkedList<Double>();

            String[] C = new String[100];
            Queue<String> names2 = new LinkedList<>();
            Double[] CMI = new Double[100];
            Queue<Double> mileage2 = new LinkedList<Double>();

            String[] M = new String[100];
            Queue<String> names3 = new LinkedList<>();
            Double[] MMI = new Double[100];
            Queue<Double> mileage3 = new LinkedList<Double>();

            String[] W = new String[100];
            Queue<String> names4 = new LinkedList<>();
            Double[] WMI = new Double[100];
            Queue<Double> mileage4 = new LinkedList<Double>();

            String[] L = new String[100];
            Queue<String> names5 = new LinkedList<>();
            Double[] LMI = new Double[100];
            Queue<Double> mileage5 = new LinkedList<Double>();

            int cnt = 0;
            int cnt2 = 0;
            int cnt3 = 0;
            int cnt4 = 0;
            int cnt5 = 0;

                Queue<Double> mirented = new LinkedList<Double>();
                Queue<Double> mirented2 = new LinkedList<Double>();
                Queue<Double> mirented3 = new LinkedList<Double>();
                Queue<Double> mirented4 = new LinkedList<Double>();
                Queue<Double> mirented5 = new LinkedList<Double>();

            while (invntory.hasNext()) {
                String n = invntory.next();
                Double mi = invntory.nextDouble();
                if (n.substring(0, 1).equals("S")) {
                    String temp = n.substring(1);
                    names.add(temp);
                    mileage.add(mi);
                    cnt++;
                } else if (n.substring(0, 1).equals("C")) {
                    String temp = n.substring(1);
                    names2.add(temp);
                    mileage2.add(mi);
                    cnt2++;
                } else if (n.substring(0, 1).equals("M")) {
                    String temp = n.substring(1);
                    names3.add(temp);
                    mileage3.add(mi);
                    cnt3++;
                } else if (n.substring(0, 1).equals("W")) {
                    String temp = n.substring(1);
                    names4.add(temp);
                    mileage4.add(mi);
                    cnt4++;
                } else if (n.substring(0, 1).equals("L")) {
                    String temp = n.substring(1);
                    names5.add(temp);
                    mileage5.add(mi);
                    cnt5++;
                } else {
                    System.out.println("N/A");
                }
            }
            while (transact.hasNext()) {
                String temp = transact.next();
                if (temp.substring(0, 1).equals("L")) {
                    System.out.println();
                    if (temp.substring(1, 2).equals("S")) {
                        System.out.println("Listing for Subcompact");
                        System.out.println(names + " " + mileage);
                    } else if (temp.substring(1, 2).equals("C")) {
                        System.out.println("Listing for Compact");
                        System.out.println(names2 + " " + mileage2);
                    } else if (temp.substring(1, 2).equals("M")) {
                        System.out.println("Listing for MidSize");
                        System.out.println(names3 + " " + mileage3);
                    } else if (temp.substring(1, 2).equals("W")) {
                        System.out.println("Listing for Wagon");
                        System.out.println(names4 + " " + mileage4);
                    } else if (temp.substring(1, 2).equals("L")) {
                        System.out.println("Listing for Luxary");
                        System.out.println(names5 + " " + mileage5);
                    } else {
                        System.out.println("N/A");
                    }
                }
//Code stops here because of nosuchelementexception
                if (temp.substring(0, 1).equals("R")) {
                    if (temp.substring(1, 2).equals("S")) {

                        mirented.add(mileage.peek());   
                        mileage.remove();

                    } else if (temp.substring(1, 2).equals("C")) {

                        mirented2.add(mileage2.peek());  
                        mileage2.remove();

                    } else if (temp.substring(1, 2).equals("M")) {

                        mirented3.add(mileage3.peek());  
                        mileage3.remove();

                    } else if (temp.substring(1, 2).equals("W")) {

                        mirented4.add(mileage4.peek()); 
                        mileage4.remove(); 

                    } else if (temp.substring(1, 2).equals("L")) {

                        mirented5.add(mileage5.peek()); 
                        mileage5.remove(); 

                    } else {
                        System.out.println("N/A");
                    }
                }
//Idk if this fully works
                if (temp.substring(0, 1).equals("A")) {
                    int temp2 = 0;
                    double starting = 0;
                    double meter = 0;
                    String rName = "";
                    double mCost = 0;
                    double daytax = 0;

                    if (temp.substring(1, 2).equals("S")) {

                        temp2 = Integer.parseInt(temp.substring(2, 3));
                        starting = mirented.peek();
                        meter = transact.nextDouble();
                        rName = transact.next();
                        mCost = (meter - starting)*0.22;
                        daytax = temp2 * 18;
                        System.out.println("Total Amount due " + mCost + daytax);


                    } else if (temp.substring(1, 2).equals("C")) {
                        temp2 = Integer.parseInt(temp.substring(2, 3));
                        starting = mirented2.peek();
                        meter = transact.nextDouble();
                        rName = transact.next();
                        mCost = (meter - starting)*0.22;
                        daytax = temp2 * 20.5;
                        System.out.println("Total Amount due " + mCost + daytax);
                    } else if (temp.substring(1, 2).equals("M")) {
                        temp2 = Integer.parseInt(temp.substring(2, 3));
                        starting = mirented3.peek();
                        meter = transact.nextDouble();
                        rName = transact.next();
                        mCost = (meter - starting)*.28;
                        daytax = temp2 * 22.75;
                        System.out.println("Total Amount due " + mCost + daytax);
                    } else if (temp.substring(1, 2).equals("W")) {
                        temp2 = Integer.parseInt(temp.substring(2, 3));
                        starting = mirented4.peek();
                        meter = transact.nextDouble();
                        rName = transact.next();
                        mCost = (meter - starting)*.33;
                        daytax = temp2 * 28;
                        System.out.println("Total Amount due " + mCost + daytax);
                    } else if (temp.substring(1, 2).equals("L")) {
                        temp2 = Integer.parseInt(temp.substring(2, 3));
                        starting = mirented5.peek();
                        meter = transact.nextDouble();
                        rName = transact.next();
                        mCost = (meter - starting)*0.37;
                        daytax = temp2 * 34;
                        System.out.println("Total Amount due " + mCost + daytax);
                    } else {
                        System.out.println("N/A");
                        
                    }
                }
                if(temp.substring(0,1).equals("C")){
                    System.out.println("Listing for Subcompact");
                    System.out.println(names + " " + mileage);
                    System.out.println();
                    System.out.println("Listing for Compact");
                    System.out.println(names2 + " " + mileage2);
                    System.out.println();
                    System.out.println("Listing for MidSize");
                    System.out.println(names3 + " " + mileage3);
                    System.out.println("Listing for Wagon");
                    System.out.println(names4 + " " + mileage4);
                    System.out.println("Listing for Luxary");
                    System.out.println(names5 + " " + mileage5);

                }
            }
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
