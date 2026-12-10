import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class prog575MergeSort {
    public static void main(String[] args) {
        try {
            var file = new Scanner(new File("Langdat/prog575a.dat"));
            var nums = new ArrayList<String>();

            while (file.hasNext()) {
                nums.add(file.next());

            }
            file.close();

            var numsArr = nums.toArray(new String[0]);
            sortingalgorithms.mergeSort(numsArr);

            for(String n : numsArr){
                System.out.println(n);
            }


        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
