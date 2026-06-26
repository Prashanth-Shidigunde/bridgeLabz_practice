package day19;

import java.util.LinkedList;

public class ValidParenthesis {
	public static void main(String[] args) {
		String s="[({})]";
		LinkedList<Character> p = new LinkedList<>();
		for(int i=0;i<s.length();i++) {
			Character c=s.charAt(i);
			if(c==']' && p.peek().equals('[')) {
				p.pop();
			}
			else if(c==')' && p.peek().equals('(')) {
				p.pop();
			}
			else if(c=='}' && p.peek().equals('{')) {
				p.pop();
			}
			else {
				p.push(c);
			}
		}
		if(p.isEmpty()) {
			System.out.println("valid parenthesis");
		}
		else {
			System.out.println("Not valid Parenthesis");
		}
		
	}
}
