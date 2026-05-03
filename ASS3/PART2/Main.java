public class Main {
    public static void main(String[] args) {
        BST<Integer, String> tree = new BST<>();

        // 1. Add elements to the BST
        tree.put(5, "Five");
        tree.put(2, "Two");
        tree.put(8, "Eight");
        tree.put(1, "One");
        tree.put(3, "Three");
        tree.put(7, "Seven");
        tree.put(9, "Nine");

        // 2. Test the size() method (Part 2.2 - 5%)
        System.out.println("Tree size is: " + tree.size());
        System.out.println("---------------------------");

        // 3. Test in-order traversal and key/value accessibility (Part 2.2 - 20%)
        // Because it's an in-order traversal, the keys should print in ascending numerical order (1, 2, 3, 5, 7, 8, 9)
        for (var elem : tree) {
            System.out.println(elem.getKey() + " --> " + elem.getValue());
        }
    }
}