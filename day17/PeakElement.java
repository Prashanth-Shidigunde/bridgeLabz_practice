package day17;
public class PeakElement {

    public static void main(String[] args) {

        int[] arr = {1, 3, 20, 4, 1, 0};

        int peakIndex = findPeak(arr);

        System.out.println("Peak Index = " + peakIndex);
        System.out.println("Peak Element = " + arr[peakIndex]);
    }

    public static int findPeak(int[] arr) {

        int left = 0;
        int right = arr.length - 1;

        while(left < right) {

            int mid = left + (right - left) / 2;

            // We are on ascending slope
            if(arr[mid] < arr[mid + 1]) {
                left = mid + 1;
            }
            // We are on descending slope or peak
            else {
                right = mid;
            }
        }

        return left;
    }
}