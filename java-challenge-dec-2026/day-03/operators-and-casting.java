/*
1.Bill.java: split a bill in whole rupees

In Bill.java, make two methods. share(total, people) returns what each person pays in whole rupees when the bill is split evenly, with the part that does not divide evenly dropped. leftover(total, people) returns the whole rupees left over after that split. When the bill divides evenly the leftover is 0, and when there are more people than rupees each share is 0 and the leftover is the whole bill.
For example, ₹130 between 4 gives share 32 and leftover 2; ₹120 between 3 gives 40 and 0; ₹25 between 30 gives 0 and 25.


2.Bill.java: an average price that keeps its decimals

In Bill.java, make averagePrice(total, items) return the average price of one item, total divided by items, as a double that keeps its decimal part.
For example, averagePrice(115, 2) returns 57.5, averagePrice(130, 4) returns 32.5 and averagePrice(120, 3) returns 40.0.


3.Bill.java: round 5% GST to the nearest rupee

In Bill.java, make gst(amount) return 5% of the amount, rounded to the nearest whole rupee, as an int. Halves go up. Nothing sold gives 0.
For example, gst(130) returns 7 (5% is 6.5), gst(50) returns 3 (2.5), gst(25) returns 1 (1.25), gst(40) returns 2 and gst(0) returns 0.


4.Bill.java: predict what casts and double sums print

In Bill.java, make predictCasts() return the lines the code in its comment prints, one string per line, in order, written exactly as Java prints them (a whole number like 7, a double with its decimal point like 7.0, every digit Java shows).
The check runs the same code and compares your list with what Java really printed.


5.InterviewBill.java, predict what ++ before and after give

In Bill.java, make predictTokens() return the lines the code in its comment prints, one string per line, in order, written exactly as Java prints them (whole numbers like 7).
The check runs the same code and compares your list with what Java really printed.


*/

static int share(int total, int people) {
  return total / people;          // int / int drops the remainder
}

static int leftover(int total, int people) {
  return total % people;          // % gives what the division dropped
}

static double averagePrice(int total, int items) {
  return (double) total / items;  // cast first, so the division happens as doubles
}

static int gst(int amount) {
  return (amount * 5 + 50) / 100; // 5% plus half a rupee, then drop the decimals
}

static List<String> predictCasts() {
  return List.of("57", "-57", "0.30000000000000004", "-126", "6.0");
}

static List<String> predictTokens() {
  return List.of("5", "6", "7", "16", "9");
}