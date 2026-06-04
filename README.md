# Set Game
A replication of the SET game created as a response to a 2018 interview for Sift Science. 

# Understanding the Game
## SET is played with a special deck of cards. 
Each card has four attributes:
  1. Color -- one of the words “blue”,“green”, or “yellow”
  2. Symbol -- the three symbols will be represented by the letters A, S, and H
  3. Shading -- the shading of the symbols will be represented by the case of the letter: one of lower-case (a,s,h), upper-case (A, S, H), or "symbol-case" (@, $, #)
  4. Number -- the letter will appear one, two, or three times
  
**For example, possible SET cards include:**
  - yellow S -- one Yellow upper-case S
  - blue aaa -- three Blue lower-case A’s
  - green ## -- two Green symbol-case H’s
  
## What makes a set?
A set of three cards form a SET if (and only if), for each of the four attributes, the three cards either all have the same attribute value or all have different values. 

For example, the three cards **green $, yellow SS, and blue sss** form a set, because:
  1. the three cards have different colors (green, yellow, and blue)
  2. the three cards have the same symbol “S”
  3. the three cards have different cases (symbol-case, upper-case, and lower-case)
  4. the three cards have different numbers of symbols (one, two, and three)
  
Additional example of SETs:
  - **blue H, green S, yellow A** -- the cards all have the same number (1) and case
  (upper-case), while all having different colors and symbols.
  - **green $ , green $$ , green $$$** -- the cards have the same color (green), symbol
  (S), and case (symbol-case), while all having a different number of symbols.
 
On the other hand, none of the following are SETs:
- **yellow $ , blue H, green aa** -- the first and second cards have one symbol each,
while the third card has two symbols.
- **green HHH , blue hhh , blue HHH** -- the second and third cards are both blue, while
the first card is green. Further, the first and third cards are both have upper-case symbols, while the second card is lower-case.

An alternate way of identifying SETs may be helpful: 
Three cards do not form a SET if (and only if), for any of the four attributes, two cards have the same value but the third is different.

## What is a disjoint set?
Two SETs are “disjoint” when they contain no common cards.

For example, the two SETs:
- **green $, yellow SS, blue sss** , and
- **blue H , green S , yellow A**

are disjoint, while SETs:

- **green $, yellow SS, blue sss** , and
- **green $ , green $$ , green $$$**

are not disjoint, as both contain the card **green $** .

# Input Requirements (through standard input)
An integer N, with 3 <= N <= 30, followed by a list of N distinct SET cards, one per line.

**For example:**\
  15\
  blue #\
  green $\
  blue AA\
  yellow @\
  blue @@@\
  green A\
  yellow $$$\
  yellow @@@\
  yellow HHH\
  yellow #\
  yellow @@\
  blue a\
  blue sss\
  green a\
  green @

# Output 
1. A single line containing the number of possible SETs of three cards in the input.
2. A single line containing the maximum number of disjoint SETs in the input.
3. The cards forming a largest collection of disjoint SETs, each card on its own line and each
SET preceded by a blank line.

**For our example input above, an potential output would be:**\
9\
4\
blue #\
green $\
yellow @\
blue a\
blue AA\
blue @@@\
green a\
green A\
green @\
yellow #\
yellow @@\
yellow $$$
