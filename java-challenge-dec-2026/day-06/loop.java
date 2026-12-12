/*

1.RushHour.java: count the trains the stock can serve

In RushHour.java, make trainsServed(stock, perTrain) return how many full trains the stock can serve, with a while loop, when each train takes perTrain cups (perTrain is more than 0). A train is served only in full, so stop when fewer than perTrain cups are left. No stock, or too little for one train, serves 0.
For example, trainsServed(100, 30) returns 3, trainsServed(90, 30) returns 3, trainsServed(20, 30) returns 0 and trainsServed(0, 30) returns 0.

2.RushHour.java: count the digits of a token number

In RushHour.java, make digits(token) return how many digits the token number has, with a do-while loop. The token is 0 or more, and 0 has one digit.
For example, digits(0) returns 1, digits(7) returns 1, digits(42) returns 2, digits(4096) returns 4 and digits(2147483647), the biggest int, returns 10.

3.RushHour.java: build a price table

In RushHour.java, make priceTable(price, upTo) return a price table with a for loop: one line for each quantity from 1 up to upTo, in order. A line is the quantity, then " x ₹", the price, " = ₹" and the quantity times the price. Every line ends with a newline, the last one too. upTo 0 returns the empty string.
For example, priceTable(40, 3) returns 1 x ₹40 = ₹40, 2 x ₹40 = ₹80 and 3 x ₹40 = ₹120, each followed by a newline; priceTable(25, 1) returns 1 x ₹25 = ₹25 and a newline.

4.RushHour.java: draw a stack of kulhads

In RushHour.java, make cupStack(rows) return a stack of cups with nested loops, one row per line. Row r, counting from 1, is rows minus r spaces, then r letters o with one space between them and no space at the end. Every line ends with a newline. rows 0 returns the empty string.
For example, cupStack(3) returns two spaces and o, then one space and o o, then o o o, each followed by a newline; cupStack(1) returns o and a newline.

5.RushHour.java: find the first combo for a budget

In RushHour.java, make comboFor(budget) return the first combo of masala chai at ₹40 each and bun maska at ₹50 each that costs exactly the budget, with 1 to 10 of each. Count chai from 1 to 10 in the outer loop and bun maska from 1 to 10 in the inner loop, and stop both loops at the first match with a labeled break. Return M chai + B bun maska, or No combo when nothing fits.
For example, comboFor(130) returns 2 chai + 1 bun maska and comboFor(400) returns 5 chai + 4 bun maska. 290 can be 1 chai + 5 bun maska or 6 chai + 1 bun maska: return the first found, 1 chai + 5 bun maska. comboFor(30) and comboFor(95) return No combo.

6.InterviewRushHour.java, FizzBuzz Tapri style

In RushHour.java, make callOut(n) print the numbers from 1 to n, one per line, except that multiples of 15 print Chai Bun, other multiples of 3 print Chai and other multiples of 5 print Bun. Every line ends with a line break. n 0 prints nothing.
For example, callOut(5) prints 1, 2, Chai, 4 and Bun on five lines, and the 15th line of a longer call-out is Chai Bun.

*/

/**
 * Helpers for the 6 am rush at the SBC counter: stock, tokens,
 * a price table, a stack of kulhads, a combo and a call-out.
 *
 * Tasks 1 to 6 are in this file, one comment above each
 * method. Keep every name and type as it is: the checks call
 * them.
 */
public class RushHour {
  public static void main(String[] args) {
    System.out.println(
        "Trains served: " + trainsServed(100, 30));
    System.out.println(
        "Digits in token 4096: " + digits(4096));
    System.out.print(priceTable(40, 3));
    System.out.print(cupStack(3));
    System.out.println(comboFor(130));
    callOut(15);
  }

  /**
   * Task 1: count the trains the stock can serve
   *
   * With a while loop, count how many full trains the stock
   * can serve when each train takes perTrain cups (perTrain is
   * more than 0). A train is served only in full: stop when
   * fewer than perTrain cups are left. No stock, or too little
   * for one train, serves 0.
   *
   *   Returns:  an int, the number of trains
   *   Example:  trainsServed(100, 30) returns 3,
   *             trainsServed(90, 30) returns 3,
   *             trainsServed(20, 30) returns 0
   *
   * Careful: a loop whose condition never turns false runs
   * for ever, and the Check stops it after 5 seconds.
   *
   * Stuck? Press "What do I do next?" under this task.
   */
  static int trainsServed(int stock, int perTrain) {

    int trains = 0;
    while(stock >= perTrain){
      stock -= perTrain;
      trains++;
    }
    return trains;

  }

