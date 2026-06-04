package lesson_16_5_26.Homework1;
//exercise 19
public class PalindromesDemo {
    public boolean palindrome(String a) {
        int left = 0;
        int right = a.length() - 1;

        while (left < right) {
            if (a.charAt(left) != a.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }

        return true;
    }
    public static void main(String[] args) {

        String word = "racecar";
        PalindromesDemo p = new PalindromesDemo();
        boolean t = p.palindrome(word);
        System.out.println(t);
    }
}
