import java.io.File;
import java.io.IOException;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.Collections;

public class MOSE72024 {
    public static void main(String[] args) {
        try {
            var file = new Scanner(new File("Langdat/MOSE72024.dat"));
            ArrayList<String> Names = new ArrayList<>();
            ArrayList<String> Size = new ArrayList<>();
            Double[] v = new Double[7];
            String[] n = new String[7];
            ArrayList<Double> Volume = new ArrayList<>();
            while (file.hasNext()) {
                String name = file.next();
                String size = file.next();
                if(name.equals("ignore")){
                
                }else{
                Names.add(name);
                Size.add(size);
                }
            }
            Collections.reverse(Names);
            for(int x = 0; x < 7; x++){
                String temp = Size.get(x);
                String[] temp2 = temp.split("x");
                double num1 = Double.parseDouble(temp2[0]);
                double num2 = Double.parseDouble(temp2[1]);
                double num3 = Double.parseDouble(temp2[2]);
                double volume = num1*num2*num3;
                v[x] = volume;
                n[x] = Names.get(x);
            }
            sortingalgorithms.quickSort(v);
            for(int x= 0; x < 7; x++){
                System.out.println(v[x]);
            }

            double max = 0;
            double min = 0;
            int currentPos = 0;
            ArrayList<Double> maxgroup = new ArrayList<>();
            ArrayList<String> maxnamegroup = new ArrayList<>();
            for(int y = 0; y < v.length; y++){
            ArrayList<Double> group = new ArrayList<>();
            ArrayList<String> namegroup = new ArrayList<>();
            currentPos = y;
            group.add(v[y]);
            namegroup.add(n[y]);
            for(int x = y; x < v.length; x++){
                max = v[currentPos] * 1.65;
                min = v[currentPos] * 1.55;
                if(v[x] > min && v[x] < max){
                    currentPos = x;
                    group.add(v[x]);
                    namegroup.add(n[x]);
                }
            }
            if(group.size() > maxgroup.size()){
                maxgroup = group;
                maxnamegroup = namegroup;
            }
        }
        System.out.println();
        for(int x = 0; x < maxgroup.size(); x++){
        System.out.println(maxnamegroup.get(x) + " " + maxgroup.get(x));
        }
            
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
