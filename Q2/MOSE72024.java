import java.io.File;
import java.io.IOException;
import java.util.Scanner;
import java.util.ArrayList;

public class MOSE72024 {
    public static void main(String[] args) {
        try {
            var file = new Scanner(new File("Langdat/MOSE72024.dat"));
            ArrayList<String> Names = new ArrayList<>();
            ArrayList<String> Size = new ArrayList<>();
            ArrayList<Double> Volume = new ArrayList<>();
            while (file.hasNext()) {
                Names.add(file.next());
                Size.add(file.next());
            }
            for(int x = 0; x < Size.size(); x++){
                String temp = Size.get(x);
                String[] temp2 = temp.split("x");
                double num1 = Double.parseDouble(temp2[0]);
                double num2 = Double.parseDouble(temp2[1]);
                //Stops at num3 cause of index out of bounds
                double num3 = Double.parseDouble(temp2[2]);
                double volume = num1*num2*num3;
                System.out.println(volume);
            }
            System.out.println();
            
            
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
