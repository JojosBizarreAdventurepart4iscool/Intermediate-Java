public class bigtree {
    public static void main(String[] args) {
        var tree = new Binarysearchtree<Integer>();
        int total = 0;
        boolean hashalf = false;
        for (int x = 0; x < 50; x++) {
            int y = (int) (Math.random() * 100) + 1;
            tree.insert(y);
            System.out.println(y);
            total = total + y;
        }
        int average = total / 50;
        int half = average / 2;
        System.out.println();
        tree.printInOrder();
        System.out.println();
        tree.printPreOrder();
        System.out.println();
        tree.printPostOrder();
        System.out.println();
        System.out.println(total);
        System.out.println();
        tree.search(32);
        System.out.println(tree.height());
        System.out.println();
        System.out.println(tree.width());
        System.out.println();
        tree.insert(51);
        tree.insert(102);
        tree.printInOrder();
        System.out.println(half);
        int temp = half;
        int temp2 = half - 1;
        while (hashalf == false) {
            if (tree.search(temp) == true) {
                tree.delete(temp);
                hashalf= true;
            } else if (tree.search(temp2) == true) {
                tree.delete(temp2);
                hashalf= true;
            }
            else{
                temp++;
                temp2--;
            }
        }
        System.out.println();
        tree.printInOrder();
    }
}
