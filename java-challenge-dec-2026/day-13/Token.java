/*
1.Token.java: number tokens from one shared counter

In Token.java, make next(station) count one more token in the shared static counter issued, then return a new Token for that station whose number is the new count. Numbers run across every station: the first token of a day is 1, and each call gets the next number, whatever the station.
For example, at the start of a day next("SBC") is token 1 at SBC, then next("NDLS") is token 2 at NDLS, and next("SBC") is token 3 at SBC.


2.Token.java: count today's tokens and start a new day

In Token.java, make issuedSoFar() return how many tokens all stations together have been given since the last reset, and make resetForNewDay() set that count back to 0, so the next token issued is number 1 again.
For example, after resetForNewDay(), issuedSoFar() is 0. After two calls to next it is 2. After another reset, next("NDLS") is token 1 and issuedSoFar() is 1. The check issues its tokens with next, from task 1.


3.Token.java: print a token's label

In Token.java, make label() return this token's station, a dash, and its number padded with zeros to three digits.
For example, token 7 at SBC is SBC-007, token 42 at CSMT is CSMT-042, and token 123 at SBC is SBC-123. The check makes its tokens with next, from task 1.


4.Token.java: a real GST constant, used by withGst

In Token.java, make GST_PERCENT a constant: static and final, still 5. Then make withGst(amount) return the amount in rupees plus GST_PERCENT percent of it, rounded down to whole rupees with int arithmetic.
For example, withGst(40) returns 42, withGst(25) returns 26 (1.25 rounds down to 1), withGst(100) returns 105 and withGst(0) returns 0.


5.Token.java: make the constructor private

In Token.java, make Token's constructor private, so code outside the class cannot build a token with any number it likes, and next(station) is the only way to get one. next still works, because it is inside the class.
For example, Token.next("SBC") still returns a token at SBC, while new Token("SBC", 99) in another class no longer compiles.


6.InterviewToken.java, predict which classes compile

In Token.java, make predictCompiles() return four booleans, one for each small class in its comment, in order (TokenA, TokenB, TokenC, TokenD): true if javac compiles that class, false if it does not.
The check compiles the same four classes and compares your list with what javac really said.


*/


import java.util.List;

public class Token {
  /** GST on every bill, in percent. Task 4: a constant. */
  static final int GST_PERCENT = 5;

  /** Tokens issued today, by every station together. */
  private static int issued = 0;

  private final String station;
  private final int number;

  // Task 1
  static Token next(String station) {
    issued++;
    return new Token(station, issued);
  }

  // Task 2
  static int issuedSoFar() {
    return issued;
  }

  static void resetForNewDay() {
    issued = 0;
  }

  String getStation() {
    return station;
  }

  int getNumber() {
    return number;
  }

  // Task 3
  String label() {
    return station + "-" + String.format("%03d", number);
  }

  // Task 4
  static int withGst(int amount) {
    return amount + amount * GST_PERCENT / 100;
  }

  // Task 5
  private Token(String station, int number) {
    this.station = station;
    this.number = number;
  }

  // Task 6
  static List<Boolean> predictCompiles() {
    return List.of(false, true, true, false);
  }

  public static void main(String[] args) {
    System.out.println(next("SBC").label());
    System.out.println(next("NDLS").label());
    System.out.println(next("SBC").label());
    System.out.println(
        "Masala chai with GST: ₹" + withGst(40));
  }
}