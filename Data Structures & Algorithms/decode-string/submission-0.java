class Solution {
    public String decodeString(String s) {
        Stack<String> stackStr = new Stack<>();
        Stack<Integer> freq = new Stack<>();
        Stack<Character> brackets = new Stack<>();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (Character.isDigit(ch)) {
                String stringNum = "";

                while (i < s.length() && Character.isDigit(s.charAt(i))) {
                    stringNum += s.charAt(i);
                    i++;
                }

                int num = Integer.parseInt(stringNum);
                freq.push(num);
                i--; // compensate for the for-loop increment

            } else if (ch >= 'a' && ch <= 'z') {
                String tmp = stackStr.isEmpty() ? "" : stackStr.pop();
                stackStr.push(tmp + ch);

            } else if (ch == '[') {
                brackets.push(ch);
                stackStr.push(""); // start a new string

            } else { // ]
                brackets.pop();

                int num = freq.pop();
                String tmp = stackStr.pop();

                String result = "";

                for (int k = 0; k < num; k++) {
                    result += tmp;
                }

                String previous = stackStr.isEmpty() ? "" : stackStr.pop();
                stackStr.push(previous + result);
            }
        }

        return stackStr.isEmpty() ? "" : stackStr.pop();
    }
}