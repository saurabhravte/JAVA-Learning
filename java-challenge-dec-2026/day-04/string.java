/*
1.Receipt.java: clean up a customer's name

In Receipt.java, make cleanName(raw) return the name without the spaces around it, with its first letter in upper case and every other letter in lower case. A one-letter name is just that letter in upper case. A name that is empty or only spaces returns Guest.
For example, cleanName(" aNJali ") returns Anjali, cleanName("MEERA") returns Meera, cleanName(" k ") returns K, and cleanName(" ") and cleanName("") both return Guest.


2.Receipt.java: read the station code from a ticket

In Receipt.java, make station(ticketId) return everything before the first dash of the ticket number. A ticket number with no dash at all is returned whole.
For example, station("SBC-2026-0042") returns SBC, station("NDLS-2026-7") returns NDLS and station("CSMT") returns CSMT.


3.Receipt.java: tidy a messy order

In Receipt.java, make tidyOrder(order) split the order at every comma, remove the spaces around each item, and join the items back with a comma and one space between them. One item with no comma comes back stripped. An order that is empty or only spaces returns the empty string.
For example, tidyOrder("masala chai , cutting chai,bun maska ") returns masala chai, cutting chai, bun maska and tidyOrder(" bun maska") returns bun maska.


4.Receipt.java: format one receipt line

In Receipt.java, make line(item, qty, price) return one receipt line: the item padded with spaces on the right to 14 characters, then a space, an x and the quantity, then two spaces, the rupee sign ₹ and the amount, which is qty times price.
For example, line("Masala chai", 2, 40) returns Masala chai x2 ₹80 and line("Cutting chai", 10, 25) returns Cutting chai x10 ₹250.


5.Receipt.java: build the whole receipt

In Receipt.java, make receipt(station, lines) return the whole receipt as one String: HEADER with the station code filled in, then each line from the list followed by a line break, then a line of 24 dashes followed by a line break. A receipt with no lines is the header and the dashes.
For example, receipt("SBC", an empty list) returns Tapri Counter, Station: SBC and 24 dashes, each on its own line, with a line break at the end.


6.InterviewReceipt.java, predict == and equals on strings

In Receipt.java, make predictComparisons() return the lines the code in its comment prints, one string per line, in order, each one true or false in lower case.
The check runs the same code and compares your list with what Java really printed.


*/

// Task 1
static String cleanName(String raw) {
  String name = raw.strip();
  if (name.isEmpty()) {
    return "Guest";
  }
  return name.substring(0, 1).toUpperCase()
      + name.substring(1).toLowerCase();
}

// Task 2
static String station(String ticketId) {
  int dash = ticketId.indexOf('-');
  if (dash == -1) {
    return ticketId;
  }
  return ticketId.substring(0, dash);
}

// Task 3
static String tidyOrder(String order) {
  String[] items = order.split(",");
  for (int i = 0; i < items.length; i++) {
    items[i] = items[i].strip();
  }
  return String.join(", ", items);
}

// Task 4
static String line(String item, int qty, int price) {
  return String.format("%-14s x%d  ₹%d", item, qty, qty * price);
}

// Task 5
static String receipt(String station, List<String> lines) {
  StringBuilder sb = new StringBuilder(HEADER.formatted(station));
  for (String l : lines) {
    sb.append(l).append("\n");
  }
  sb.append("-".repeat(24)).append("\n");
  return sb.toString();
}

// Task 6
static List<String> predictComparisons() {
  return List.of("true", "false", "true", "true", "false", "true");
}