
public class Count_Subarray_sum_Equals_K {
    public static int findAllSubarraysWithGivenSum(int arr[], int k) {
        int n = arr.length;
        int cnt = 0;

        for (int i = 0 ; i < n; i++) { 
            for (int j = i; j < n; j++) { 

                int sum = 0;
                for (int K = i; K <= j; K++)
                    sum += arr[K];

                if (sum == k)
                    cnt++;
            }
        }
        return cnt;
    }

    public static void main(String[] args) {
        int[] arr = {3, 1, 2, 4};
        int k = 6;
        int cnt = findAllSubarraysWithGivenSum(arr, k);
        System.out.println("The number of subarrays is: " + cnt);
    }
}
