
import java.util.HashSet;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Leicester Ow Buland
 */
public class CoinTestDriver {
    
    public static void main(String[] args) {
        
        //HashSetsare quicker at finding elements than Lists especially as 
        //the list grows in size. The HashSet does not contain duplicates 
        //so it will never be larger than the list.
        
        HashSet<Coin> bagofcoins= new HashSet<Coin>();
        
        Coin coin1= new Coin(1);
        Coin coin2= new Coin(2);
        Coin coin5= new Coin(5);
        Coin coin10= new Coin(10);
        Coin coin20= new Coin(20);
        Coin coin50= new Coin(50);
        Coin coin100= new Coin(100);
        
       //adding coins to the bag 
        bagofcoins.add(coin1);
        bagofcoins.add(coin2);
        bagofcoins.add(coin5);
        bagofcoins.add(coin10);
        bagofcoins.add(coin20);
        bagofcoins.add(coin50);
        bagofcoins.add(coin100);
        
        bagofcoins.contains(coin5);//would return true if bagofcoins conatins the coin
        
        findCoin(bagofcoins, coin10);
        findCoin(bagofcoins, coin100);
        
        displayBagContent(bagofcoins);
        displayBagDetails(bagofcoins);
        
        bagofcoins.clear();
        
        displayBagDetails(bagofcoins);
        
        
        
        
    }//end main method
    
  public static void findCoin(HashSet<Coin> bagofcoins, Coin coin) {
        // Corrected spacing in the print strings
        if (bagofcoins.contains(coin))
            System.out.println("There is a coin " + coin.getDenom() + " in the bag");
        else
            System.out.println("There is no coin " + coin.getDenom() + " in the bag");
    }

    static void displayBagContent(HashSet<Coin> bagofCoins) {
        System.out.println("--- Bag Contents ---");
        for (Coin coin : bagofCoins) {
            System.out.println(coin.getDenom());
        }
    }

    static void displayBagDetails(HashSet<Coin> bagofcoins) {
        if (bagofcoins.isEmpty())
            System.out.println("There aren't any coins in the bag");
        else
            // Added space before "coins"
            System.out.println("There are " + bagofcoins.size() + " coins in the bag");
    }
    
    
    
    
}//end CoinTestDriver Class
