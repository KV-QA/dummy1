
package javaprograms;
public class FindTwoLargest {
    public static void main(String[] args) {
        int[] arr = {5, 20, 10, 25, 15};

        int max1 = 0;
        int max2 = 0;

        for (int num : arr) {
            if (num > max1) {
                max2 = max1;
                max1 = num;
            } else if (num > max2) {
                max2 = num;
            }
        }

        System.out.println("Largest number: " + max1);
        System.out.println("Second largest number: " + max2);
       
    }
}


