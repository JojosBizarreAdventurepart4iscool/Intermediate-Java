import java.io.*;
import java.util.*;

public class prog285bBinaryTree {
 public static void main(String[] args) {
     try {
            var file = new Scanner(new File("Langdat/prog285b.dat"));
            var tree = new Binarysearchtree<Cl285b>();

            System.out.println("Id\tCode\tSale\tCommission");
            while (file.hasNext()) {
                int id = file.nextInt();
                int c = file.nextInt();
                double s = file.nextDouble();

                var person = new Cl285b(id,c,s);
                tree.insert(person);

            }
            file.close();

            tree.printInOrder();
            tree.delete(tree.getRootData());
            

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
 }   
}
