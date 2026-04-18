package OnlineAssignment;
public class OA2 {
    public static void main(String[] args) {
        String s = "[][][][][[]]";
        System.out.println(minSwap(s));
    }

    public static int minSwap(String input) {
        int countOpen = 0, swap = 0, imbalance = 0;

        for (char c : input.toCharArray()) {
            if (c == '[') {
                countOpen++;
                if (imbalance > 0) {
                    swap += imbalance;
                    imbalance--;
                    countOpen--;
                }
            } else if (c == ']') {
                if (countOpen == 0) {
                    imbalance++;
                } else {
                    countOpen--;
                }
            }
        }
        return swap;
    }
}
