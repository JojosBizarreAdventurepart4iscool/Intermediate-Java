import java.io.File;
import java.io.IOException;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.LinkedList;

public class MOSE82024 {
    public static void main(String[] args) {
        try {
            var file = new Scanner(new File("Langdat/MSOE82024.dat"));
            LinkedList<String> fits = new LinkedList<>();
            Scanner input = new Scanner(System.in);
            String target = input.next();
            ArrayList<String> temp1 = new ArrayList<>();
            String[] list = new String[100];
            while (file.hasNextLine()) {
                temp1.add(file.next());
            }
            for (int x = 0; x < temp1.size(); x++) {
                list[x] = temp1.get(x);
                System.out.println(list[x]);
            }
            System.out.println();
            for(int x = 0; x < temp1.size(); x++){
                String str = temp1.get(x);
                int tempcount = 0;
                for(int y = 0; y < target.length(); y++){ 
                    int spot = str.indexOf(target.substring(y,y+1));
                    if(spot >= 0){
                        str = str.substring(spot+1);
                        tempcount++;
                    }
                }
                if(tempcount > 1 && tempcount < target.length()){
                    fits.add(temp1.get(x));
                }

            }
            if(fits.size() == 0){
                System.out.println("No words match");
            }else{
            System.out.println("Words that fit:");
            System.out.println(fits);
            }
            file.close();
            input.close();
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
