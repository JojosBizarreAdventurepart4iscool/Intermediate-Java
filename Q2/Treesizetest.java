public class Treesizetest {
    public static void main(String[] args) {
        var tree = new Binarysearchtree<Integer>();
        for(int x : new int[]{5,1,3,9,8,2,4,6,7})
   tree.insert(x);
tree.printInOrder();
System.out.println();

tree.delete(5);
tree.printInOrder();
System.out.println("height:  " + tree.height());
System.out.println("width: " + tree.width());

tree.invert();
tree.printInOrder();

        }   
}
