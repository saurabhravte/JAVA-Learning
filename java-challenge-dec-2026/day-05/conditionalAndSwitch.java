/*
1.Rules.java: the discount for a bill

In Rules.java, make discountPercent(total, member) return the discount in percent, as a whole number. A bill of 500 or more gets 15, member or not. A bill from 200 to 499 gets 10 for a member and 5 for anyone else. A bill under 200 gets 5 for a member and 0 for anyone else.
For example, ₹600 not a member returns 15, ₹500 a member returns 15, ₹250 a member returns 10, ₹200 not a member returns 5, ₹199 a member returns 5 and ₹40 not a member returns 0.


2.Rules.java: spot a priority ticket safely

In Rules.java, make isPriority(ticket) return true when the ticket starts with STAFF or with VIP, in capitals, and false otherwise. An empty ticket is not priority. A missing ticket, null, is not priority either, and must not throw a NullPointerException.
For example, isPriority("VIP-0007") and isPriority("STAFF-12") return true; isPriority("SBC-2026-0042"), isPriority("") and isPriority(null) return false.


3.Rules.java: one cup or many cups

In Rules.java, make cupLabel(cups) return the number, a space, and the word cup when there is exactly 1, or cups for any other number, 0 included. Use the ternary operator for the choice.
For example, cupLabel(1) returns 1 cup, cupLabel(3) returns 3 cups and cupLabel(0) returns 0 cups.


4.Rules.java: look up a price with a switch

In Rules.java, make price(item) return the price in rupees with a switch expression: masala chai and adrak chai 40 (one arm with both labels), cutting chai 25, bun maska 50, Parle-G 10. The names match exactly as written here, capitals included. Any other item throws an IllegalArgumentException.
For example, price("adrak chai") returns 40 and price("Parle-G") returns 10; price("filter coffee") throws an IllegalArgumentException.


5.Rules.java: turn a platform code into a message

In Rules.java, make trainAlert(code, minutes) return the platform message. ARR gives Train arriving in N min. DEP gives Train leaving in N min. DLY under 60 minutes gives Train delayed by N min, and from 60 minutes gives Train delayed by H h, where H is the whole hours, rounded down. Any other code gives Check the board. N is the minutes it was given.
For example, ("ARR", 5) gives Train arriving in 5 min, ("DLY", 45) gives Train delayed by 45 min, ("DLY", 60) gives Train delayed by 1 h, ("DLY", 150) gives Train delayed by 2 h and ("XYZ", 0) gives Check the board.


6.InterviewRules.java, predict what an old switch prints

In Rules.java, make predictFallThrough() return the lines the code in its comment prints, one string per line, in order, written exactly as they appear in the code.
The check runs the same code and compares your list with what Java really printed.

*/

import java.util.List;

/**
 * Meera's rules for the counter: discounts, priority, prices
 * and alerts.
 */
public class Rules {
  public static void main(String[] args) {
    System.out.println("Discount on ₹250 for a member: "
        + discountPercent(250, true) + "%");
    System.out.println(
        "VIP-0007 is priority: " + isPriority("VIP-0007"));
    System.out.println(cupLabel(3));
    System.out.println("Adrak chai: ₹" + price("adrak chai"));
    System.out.println(trainAlert("DLY", 75));
  }

  // Task 1: check the biggest bill first
  static int discountPercent(int total, boolean member) {
    if (total >= 500) {
      return 15;
    }
    if (total >= 200) {
      return member ? 10 : 5;
    }
    return member ? 5 : 0;
  }

  // Task 2: the null check must come before startsWith
  static boolean isPriority(String ticket) {
    return ticket != null
        && (ticket.startsWith("STAFF") || ticket.startsWith("VIP"));
  }

  // Task 3: ternary operator
  static String cupLabel(int cups) {
    return cups + (cups == 1 ? " cup" : " cups");
  }

  // Task 4: switch expression
  static int price(String item) {
    return switch (item) {
      case "masala chai", "adrak chai" -> 40;
      case "cutting chai" -> 25;
      case "bun maska" -> 50;
      case "Parle-G" -> 10;
      default -> throw new IllegalArgumentException(
          "Unknown item: " + item);
    };
  }

  // Task 5: integer division rounds the hours down
  static String trainAlert(String code, int minutes) {
    return switch (code) {
      case "ARR" -> "Train arriving in " + minutes + " min";
      case "DEP" -> "Train leaving in " + minutes + " min";
      case "DLY" -> minutes < 60
          ? "Train delayed by " + minutes + " min"
          : "Train delayed by " + (minutes / 60) + " h";
      default -> "Check the board";
    };
  }

  // Task 6: no break after "cutting", so it falls into "kulhad"
  static List<String> predictFallThrough() {
    return List.of("Cutting glass", "Kulhad", "Served");
  }
}
