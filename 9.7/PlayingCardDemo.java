import java.util.*;

enum Suit {
    DIAMONDS("方块"),
    CLUBS("梅花"),
    HEARTS("红心"),
    SPADES("黑桃");
    
    private final String chineseName;
    
    Suit(String chineseName) {
        this.chineseName = chineseName;
    }
    
    public String getChineseName() {
        return chineseName;
    }
}

enum Rank {
    DEUCE("2", 2),
    THREE("3", 3),
    FOUR("4", 4),
    FIVE("5", 5),
    SIX("6", 6),
    SEVEN("7", 7),
    EIGHT("8", 8),
    NINE("9", 9),
    TEN("10", 10),
    JACK("J", 11),
    QUEEN("Q", 12),
    KING("K", 13),
    ACE("A", 14);
    
    private final String symbol;
    private final int value;
    
    Rank(String symbol, int value) {
        this.symbol = symbol;
        this.value = value;
    }
    
    public String getSymbol() {
        return symbol;
    }
    
    public int getValue() {
        return value;
    }
}

class Card {
    private final Suit suit;
    private final Rank rank;
    
    public Card(Rank rank, Suit suit) {
        this.suit = suit;
        this.rank = rank;
    }
    
    public Suit getSuit() {
        return suit;
    }
    
    public Rank getRank() {
        return rank;
    }
    
    @Override
    public String toString() {
        return suit.getChineseName() + rank.getSymbol();
    }
}

class Deck {
    private static Card[] cards = new Card[52];
    
    public Deck() {
        int i = 0;
        for (Suit suit : Suit.values()) {
            for (Rank rank : Rank.values()) {
                cards[i++] = new Card(rank, suit);
            }
        }
    }
    
    public static Card[] getCards() {
        return cards;
    }
    
    public void shuffle() {
        List<Card> cardList = Arrays.asList(cards);
        Collections.shuffle(cardList);
        cardList.toArray(cards);
    }
    
    public void printDeck() {
        System.out.println("=== 一副完整的扑克牌 ===");
        for (int i = 0; i < cards.length; i++) {
            System.out.print(cards[i] + " ");
            if ((i + 1) % 13 == 0) {
                System.out.println();
            }
        }
    }
}

public class PlayingCardDemo {
    public static void main(String[] args) {
        System.out.println("=== 扑克牌程序演示 ===");
        
        Deck deck = new Deck();
        
        System.out.println("\n1. 显示完整的扑克牌：");
        deck.printDeck();
        
        System.out.println("\n2. 洗牌后：");
        deck.shuffle();
        deck.printDeck();
        
        System.out.println("\n3. 牌的数量：" + Deck.getCards().length);
        
        System.out.println("\n4. 查看第一张牌：" + Deck.getCards()[0]);
        System.out.println("   花色：" + Deck.getCards()[0].getSuit().getChineseName());
        System.out.println("   等级：" + Deck.getCards()[0].getRank().getSymbol());
        System.out.println("   点数：" + Deck.getCards()[0].getRank().getValue());
        
        System.out.println("\n5. 遍历显示所有花色：");
        for (Suit suit : Suit.values()) {
            System.out.println(suit.name() + " (" + suit.getChineseName() + ")");
        }
        
        System.out.println("\n6. 遍历显示所有等级：");
        for (Rank rank : Rank.values()) {
            System.out.println(rank.name() + " (" + rank.getSymbol() + ", " + rank.getValue() + "点)");
        }
    }
}