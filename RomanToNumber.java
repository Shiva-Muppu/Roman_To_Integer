
import java.util.*;

class RomanToNumber {

    public int romanToInt(String s) {
        Map<Character, Integer> map = new HashMap<>();
        map.put('I', 1);
        map.put('V', 5);
        map.put('X', 10);
        map.put('L', 50);
        map.put('C', 100);
        map.put('D', 500);
        map.put('M', 1000);

        int total = 0;
        int i = s.length() - 1;
        int prev = 0;

        while (i >= 0) {
            int curr = map.get(s.charAt(i));
            if (curr < prev) {
                total -= curr;
            } else {
                total += curr;
            }
            prev = curr;
            i--;
        }
        return total;
    }

    public static void main(String[] args) {
        RomanToNumber obj = new RomanToNumber();
        String roman = "MCMXCIV";
        int result = obj.romanToInt(roman);
        System.out.println("Roman numeral " + roman + " = " + result);
    }

}
