
public class Linear_Search {
    public static int linearSearch(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) { 
            if (arr[i] == target) {            
                return i;                       
            }
        }
        return -1; 
    }

    public static void main(String[] args) {
        int[] numbers = {10, 25, 47, 36, 89, 52};
        int target = 36;

        int index = linearSearch(numbers, target);

        if (index != -1) {
            System.out.println("Element found at index: " + index);
        } else {
            System.out.println("Element not found.");
        }
    }
}
