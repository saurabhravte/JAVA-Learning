/*
Count the Segments in a String
*/

class Solution {

    public int countSegments(String s) {
        // s: a string input
       int count = 0;
       for (int i = 0; i < s.length(); i++) {
        if(s.charAt(i) != ' ' && (i == 0 || s.charAt(i - 1) == ' ')){
            count++;
        }
       }
       return count;
    }
}
