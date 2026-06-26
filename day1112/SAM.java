package day1112;
/*	
 * 
 * 
 * */
import java.util.*;
class StockAccount {
	String stockName;
	int shares;
	double sharePrice;
	public StockAccount(String stockName, int shares, double sharePrice) {
		super();
		this.stockName = stockName;
		this.shares = shares;
		this.sharePrice = sharePrice;
	}
	@Override
		public String toString() {
			return "Stock Name = "+this.stockName+" , Stock Shares = "+this.shares+" , Stock Price = "+this.sharePrice;
		}
}
class StockAccountManagement{
	static Scanner sc=new Scanner(System.in);
	ArrayList<StockAccount> sa=new ArrayList<StockAccount>();
	public void addStock() {
		 sc.nextLine();
		System.out.println("Enter stockname");
		String sn=sc.nextLine();
		//sc.nextLine();
		System.out.println("Enter stock shares");
		int ss=sc.nextInt();
		System.out.println("Enter stock prices");
		double sp=sc.nextDouble();
		sa.add(new StockAccount(sn, ss, sp));
		System.out.println("Succesfully added");
	}
	public double StockValue(StockAccount st) {
		return st.shares*st.sharePrice;
	}
	public double totalValue() {
		double totalValue=0;
		for(StockAccount stock:sa) {
			totalValue+=StockValue(stock);
		}
		return totalValue;
	}
	public void display() {
		System.out.println("====================Report of Stocks====================");
		boolean share=true;
		for(StockAccount stock:sa) {
			System.out.println(stock.toString()+" , total Value of stock = "+StockValue(stock));
			share=false;
		}
		if(share) {
			System.out.println("No Stock Available");
		}
	}
	
}

public class SAM {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		StockAccountManagement sam=new StockAccountManagement();
		boolean check=true;
		while(check) {
			System.out.println("1. Add Stock Information\n2.report of each Shares\n3.calculate totalShares\n4.exit\nEnter your choice");
			int n=sc.nextInt();
			switch(n) {
			case 1:sam.addStock();
					break;
			case 2:sam.display();
					break;
			case 3:System.out.println("Total Value of shares = "+sam.totalValue());
					break;
			default:check=false;
			}
		}
		System.out.println("Thankyou for visited");
		
		
	}

}
