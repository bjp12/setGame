import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

/**
 * Created by bijal on 10/10/18.
 */
public class Card {
    String myName;
    String myColor;
    int myNumber;
    String myLetter;
    String myType;
    String code;
    HashSet<Integer> sets = new HashSet<>();

    // assign the given values to the card's own values
    Card(String name, String color, int number, String letter, String type){
        myName = name;
        myColor = color;
        myNumber = number;
        myLetter = letter;
        myType = type;
        code = colorNum(myColor)+numberNum(myNumber)+letterNum(letter)+typeNum(type);
    }

    // output the unique number associated with each color: blue = 0, yellow = 1, green = 2
    public String colorNum(String color){
        //System.out.println(color);
        if (color.equals("blue")){
            return "0";
        }
        else if (color.equals("yellow")){
            return "1";
        }
        return "2";
    }

    // output the unique number of elements from 0-2: 1 = 0, 2 = 1, 3 = 2
    public String numberNum(int number){
        return Integer.toString(number-1);
    }

    // output the unique number that represents each letter: a = 0; h = 1, s = 2
    public String letterNum(String letter){
        if (letter.equals("a")){
            return "0";
        }
        else if (letter.equals("h")){
            return "1";
        }
        return "2";
    }

    // output the unique number that represents each type of letter: lowercase = 0, uppercase = 1, symbolcase = 2
    public String typeNum(String type){
        if (type.equals("lower")){
            return "0";
        }
        else if (type.equals("upper")){
            return "1";
        }
        return "2";
    }

    // add this card to the HashMap passed in
    public void addToMap(HashMap<String, Card> cardMap){
        cardMap.put(code, this);
    }

    // add the number of the set this card is in to the list of all the sets it's in
    public void addToSet(int x){
        sets.add(x);
    }

}
