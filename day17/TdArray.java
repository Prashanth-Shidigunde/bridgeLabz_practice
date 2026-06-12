package day17;

public class TdArray {

	public static void main(String[] args) {
		int[][] a= {{1,2,3},{4,5,6},{7,8,9}};
		System.out.println(binarySearch(a,6));

	}

	private static String binarySearch(int[][] a, int k) {
		int rows=a.length;
		int col=a[0].length;
		int l=0;
		int r=rows*col-1;
		while(l<=r) {
			int mid=l+(r-l)/2;
			int i=mid/col;
			int j=mid%col;
			if(a[i][j]==k) {
				return "Found"; 
			}
			else if(a[i][j]<k) {
				l=mid+1;
			}
			else {
				r=mid-1;
				
			}
		}
		return "NotFound";
	}

}
