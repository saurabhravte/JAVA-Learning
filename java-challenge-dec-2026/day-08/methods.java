/*
1.Orders.java: overload total for one cup, many cups and a named item

In Orders.java, write the three overloads of total. total(price) returns what one cup at that price costs. total(price, qty) returns price times qty, and 0 cups cost 0. total(item, qty) looks the item's price up with priceOf, which is already written, and returns what qty of it cost. All three return rupees as an int.
For example, total(40) returns 40, total(40, 3) returns 120, total(25, 0) returns 0, total("bun maska", 2) returns 100 and total("cutting chai", 3) returns 75.


2.Orders.java: add up any number of amounts

In Orders.java, make sum(amounts) return all the amounts added up. It takes any number of int amounts, or an int array, and no amounts at all returns 0.
For example, sum(40, 25, 50) returns 115, sum(40) returns 40, sum() returns 0 and sum of an array holding 40 and 50 returns 90.


3.Orders.java: restock every counter

In Orders.java, make addToAll(stock, cups) add cups to every slot of the stock array it is given. It returns nothing: the caller's own array must show the change. An empty array is fine and must not throw.
For example, with stock 10, 0, 35, after addToAll(stock, 50) the caller's stock is 60, 50, 85.


4.Orders.java: count down to chai with recursion

In Orders.java, make countdown(n) return a countdown from n, which is 0 or more, to Chai!, with the numbers and the word separated by single spaces. Write it with recursion, with countdown(0) as the base case.
For example, countdown(0) returns Chai!, countdown(1) returns 1 Chai!, countdown(3) returns 3 2 1 Chai! and countdown(10) returns 10 9 8 7 6 5 4 3 2 1 Chai!.


5.InterviewOrders.java, predict pass by value or by reference

In Orders.java, make predictCalls() return the lines the code in its comment prints, one string per line, in order, written exactly as Java prints them.
The check runs the same code and compares your list with what Java really printed.


*/

// Task 1
static int total(int price) {
  return price;
}

static int total(int price, int qty) {
  return price * qty;
}

static int total(String item, int qty) {
  return total(priceOf(item), qty);
}

// Task 2
static int sum(int... amounts) {
  int result = 0;
  for (int amount : amounts) {
    result += amount;
  }
  return result;
}

// Task 3
static void addToAll(int[] stock, int cups) {
  for (int i = 0; i < stock.length; i++) {
    stock[i] += cups;
  }
}

// Task 4
static String countdown(int n) {
  if (n == 0) {
    return "Chai!";
  }
  return n + " " + countdown(n - 1);
}

// Task 5
static List<String> predictCalls() {
  return List.of("40", "45", "45", "25");
}