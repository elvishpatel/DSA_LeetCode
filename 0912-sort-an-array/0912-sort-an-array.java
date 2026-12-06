class Solution {
    static Random rand = new Random(); 

    public static void quicksort(int[] a, int low, int high) {
        if (low < high) {
            int p = partition(a, low, high);
            quicksort(a, low, p - 1);
            quicksort(a, p + 1, high);
        }
    }

    public static int partition(int[] a, int low, int high) {

        swap(a, low, low + rand.nextInt(high - low + 1));

        int p = a[low];
        int i = low + 1;
        int j = high;

        while (i <= j) {
            while (i <= high && a[i] <= p) i++;
            while (j > low && a[j] > p) j--;
            if (i < j) {
                swap(a, i, j);
            }
        }
        swap(a, low, j);
        return j;
    }

    public static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public int[] sortArray(int[] nums) {
        quicksort(nums, 0, nums.length - 1);
        return nums;
    }
}