package OnlineAssignment;
public class OA {
    public static String compress(String input) {
        StringBuilder sb = new StringBuilder();
        int count = 1;
        for (int i = 1; i < input.length(); i++) {
            if (input.charAt(i) == input.charAt(i - 1)) {
                count++;
            } else {
                if (count > 2) {
                    sb.append(count).append('x').append(input.charAt(i - 1));
                } else {
                    for(int j=0;j<count;j++){
                        sb.append(input.charAt(i - 1));
                    }
                }
                count = 1;
            }
        }
        if (count > 1) {
            sb.append(count).append('x').append(input.charAt(input.length() - 1));
        } else {
            sb.append(input.charAt(input.length() - 1));
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        String string = "AAABBCCCCAAAA";
        System.out.println(compress(string));

    }
}
