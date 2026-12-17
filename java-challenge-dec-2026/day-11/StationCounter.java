/*
1.StationCounter.java: fix the constructor whose parameters hide the fields

In StationCounter.java, fix the full constructor StationCounter(station, name, openingStock) so it stores its three parameters in the counter's station, name and openingStock fields. Each of its lines now assigns a parameter to itself, so the fields stay null and 0. A new counter has sold nothing, so its cups sold is 0 and its stock left equals its opening stock.
For example, new StationCounter("SBC", "Platform 1", 120) has station SBC, name Platform 1, opening stock 120, 0 cups sold and 120 cups left.


2.StationCounter.java: chain the shorter constructors to the full one

In StationCounter.java, write the two shorter constructors by calling another constructor with this(...), not by setting the fields again. StationCounter(station, openingStock) makes a counter named Main counter. StationCounter(station) makes a counter named Main counter with the default stock of 100 cups.
For example, new StationCounter("NDLS", 80) has station NDLS, name Main counter and opening stock 80; new StationCounter("CSMT") has station CSMT, name Main counter and opening stock 100.


3.StationCounter.java: open today's counter from yesterday's

In StationCounter.java, write the handover constructor StationCounter(yesterday). It builds today's counter, a new object, with yesterday's station and name, and an opening stock equal to the cups yesterday's counter had left. Nothing is sold yet today, and yesterday's counter must not change.
For example, if yesterday's SBC / Platform 1 counter opened with 120 and sold 90, today's counter is SBC / Platform 1 with opening stock 30 and 0 cups sold, and yesterday's still has 90 sold.


4.StationCounter.java: return this from sell so sales can be chained

In StationCounter.java, make sell(cups) add cups to this counter's cups sold and then return this same counter object, never a new one and never null, so calls can chain one after another.
For example, after counter.sell(3) returns the counter itself, counter.sell(2).sell(5) leaves cups sold at 10, and a counter that opened with 120 then has 110 left.


5.StationCounter.java: remove the constructor that makes a counter with no station

In StationCounter.java, delete the constructor that takes no arguments, so a counter can no longer be built without a station. Keep the other four constructors: the check counts exactly four, and none of them takes no arguments.
For example, after the change new StationCounter("SBC") still compiles, and new StationCounter() with no arguments does not.
*/


/**
 * One Tapri counter at a railway station, for one shift: its
 * station, its name, the stock it opened with and the cups
 * sold so far.
 */
public class StationCounter {
  /** The station code, for example "SBC". */
  String station;
  /** Which counter at the station, for example "Platform 1". */
  String name;
  /** Cups of chai the counter started the shift with. */
  int openingStock;
  /** Cups sold so far this shift. */
  int cupsSold;

  /** Task 1: the full constructor. */
  StationCounter(String station, String name,
      int openingStock) {
    this.station = station;
    this.name = name;
    this.openingStock = openingStock;
  }

  /** Task 2: default name "Main counter". */
  StationCounter(String station, int openingStock) {
    this(station, "Main counter", openingStock);
  }

  /** Task 2: default name and default stock of 100. */
  StationCounter(String station) {
    this(station, 100);
  }

  /** Task 3: open today's counter from yesterday's. */
  StationCounter(StationCounter yesterday) {
    this(yesterday.station, yesterday.name,
        yesterday.stockLeft());
  }

  /** Cups still on the counter: opening stock minus sold. */
  int stockLeft() {
    return openingStock - cupsSold;
  }

  /** Task 4: add the sale and return this counter. */
  StationCounter sell(int cups) {
    cupsSold += cups;
    return this;
  }

  /** For example "SBC / Platform 1: 30 cups left". */
  @Override
  public String toString() {
    return station + " / " + name + ": " + stockLeft()
        + " cups left";
  }

  public static void main(String[] args) {
    StationCounter counter =
        new StationCounter("SBC", "Platform 1", 120);
    System.out.println(counter);
  }
}