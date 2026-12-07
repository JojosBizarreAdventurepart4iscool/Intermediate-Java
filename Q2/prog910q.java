import java.io.File;
import java.io.IOException;
import java.util.Scanner;
import java.util.ArrayList;


public class prog910q {
    public static void main(String[] args) {
        try {
            var file = new Scanner(new File("Langdat/numsort.dat"));
            var nums = new ArrayList<Integer>();

            while (file.hasNext()) {
                nums.add(file.nextInt());
            }
            file.close();

            var numsArr = nums.toArray(new Integer[0]);
            sortingalgorithms.quickSort(numsArr);

            for(int n : numsArr){
                System.out.println(n);
            }

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
