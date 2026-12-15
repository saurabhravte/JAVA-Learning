/*
1.Till.java: read a quantity and then an item name

In Till.java, make readOrder(in) read a quantity from one line and the item name from the next line of the Scanner, and return the quantity, then " x ", then the whole item line. Any lines after the item stay unread.
For example, with the input 2, a line break, masala chai and a line break, it returns 2 x masala chai; with 10, bun maska and then extra line, it returns 10 x bun maska.


2.Till.java: skip words until the customer types a number

In Till.java, make readCups(in) skip every token of the Scanner that is not a whole number and return the first one that is. When the input runs out first, or is empty, it returns -1. A decimal such as 2.5 is not a whole number, so it is skipped too.
For example, two cups please and then 3 on the next line returns 3, 5 returns 5, 2.5 four 4 7 returns 4, no idea returns -1 and empty input returns -1.


3.Till.java: turn typed text into rupees, or -1

In Till.java, make parseAmount(text) return the text as whole rupees, 0 or more, ignoring spaces around it. Anything else returns -1 and must not throw: a word, a decimal, a negative number, empty text, or a number too big for an int.
For example, 40 and space 40 space return 40 and 0 returns 0; forty, 40.5, -5, the empty string and 99999999999 return -1.


4.Till.java: run the command loop for add and total

In Till.java, make run(in) read the Scanner line by line until the input ends. Strip each line and skip blank ones. The first word is the command. add ITEM QTY, where the item can have spaces and the quantity is the last word, adds the quantity times the item's price from priceOf to a running total and prints Added QTY x ITEM. total prints Total: ₹ and the total so far, which starts at 0. Each printed line ends with a line break.
For example, add masala chai 2, add bun maska 1 and total print Added 2 x masala chai, Added 1 x bun maska and Total: ₹130. total, then add cutting chai 3 typed with spaces around it, then total print Total: ₹0, Added 3 x cutting chai and Total: ₹75.


5.Till.java: make the command loop stop at quit and handle bad lines

In Till.java, make run(in) also handle these lines, checking add in this order. add with only one word after it, or none, prints Usage: add ITEM QTY. add whose quantity is not a whole number of 1 or more prints Bad quantity: and the quantity word. add with an item that is not on the menu prints Not on the menu: and the item. quit prints Bye. Total: ₹ and the total, and reads no more lines. Any other command prints Unknown command: and the stripped line. A bad line adds nothing, and input that ends without quit just stops, with no Bye line.
For example, dance, add masala chai two, add masala chai 0, add filter coffee 1, add 2, a blank line, add bun maska 1, quit, add masala chai 5 and total print Unknown command: dance, Bad quantity: two, Bad quantity: 0, Not on the menu: filter coffee, Usage: add ITEM QTY, Added 1 x bun maska and Bye. Total: ₹50, and nothing after that. quit alone prints Bye. Total: ₹0.
*/

import java.util.Scanner;

/**
 * The till at the CSMT counter: it reads what the staff type
 * and must survive whatever they type.
 */
public class Till {
  public static void main(String[] args) {
    run(new Scanner(System.in));
  }

  static int priceOf(String item) {
    return switch (item) {
      case "masala chai" -> 40;
      case "cutting chai" -> 25;
      case "bun maska" -> 50;
      default -> -1;
    };
  }

  // Task 1
  static String readOrder(Scanner in) {
    int quantity = in.nextInt();
    in.nextLine(); // consume the line break left after the number
    String item = in.nextLine();
    return quantity + " x " + item;
  }

  // Task 2
  static int readCups(Scanner in) {
    while (in.hasNext()) {
      if (in.hasNextInt()) {
        return in.nextInt();
      }
      in.next(); // not a whole number: skip it
    }
    return -1;
  }

  // Task 3
  static int parseAmount(String text) {
    if (text == null) {
      return -1;
    }
    String t = text.strip();
    if (t.isEmpty()) {
      return -1;
    }
    for (int i = 0; i < t.length(); i++) {
      char c = t.charAt(i);
      if (c < '0' || c > '9') {
        return -1; // letters, '.', '-', '+', other digits
      }
    }
    try {
      return Integer.parseInt(t);
    } catch (NumberFormatException e) {
      return -1; // too big for an int
    }
  }

  // Tasks 4 and 5
  static void run(Scanner in) {
    long total = 0;
    while (in.hasNextLine()) {
      String line = in.nextLine().strip();
      if (line.isEmpty()) {
        continue;
      }
      String command = line.split("\\s+")[0];

      if (command.equals("add")) {
        String rest = line.substring(3).strip();
        int split = -1;
        for (int i = rest.length() - 1; i >= 0; i--) {
          if (Character.isWhitespace(rest.charAt(i))) {
            split = i;
            break;
          }
        }
        if (rest.isEmpty() || split < 0) {
          System.out.print("Usage: add ITEM QTY\n");
          continue;
        }
        String item = rest.substring(0, split).strip();
        String qtyWord = rest.substring(split + 1);
        int qty = parseAmount(qtyWord);
        if (qty < 1) {
          System.out.print("Bad quantity: " + qtyWord + "\n");
          continue;
        }
        int price = priceOf(item);
        if (price < 0) {
          System.out.print("Not on the menu: " + item + "\n");
          continue;
        }
        total += (long) price * qty;
        System.out.print("Added " + qty + " x " + item + "\n");
      } else if (command.equals("total")) {
        System.out.print("Total: ₹" + total + "\n");
      } else if (command.equals("quit")) {
        System.out.print("Bye. Total: ₹" + total + "\n");
        return;
      } else {
        System.out.print("Unknown command: " + line + "\n");
      }
    }
  }
}