class Solution {
    public int evalRPN(String[] tokens) {
        Deque<Integer> stack = new ArrayDeque<>();
        Set<String> operations = new HashSet<>();
        operations.add("+");
        operations.add("-");
        operations.add("*");
        operations.add("/");

        for(String token : tokens) {
            if (operations.contains(token)) {
                List<Integer> operands = new ArrayList<>();
                int result = stack.pop();

                if (!stack.isEmpty()) {
                    int operand = stack.pop();
                    switch (token) {
                        case "+": result += operand; break;
                        case "-": result = operand - result; break;
                        case "*": result *= operand; break;
                        case "/": result = operand / result; break;
                    }
                }
                stack.push(result);

            } else {
                stack.push(Integer.parseInt(token));
            }
        }

        return stack.pop();
    }
}
