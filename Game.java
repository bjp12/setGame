import java.util.*;

/**
 * Created by bijal on 10/11/18.
 */
public class Game {
    ArrayList<Card> cardList = new ArrayList<>();
    HashMap<String, Card> cardHashMap = new HashMap<>();
    Set<HashSet<String>> cardSets = new HashSet<>();
    Set<HashSet<String>> disjointSets = new HashSet<>();
    int numCards = 0;
    int numSets = 0;
    int disjointSetsNum = 0;

    Game(){
        getInput();
        playGame();
        maxDisjoint();
        System.out.println(numSets);
        System.out.println(disjointSetsNum);
        Iterator<HashSet<String>> disjointIter = disjointSets.iterator();
        while (disjointIter.hasNext()) {
            HashSet<String> set = disjointIter.next();
            if (set.size() == 3) {
                System.out.println();
                for (String code : set) {
                    System.out.println(cardHashMap.get(code).myName);
                }
            }
        }

    }

    // first, read the number and repeat that many times.
    // for each card input, create a new Card object.
    public void getInput(){
        Scanner scanner = new Scanner(System.in);
        numCards= scanner.nextInt();
        for(int i=0; i<numCards; i++){
            String color = scanner.next();
            String text = scanner.next();
            int num = text.length();
            String first = String.valueOf(text.charAt(0));
            String type;
            String letter;
            // convert each symbol to the corresponding letter
            if (containsSymbol(text)){
                type = "symbol";
                if (first.equals("@")){
                    letter = "a";
                }
                else if(first.equals("$")){
                    letter = "s";
                }
                else{
                    letter = "h";
                }
            }
            else if (java.lang.Character.isUpperCase(first.charAt(0))){
                type = "upper";
                letter = ""+text.toLowerCase().charAt(0);
            }
            else {
                type = "lower";
                letter = ""+first;
            }
            Card c = new Card(color+" "+text, color, num, letter, type);
            cardList.add(c);
            c.addToMap(cardHashMap);
        }
    }

    // determines if the given string's first character is a symbol
    public boolean containsSymbol(String s) {
        return (s != null) && !s.isEmpty() && !Character.isLetterOrDigit(s.charAt(0));

    }

    // determines the third card needed to create a set, given any two cards
    public String thirdCard(Card a, Card b){
        String codeA = a.code;
        String codeB = b.code;
        StringBuilder codeC = new StringBuilder();
        for (int i=0; i<4; i++){
            int x = codeA.charAt(i) - '0';
            int y = codeB.charAt(i) - '0';
    
            if (x == y) {
                codeC.append(x);
            } else {
                codeC.append(3 - (x + y));
            }
            // if (String.valueOf(codeA.charAt(i)).equals(String.valueOf(codeB.charAt(i)))){
            //     codeC += codeA.charAt((i));
            // }
            // else{
            //     codeC += Integer.toString(3 - (Integer.parseInt(String.valueOf(codeA.charAt(i))) + Integer.parseInt(String.valueOf(codeB.charAt(i))))) ;
            // }
        }
        return codeC.toString();
    }

    // for every pair of card, checks if the third card needed to create a set exists.
    // if such a card exists and a permutation of the set doesn't already exist,
    // a set of all three cards are added to global HashSet of all valid sets.
    // adds the current set number to each card's lists of sets
    public void playGame(){
        for (int i=0; i<cardList.size(); i++){
            for (int j=i+1; j<cardList.size(); j++){
                
              Card a = cardList.get(i);
              Card b = cardList.get(j);
              String c = thirdCard(a, b);
              if (cardHashMap.containsKey(c) && !alreadyInSet(a,b)){
                  numSets += 1;
                  HashSet<String> curr = new HashSet<>();
                  curr.add(a.code);
                  a.addToSet(numSets);
                  curr.add(b.code);
                  b.addToSet(numSets);
                  curr.add(c);
                  cardHashMap.get(c).addToSet(numSets);
                  cardSets.add(curr);
              }
              
            }
        }
    }

