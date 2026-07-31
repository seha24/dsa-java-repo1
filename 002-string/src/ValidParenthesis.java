// leetCode #20

import java.util.Stack;

public class ValidParenthesis {

    public static void main(String[] args) {

        String str1 = "{([(){}[{{()}}]])}";
        String str2 = "{([(){}[{{()}}]])}(]";

        System.out.println(isValidBruteForcePairEliminationApproach(str1));
        System.out.println(isValidBruteForcePairEliminationApproach(str2));

        System.out.println("------------------");

        System.out.println(isValidBracketValidationWithStackApproach(str1));
        System.out.println(isValidBracketValidationWithStackApproach(str2));
    }

    public static boolean isValidBruteForcePairEliminationApproach(String s) {

        while (s.contains("()") || s.contains("[]") || s.contains("{}")) {
            s = s.replace("()", "");
            s = s.replace("[]", "");
            s = s.replace("{}", "");
        }

        return s.isEmpty();

        //Tc:   n * n   (n is the length of the string)
        //Sc:   n       (because of string operations that create new strings instances)
    }

    public static boolean isValidBracketValidationWithStackApproach(String s) {
        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (c == '(') {
                stack.push(')');
            } else if (c == '{') {
                stack.push('}');
            } else if (c == '[') {
                stack.push(']');
            } else {
                if (stack.isEmpty()){
                    return false;
                }

                if (stack.pop() != c){
                    return false;
                }
            }
        }

        return stack.isEmpty();

        //Tc:   n
        //Sc:   n
    }

}
/*
    public static void main(String[] args) {}
    public static void method1() {}

    //Tc:
    //Sc:
*/