// ---------TASK---------

// 1.Counter.java: print the welcome line
// In Counter.java, make main print exactly one line, Tapri Counter is open, and end it with a line break. Print nothing else. The capital letters and spaces must match.
// For example, running java Counter.java shows Tapri Counter is open and nothing more.

// 2.Counter.java: greet a station by its code
// In Counter.java, make greeting(station) return the text Welcome to Tapri, then a comma and a space, then the station code it was given. It returns the text; it does not print it.
// For example, greeting("SBC") returns Welcome to Tapri, SBC and greeting("NDLS") returns Welcome to Tapri, NDLS.

// 3.Counter.java: build one menu line
// In Counter.java, make priceLine(item, price) return one menu line: the item, a colon and a space, the rupee sign ₹, then the price, with no space between the rupee sign and the price. It returns the text; it does not print it.
// For example, priceLine("Masala chai", 40) returns Masala chai: ₹40 and priceLine("Parle-G", 10) returns Parle-G: ₹10.

// 4.Counter.java: print the whole menu
// In Counter.java, make printMenu() print the menu: one line per item, in the order of ITEMS, each line being the priceLine of that item and its price from PRICES, and each line ending with a line break. Print nothing else, no title and no empty line.
// For example, it prints Masala chai: ₹40, then Cutting chai: ₹25, then Bun maska: ₹50, each on its own line.

// 5.InterviewCounter.java, predict what print and println show
// In Counter.java, make predictOutput() return the lines that the code in its comment leaves on the screen, one string per line, in order, without the line breaks.
// The check runs the same code and compares your list with what Java really printed.



import java.util.List;

public class Counter {
  static final List<String> ITEMS =
      List.of("Masala chai", "Cutting chai", "Bun maska");
  static final int[] PRICES = { 40, 25, 50 };

  // Task 1
  public static void main(String[] args) {
    System.out.println("Tapri Counter is open");
  }

  // Task 2
  static String greeting(String station) {
    return "Welcome to Tapri, " + station;
  }

  // Task 3
  static String priceLine(String item, int price) {
    return item + ": ₹" + price;
  }

  // Task 4
  static void printMenu() {
    for (int i = 0; i < ITEMS.size(); i++) {
      System.out.println(priceLine(ITEMS.get(i), PRICES[i]));
    }
  }

  // Task 5
  static List<String> predictOutput() {
    return List.of("Chai is ready", "Bun maska", "Done");
  }
}