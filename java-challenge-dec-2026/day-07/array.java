/*
1.Sales.java: add up the cups sold

In Sales.java, make total(cups) return all the cups in the array added up, using an enhanced for loop. An empty array returns 0.
For example, total of 12, 40, 31, 8 and 22 returns 113, an array with just 40 returns 40, and an empty array returns 0.


2.Sales.java: find the busiest hour of the day

In Sales.java, make busiestHour(cupsByHour) return the index, counting from 0, of the hour with the most cups. On a tie the earlier hour wins. An empty array returns -1.
For example, 12, 40, 31, 8, 22 returns 1; 1, 2, 3, 4, 5 returns 4; 5, 30, 12, 30 returns 1, not 3; a single hour returns 0; 0, 0 returns 0; an empty array returns -1.


3.Sales.java: sort a copy of the prices

In Sales.java, make sortedCopy(prices) return a new array with the same prices sorted smallest first. The array passed in must keep its order, and the result must be a new array, not the same one. An empty array returns an empty array.
For example, sortedCopy of 50, 25, 40, 10 returns 10, 25, 40, 50, and the array passed in is still 50, 25, 40, 10 afterwards.


4.Sales.java: fill the opening stock for every counter

In Sales.java, make openingStock(counters, cups) return a new array with one slot per counter, every slot holding the same number of cups. 0 counters returns an empty array.
For example, openingStock(3, 100) returns 100, 100, 100 and openingStock(1, 60) returns 60.


5.Sales.java: total each station's sales

In Sales.java, make stationTotals(sales) return a new array with one total per row of the 2D array, in row order: each row is one station, each value in it one hour's cups. Rows can have different lengths, an empty row totals 0, and no rows at all returns an empty array.
For example, rows 12, 40, 31 and 20, 55, 18 and 9, 14 return 83, 93, 23; an empty row and a row with 7 return 0, 7.


6.InterviewSales.java, predict == and Arrays.equals on two arrays

In Sales.java, make predictArrays() return the lines the code in its comment prints, one string per line, in order, written exactly as Java prints them (true or false in lower case, an array the way Arrays.toString shows it).
The check runs the same code and compares your list with what Java really printed.


*/

static int total(int[] cups) {
  int sum = 0;
  for (int c : cups) {
    sum += c;
  }
  return sum;
}

static int busiestHour(int[] cupsByHour) {
  if (cupsByHour.length == 0) {
    return -1;
  }
  int best = 0;
  for (int i = 1; i < cupsByHour.length; i++) {
    if (cupsByHour[i] > cupsByHour[best]) { // strictly greater, so ties keep the earlier hour
      best = i;
    }
  }
  return best;
}

static int[] sortedCopy(int[] prices) {
  int[] copy = Arrays.copyOf(prices, prices.length);
  Arrays.sort(copy);
  return copy;
}

static int[] openingStock(int counters, int cups) {
  int[] stock = new int[counters];
  Arrays.fill(stock, cups);
  return stock;
}

static int[] stationTotals(int[][] sales) {
  int[] totals = new int[sales.length];
  for (int i = 0; i < sales.length; i++) {
    for (int cups : sales[i]) {
      totals[i] += cups;
    }
  }
  return totals;
}

static List<String> predictArrays() {
  return List.of(
      "false",
      "false",
      "true",
      "true",
      "[45, 25, 50]",
      "false");
}