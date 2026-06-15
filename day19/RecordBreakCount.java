package day19;

public class RecordBreakCount {

	public static void main(String[] args) {
		int[] scores= {96,97,0,1,97,86};
		int count=0;
		int max=Integer.MIN_VALUE;
		for(int score:scores) {
			if(score>max) {
				count++;
				max=score;
			}
		}
		System.out.println("Number of records "+count);

	}

}