    // given 2 cards, determines if they are already in the set.
    // we only check two cards because in the previous method, the second for loop starts from i, which means the
    // algorithm only checks permutations between the second and third cards.
    public boolean alreadyInSet(Card a, Card b){
        for (Integer setNum : b.sets) {
          if (a.sets.contains(setNum)) {
              return true;
          }
        }
        return false;
    }

    // finds the sets that are disjoint with a given set and a set of all the sets expect for the one we are
    // checking against.
    // only updates the set of disjoint sets and the number of disjoint sets if the number of current disjoint sets is
    // greater than the number of sets previous largest disjoint sets.
    public void findDisjoint(Iterator<HashSet<String>> setsIter, HashSet<String> check){
        // create copy of the HashMap of all the cards
        HashMap<String, Card> mapCopy = new HashMap<>(cardHashMap);
        Iterator<String> checkIter = check.iterator();
        while(checkIter.hasNext()){
            // removes the cards in the given set from the HashMap copy
            mapCopy.remove(checkIter.next());
        }
        HashSet<HashSet<String>> currDisjoint = new HashSet<>();
        currDisjoint.add(check);
        int numDisjoint = 1;
        // for every every set in the Iterator passed in, if all three cards exist in the HashMap copy,
        // add that set to the set of disjoint sets
        while(setsIter.hasNext()){
            HashSet<String> currSet = setsIter.next();
            Iterator<String> setIter = currSet.iterator();
            String a = setIter.next();
            String b = setIter.next();
            String c = setIter.next();
            if (mapCopy.containsKey(a) && mapCopy.containsKey(b) && mapCopy.containsKey(c)) {
                numDisjoint++;
                currDisjoint.add(currSet);
                mapCopy.remove(a);
                mapCopy.remove(b);
                mapCopy.remove(c);
            }
        }
        // if the number of sets in the current set of disjoint sets is greater than the previous largest set of
        // disjoint sets, update disjointSetsNum to be the number of sets in this disjoint set and update
        // disjointSets to be the set disjoint sets we just found.
        if (numDisjoint > disjointSetsNum){
            disjointSetsNum = numDisjoint;
            disjointSets = currDisjoint;
        }
    }

    // for every set, removes it from a copy of all the sets, and calls finddisjoint on that set and
    // the copy of all the sets.
    public void maxDisjoint() {
        disjointSets.clear();
        disjointSetsNum = 0;
    
        ArrayList<HashSet<String>> best = new ArrayList<>();
        backtrack(new ArrayList<>(cardSets), 0, new HashSet<>(), new ArrayList<>(), best);
    
        disjointSets = new HashSet<>(best);
        disjointSetsNum = best.size();
    }
    
    private void backtrack(ArrayList<HashSet<String>> sets, int index,
                           HashSet<String> used, ArrayList<HashSet<String>> current,
                           ArrayList<HashSet<String>> best) {
    
        if (index == sets.size()) {
            if (current.size() > best.size()) {
                best.clear();
                best.addAll(current);
            }
            return;
        }
    
        HashSet<String> set = sets.get(index);
        boolean canUse = true;
    
        for (String card : set) {
            if (used.contains(card)) {
                canUse = false;
                break;
            }
        }
    
        if (canUse) {
            current.add(set);
            used.addAll(set);
            backtrack(sets, index + 1, used, current, best);
            current.remove(current.size() - 1);
            used.removeAll(set);
        }
    
        backtrack(sets, index + 1, used, current, best);
    }

    // public void maxDisjoint(){
    //     disjointSets.clear();
    //     disjointSetsNum = 0;
    
    //     HashSet<String> used = new HashSet<>();
    
    //     for (HashSet<String> set : cardSets) {
    //         Iterator<String> it = set.iterator();
    //         String a = it.next();
    //         String b = it.next();
    //         String c = it.next();
    
    //         if (!used.contains(a) && !used.contains(b) && !used.contains(c)) {
    //             disjointSets.add(set);
    //             used.add(a);
    //             used.add(b);
    //             used.add(c);
    //             disjointSetsNum++;
    //         }
    //     }
    // }
}

