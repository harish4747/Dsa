package dsa.stack;

public class Main {
    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {

        testPush();
        testPop();
        testPeek();
        testEmpty();
        testSize();
        testSearch();
        testDuplicates();
        testNullValues();
        testClear();
        testDynamicGrowth();
        testLIFO();
        testMixedOperations();
        testGenerics();
        testExceptions();

        System.out.println("\n========== TEST SUMMARY ==========");
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
        System.out.println("Total : " + (passed + failed));

        if (failed > 0) {
            throw new AssertionError("Some tests failed!");
        }
    }

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("[PASS] " + name);
        } else {
            failed++;
            System.out.println("[FAIL] " + name);
        }
    }

    // 1. PUSH TESTS
    private static void testPush() {
        MyStack<Integer> stack = new MyStack<>();

        check("New stack accepts push", stack.push(10) == 10);
        check("Push second element", stack.push(20) == 20);
        check("Push third element", stack.push(30) == 30);
        check("Size after push", stack.size() == 3);
    }

    // 2. POP TESTS
    private static void testPop() {
        MyStack<Integer> stack = new MyStack<>();

        stack.push(10);
        stack.push(20);
        stack.push(30);

        check("Pop returns top element", stack.pop() == 30);
        check("Pop decreases size", stack.size() == 2);
        check("Pop returns next element", stack.pop() == 20);
        check("Pop last element", stack.pop() == 10);
        check("Stack empty after all pops", stack.empty());
    }

    // 3. PEEK TESTS
    private static void testPeek() {
        MyStack<Integer> stack = new MyStack<>();

        stack.push(10);
        stack.push(20);

        check("Peek returns top", stack.peek() == 20);
        check("Peek does not remove element", stack.size() == 2);
        check("Peek remains same", stack.peek() == 20);
    }

    // 4. EMPTY TESTS
    private static void testEmpty() {
        MyStack<Integer> stack = new MyStack<>();

        check("New stack is empty", stack.empty());

        stack.push(10);
        check("Stack not empty after push", !stack.empty());

        stack.pop();
        check("Stack empty after pop", stack.empty());
    }

    // 5. SIZE TESTS
    private static void testSize() {
        MyStack<Integer> stack = new MyStack<>();

        check("Initial size is zero", stack.size() == 0);

        stack.push(10);
        stack.push(20);

        check("Size is two", stack.size() == 2);

        stack.pop();

        check("Size after pop is one", stack.size() == 1);
    }

    // 6. SEARCH TESTS
    private static void testSearch() {
        MyStack<Integer> stack = new MyStack<>();

        stack.push(10);
        stack.push(20);
        stack.push(30);

        check("Search top element", stack.search(30) == 1);
        check("Search middle element", stack.search(20) == 2);
        check("Search bottom element", stack.search(10) == 3);
        check("Search missing element", stack.search(100) == -1);
        check("Search empty stack", new MyStack<Integer>().search(10) == -1);
    }

    // 7. DUPLICATE TESTS
    private static void testDuplicates() {
        MyStack<Integer> stack = new MyStack<>();

        stack.push(10);
        stack.push(20);
        stack.push(10);

        check("Search duplicate finds nearest", stack.search(10) == 1);

        stack.pop();

        check("Search duplicate after pop", stack.search(10) == 2);
    }

    // 8. NULL TESTS
    private static void testNullValues() {
        MyStack<Integer> stack = new MyStack<>();

        stack.push(10);
        stack.push(null);
        stack.push(30);

        check("Push null", stack.size() == 3);
        check("Peek non-null top", stack.peek() == 30);
        check("Search null", stack.search(null) == 2);

        stack.pop();

        check("Pop after null", stack.pop() == null);
        check("Search null after pop", stack.search(null) == -1);
    }

    // 9. CLEAR TESTS
    private static void testClear() {
        MyStack<Integer> stack = new MyStack<>();

        stack.push(10);
        stack.push(20);
        stack.push(30);

        stack.clear();

        check("Clear resets size", stack.size() == 0);
        check("Clear makes stack empty", stack.empty());

        stack.push(100);

        check("Push works after clear", stack.peek() == 100);
    }

    // 10. DYNAMIC GROWTH TESTS
    private static void testDynamicGrowth() {
        MyStack<Integer> stack = new MyStack<>();

        for (int i = 1; i <= 1000; i++) {
            stack.push(i);
        }

        check("Push 1000 elements", stack.size() == 1000);
        check("Top after growth", stack.peek() == 1000);
        check("Search after growth", stack.search(1) == 1000);

        boolean correct = true;

        for (int i = 1000; i >= 1; i--) {
            if (stack.pop() != i) {
                correct = false;
                break;
            }
        }

        check("Pop 1000 elements in LIFO order", correct);
        check("Empty after 1000 pops", stack.empty());
    }

    // 11. LIFO TEST
    private static void testLIFO() {
        MyStack<String> stack = new MyStack<>();

        stack.push("First");
        stack.push("Second");
        stack.push("Third");

        check("LIFO first", stack.pop().equals("Third"));
        check("LIFO second", stack.pop().equals("Second"));
        check("LIFO third", stack.pop().equals("First"));
    }

    // 12. MIXED OPERATIONS
    private static void testMixedOperations() {
        MyStack<Integer> stack = new MyStack<>();

        stack.push(10);
        stack.push(20);
        stack.pop();
        stack.push(30);
        stack.push(40);

        check("Mixed operations size", stack.size() == 3);
        check("Mixed operations top", stack.peek() == 40);
        check("Mixed operations search", stack.search(10) == 3);
    }

    // 13. GENERIC TYPE TESTS
    private static void testGenerics() {

        MyStack<String> names = new MyStack<>();

        names.push("Harish");
        names.push("Java");

        check("String generic", names.peek().equals("Java"));

        MyStack<Double> decimals = new MyStack<>();

        decimals.push(10.5);
        decimals.push(20.5);

        check("Double generic", decimals.peek() == 20.5);

        MyStack<Boolean> flags = new MyStack<>();

        flags.push(true);
        flags.push(false);

        check("Boolean generic", !flags.peek());
    }

    // 14. EXCEPTION TESTS
    private static void testExceptions() {
        MyStack<Integer> stack = new MyStack<>();

        boolean popException = false;
        boolean peekException = false;

        try {
            stack.pop();
        } catch (RuntimeException e) {
            popException = true;
        }

        try {
            stack.peek();
        } catch (RuntimeException e) {
            peekException = true;
        }

        check("Pop on empty stack throws exception", popException);
        check("Peek on empty stack throws exception", peekException);
    }
}
