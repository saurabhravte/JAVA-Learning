/*
1.Order.java: what one order costs

In Order.java, make total() return what this one order costs: its price times its quantity, in rupees. An order with quantity 0 costs 0.
For example, 3 cutting chai at 25 returns 75.


2.Order.java: add cups to one order

In Order.java, make addCups(cups) add that many cups to this order's quantity. It returns nothing. Only the order it is called on changes: another order with the same values stays as it was. Calling it again adds again.
For example, an order of 1 masala chai has quantity 3 after addCups(2), and 4 after addCups(1) more.


3.Order.java: an order that prints as a line

In Order.java, make toString() return the order as one line: the quantity, then " x ", the item, then " = ₹" and the total.
For example, 2 masala chai at 40 prints as 2 x Masala chai = ₹80. Joining an order to a string uses the same line, so "Order: " plus 3 cutting chai at 25 is Order: 3 x Cutting chai = ₹75.


4.Order.java: copy an order into a new object

In Order.java, make copy() return a new Order object, never this same one, with the same item, price and quantity. Changing the copy afterwards must not change the original. It never returns null.
For example, the copy of 2 x Masala chai at 40 is another 2 x Masala chai at 40; setting the copy's quantity to 5 leaves the original at 2.


5.Tray.java: add up a tray with empty slots

In Tray.java, make total() return the sum of the totals of the orders in the tray's three slots. A slot with no order in it is null: skip it. An empty tray returns 0.
For example, 2 x Masala chai at 40 and 1 x Bun maska at 50 with the middle slot empty returns 130.


6.InterviewTray.java, predict what two references print

In Tray.java, make predictOutput() return the lines the code in its comment prints, one string per line, in order, written exactly as Java prints them (a number like 7, or true or false in lower case).
The check runs the same code and compares your list with what Java really printed.

*/

int total() {
  return price * quantity;
}

void addCups(int cups) {
  quantity += cups;
}

@Override
public String toString() {
  return quantity + " x " + item + " = ₹" + total();
}

Order copy() {
  Order other = new Order();
  other.item = item;
  other.price = price;
  other.quantity = quantity;
  return other;
}

int total() {
  int sum = 0;
  for (Order order : slots) {
    if (order != null) {
      sum += order.total();
    }
  }
  return sum;
}

static List<String> predictOutput() {
  return List.of("3", "true", "false", "true");
}