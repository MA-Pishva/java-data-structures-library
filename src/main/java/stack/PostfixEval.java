package stack;

import java.util.StringTokenizer;

public class PostfixEval {
    public static int evaluatePostfix(String exp) {
        Stack<Integer> stack = new Stack<>(exp.length() + 1);
        StringTokenizer tok = new StringTokenizer(exp);

        while (tok.hasMoreElements()) {
            String token = tok.nextToken();

            if (isLiteral(token))
                stack.push(Integer.parseInt(token));
            else {
                int val1 = stack.pop();
                int val2 = stack.pop();

                switch (token) {
                    case "+":
                        stack.push(val2 + val1);
                        break;
                    case "-":
                        stack.push(val2 - val1);
                        break;
                    case "/":
                        stack.push(val2 / val1);
                        break;
                    case "*":
                        stack.push(val2 * val1);
                        break;
                    case "^":
                        stack.push((int) Math.pow(val2, val1));
                        break;
                }
            }
        }
        return stack.pop();
    }

    private static boolean isLiteral(String token) {
        try {
            Integer.parseInt(token);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}
