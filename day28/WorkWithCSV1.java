package day28;

import java.io.BufferedReader;
import java.io.FileReader;

public class WorkWithCSV1 {
	public static void main(String[] args) throws Exception {
		
		BufferedReader br=new BufferedReader(new FileReader("student.csv"));
		String line;
		//skip header
		br.readLine();
		while((line=br.readLine())!=null) {
			String[] words=line.split(",");
			int id=Integer.parseInt(words[0]);
			String name=words[1];
			int age=Integer.parseInt(words[2]);
			
			System.out.println(id+" "+name+" "+age);
		}
	}

}
