package day1112;
import java.util.*;

class Card implements Comparable<Card>{
	private String suit;
	private String rank;
	public Card(String suit, String rank) {
		super();
		this.suit = suit;
		this.rank = rank;
	}
	public String getSuit() {
		return suit;
	}
	public String getRank() {
		return rank;
	}
	private int rankValue(String rank) {
        switch(rank) {
            case "Jack": return 11;
            case "Queen": return 12;
            case "King": return 13;
            case "Ace": return 14;
            default: return Integer.parseInt(rank);
        }
    }
	 @Override
	    public int compareTo(Card c) {
	        return rankValue(this.rank) - rankValue(c.rank);
	    }
		@Override
		public String toString() {
			return suit+" "+rank;
		}
}

class Deck{
	private Card[] cards=new Card[52];
	public Deck() {
		String[] suits= {"Clubs", "Diamonds", "Hearts", "Spades"};
		String[] ranks= {"2","3","4","5","6","7","8","9","10","Jack","Queen","King","Ace"};
		int index=0;
		for(String suit:suits) {
			for(String rank:ranks) {
				cards[index++]=new Card(suit,rank);
			}
		}
	}
	public void shuffle() {
		Random rand=new Random();
		for(int i=0;i<cards.length;i++) {
			int j=rand.nextInt(cards.length);
			Card temp=cards[i];
			cards[i]=cards[j];
			cards[j]=temp;
		}
		
	}
	public Card[] getCards() {
		return cards;
	}
}
//adding 5th program to extends player
class Player{
	String name;
	Queue<Card> cards;
	public Player(String name) {
		this.name=name;
		cards=new LinkedList<Card>();
	}
	public String getName() {
		return name;
	}
	
	public Queue<Card> getCards(){
		return this.cards;
	}
}


public class DeckOfCards {

	public static void main(String[] args) {
		//using 2d array
		
		/*
		Deck deck=new Deck();
		deck.shuffle();
		Card[] deckCard=deck.getCards();
		Card[][] players=new Card[4][9];
		
		int cardIndex=0;
		for(int i=0;i<players.length;i++) {
			for(int j=0;j<players[i].length;j++) {
				players[i][j]=deckCard[cardIndex++];
			}
		}
		
		for(int i=0;i<players.length;i++) {
			System.out.println("\nPlayer "+(i+1)+"\n-------------------");
			for(int j=0;j<players[i].length;j++) {
				System.out.println(players[i][j]);
			}
		}
		*/
		
		//using Linked List and Sort based on rank
		Deck deck=new Deck();
		deck.shuffle();
		Card[] deckCard=deck.getCards();
		Queue<Player> playersQueue=new LinkedList<Player>();
		int cardIndex=0;
		for(int i=1;i<=4;i++) {
			Player player=new Player("Player"+i);
			ArrayList<Card> tempCards=new ArrayList<Card>();
			for(int j=0;j<9;j++) {
				tempCards.add(deckCard[cardIndex++]);
			}
			Collections.sort(tempCards);
			for(Card card : tempCards) {
		        player.getCards().offer(card);
		    }
			playersQueue.offer(player);
			
		}
		for(Player player : playersQueue) {

		    System.out.println("\n" + player.getName());
		    System.out.println("----------------------");

		    for(Card card : player.getCards()) {
		        System.out.println(card);
		    }
		}
				
	}
}