  /**
   * Task 2: count the digits of a token number
   *
   * With a do-while loop, count the digits of a token number
   * (0 or more). 0 has one digit.
   *
   *   Returns:  an int, the number of digits
   *   Example:  digits(0) returns 1, digits(7) returns 1,
   *             digits(42) returns 2, digits(4096) returns 4,
   *             digits(2147483647) returns 10
   *
   * Stuck? Press "What do I do next?" under this task.
   */
  static int digits(int token) {
     int count = 0;
  do {
    count++;
    token /= 10;
  } while (token > 0);
  return count; 
  }

  /**
   * Task 3: build a price table
   *
   * With a for loop, return a price table from 1 up to upTo
   * cups, one line for each quantity, in order. A line is
   * the quantity, " x ₹", the price, " = ₹" and the
   * quantity times the price. Every line ends with "\n", the
   * last one too. upTo 0 gives the empty string "".
   *
   *   Returns:  a String
   *   Example:  priceTable(40, 2) returns
   *             "1 x ₹40 = ₹40\n2 x ₹40 = ₹80\n"
   *
   * Stuck? Press "What do I do next?" under this task.
   */
  static String priceTable(int price, int upTo) {
     StringBuilder sb = new StringBuilder();
    for (int q = 1; q <= upTo; q++) {
      sb.append(q).append(" x ₹").append(price)
        .append(" = ₹").append(q * price).append("\n");
    }
    return sb.toString();
  }

  /**
   * Task 4: draw a stack of kulhads
   *
   * With nested loops, return a stack of cups, one row per
   * line. Row r (counting from 1) is rows - r spaces, then r
   * letters o with one space between them, and no space at
   * the end. Every line ends with "\n". rows 0 gives "".
   *
   *   Returns:  a String
   *   Example:  cupStack(3) returns "  o\n o o\no o o\n",
   *             which prints as
   *               o
   *              o o
   *             o o o
   *
   * Stuck? Press "What do I do next?" under this task.
   */
  static String cupStack(int rows) {
    StringBuilder sb = new StringBuilder();
    for (int r = 1; r <= rows; r++) {
      for (int s = 0; s < rows - r; s++) {
        sb.append(' ');
      }
      for (int i = 0; i < r; i++) {
        if (i > 0) sb.append(' ');
        sb.append('o');
      }
      sb.append("\n");
    }
    return sb.toString();
  }

  /**
   * Task 5: find the first combo for a budget
   *
   * Find the first combo of masala chai (₹40 each) and bun
   * maska (₹50 each) that costs exactly the budget, with 1 to
   * 10 of each. Count chai from 1 to 10 in the outer loop and
   * bun maska from 1 to 10 in the inner loop, and stop both
   * loops at the first match, with a labeled break.
   *
   *   Returns:  "M chai + B bun maska", or "No combo" when
   *             nothing fits
   *   Example:  comboFor(130) returns "2 chai + 1 bun maska";
   *             comboFor(95) returns "No combo"
   *
   * Careful: 290 is 1 chai + 5 bun maska and also 6 chai +
   * 1 bun maska. Return the first one found, the one with
   * fewer chai.
   *
   * Stuck? Press "What do I do next?" under this task.
   */
  static String comboFor(int budget) {
     String result = "No combo";
    search:
    for (int chai = 1; chai <= 10; chai++) {
      for (int bun = 1; bun <= 10; bun++) {
        if (chai * 40 + bun * 50 == budget) {
          result = chai + " chai + " + bun + " bun maska";
          break search;
        }
      }
    }
    return result;
  }

  /**
   * Task 6 (interview question): FizzBuzz, Tapri style
   *
   * Print the numbers from 1 to n, one per line, except:
   * multiples of 15 print "Chai Bun", other multiples of 3
   * print "Chai", and other multiples of 5 print "Bun". Every
   * line ends with a line break. n 0 prints nothing.
   *
   *   Prints:   one line per number from 1 to n
   *   Example:  callOut(5) prints 1, 2, Chai, 4 and Bun, one
   *             per line; the 15th line is Chai Bun
   *
   * Kabir will ask: why does the order of your checks matter?
   *
   * Stuck? Press "What do I do next?" under this task.
   */
  static void callOut(int n) {
    for (int i = 1; i <= n; i++) {
      if (i % 15 == 0) {
        System.out.println("Chai Bun");
      } else if (i % 3 == 0) {
        System.out.println("Chai");
      } else if (i % 5 == 0) {
        System.out.println("Bun");
      } else {
        System.out.println(i);
      }
    }
  }
}
