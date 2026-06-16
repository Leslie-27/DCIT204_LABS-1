public class Algorithm {
    public static int linearSearch(int[] array, int target) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] == target) {
                return i;   // target found — return its index immediately
            }
        }
        return -1;          // target was not found in the array
    }

    public static int binarySearch(int[] array, int target) {
          int left  = 0;
        int right = array.length - 1;
 
        while (left <= right) {
            int mid = left + (right - left) / 2;  // avoids integer overflow
 
            if (array[mid] == target) {
                return mid;          // exact match found
            } else if (array[mid] < target) {
                left = mid + 1;      // target is in the right half
            } else {
                right = mid - 1;     // target is in the left half
            }
        }
        return -1;    
    }


}
