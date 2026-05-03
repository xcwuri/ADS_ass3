import java.util.Random;
public class Main {
    public static void main(String[] args) {
        MyHashTable<MyTestingClass, Student> table = new MyHashTable<>(11);
        Random random = new Random();
        for (int i = 0; i < 10000; i++) {
            MyTestingClass key = new MyTestingClass(random.nextInt(100000), "Name" + i);
            Student value = new Student("StudentData" + i);
            table.put(key, value);
        }
        int[] sizes = table.getBucketSizes();
        for (int i = 0; i < sizes.length; i++) {
            System.out.println("Bucket " + i + ": " + sizes[i] + " elements");
        }
    }
}