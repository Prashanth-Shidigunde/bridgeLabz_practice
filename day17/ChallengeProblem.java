package day17;
import java.util.Arrays;

public class ChallengeProblem {

    public static void main(String[] args) {

        int[] arr = {3, 4, 0, 1};

        System.out.println(
                "First Missing Positive = "
                + firstMissingPositive(arr));

        Arrays.sort(arr);

        int index = binarySearch(arr);

        System.out.println(
                "missing element = " + index);
    }

    public static int firstMissingPositive(int[] arr) {

        int max = 0;

        for(int num : arr) {

            if(num > max) {
                max = num;
            }
        }

        boolean[] visited = new boolean[max + 2];

        for(int num : arr) {

            if(num > 0) {
                visited[num] = true;
            }
        }

        for(int i = 1; i < visited.length; i++) {

            if(!visited[i]) {
                return i;
            }
        }

        return 1;
    }

    public static int binarySearch(int[] arr) {

        int l = 0;
        int r= arr.length - 1;
        int start=arr[0];
        while(l<=r) {
        	int mid=l+(r-l)/2;
        	if(arr[mid]==start+mid) {
        		l=mid+1;
        	}
        	else {
        		r=mid-1;
        	}
        }
        return start+l;
    }
}