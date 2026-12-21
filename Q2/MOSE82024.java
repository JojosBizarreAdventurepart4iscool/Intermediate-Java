import java.io.File;
import java.io.IOException;
import java.util.Scanner;
import java.util.ArrayList;

public class MOSE82024 {
    public static void main(String[] args) {
        try {
            var file = new Scanner(new File("Langdat/MSOE82024.dat"));
            Scanner input = new Scanner(System.in);
            ArrayList<String> temp1 = new ArrayList<>();
            String[] list = new String[100];
            int cnt = 0;
            while(file.hasNextLine()){
                temp1.add(file.next());
                cnt++;
            }
            for(int x =0; x < cnt; x++){
                list[x] = temp1.get(x);
            }
            int cnt2 = 0;
            while(list.length > cnt2){
            




            System.out.println(list);
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
