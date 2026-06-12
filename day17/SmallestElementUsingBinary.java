package day17;

public class SmallestElementUsingBinary {
	public static void main(String[] args) {
		int[] arr = {5, 6, 7, 1, 2, 3, 4};

        int index = findRotationPoint(arr);

        System.out.println("Rotation Point Index = " + index);
        System.out.println("Smallest Element = " + arr[index]);
	}
	public static int findRotationPoint(int[] arr) {

        int left = 0;
        int right = arr.length - 1;

        while(left < right) {

            int mid = left + (right - left) / 2;

            // Minimum is in right half
            if(arr[mid] > arr[right]) {
                left = mid + 1;
            }
            // Minimum is at mid or in left half
            else {
                right = mid;
            }
        }

        return left;
    }
}
