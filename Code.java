import java.util.Stack;

public class Code {

    public static int longestValidParentheses(String s) {

        Stack<Integer> stack = new Stack<>();

        // Base index
        stack.push(-1);

        int maxLength = 0;

        for (int i = 0; i < s.length(); i++) {

            if (s.charAt(i) == '(') {
                stack.push(i);
            } else {
                stack.pop();

                if (stack.isEmpty()) {
                    // Invalid closing bracket
                    stack.push(i);
                } else {
                    maxLength = Math.max(maxLength, i - stack.peek());
                }
            }
        }

        return maxLength;
    }

    public static void main(String[] args) {

        String[] testCases = {
                "(()",
                ")()())",
                "",
                "()(()",
                "()(())",
                "((()))",
                "())((())"
        };

        for (String s : testCases) {
            System.out.println("Input : \"" + s + "\"");
            System.out.println("Output: " + longestValidParentheses(s));
            System.out.println();
        }
    }
}