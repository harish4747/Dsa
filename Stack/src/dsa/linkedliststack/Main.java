package dsa.linkedliststack;

public class Main {
    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {

        testInitialState();
        testPush();
        testPop();
        testPeek();
        testEmpty();
        testSize();
        testSearch();
        testDuplicates();
        testNullValues();
        testClear();
        testLIFO();
        testMixedOperations();
        testGenerics();
        testLargeData();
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

    // 1. INITIAL STATE
    private static void testInitialState() {
        MyLinkedListStack<Integer> stack = new MyLinkedListStack<>();

        check("Initial size is zero", stack.size() == 0);
        check("New stack is empty", stack.empty());
    }

    // 2. PUSH
    private static void testPush() {
        MyLinkedListStack<Integer> stack = new MyLinkedListStack<>();

        check("Push 10", stack.push(10) == 10);
        check("Push 20", stack.push(20) == 20);
        check("Push 30", stack.push(30) == 30);

        check("Size after three pushes", stack.size() == 3);
    }

    // 3. POP
    private static void testPop() {
        MyLinkedListStack<Integer> stack = new MyLinkedListStack<>();

        stack.push(10);
        stack.push(20);
        stack.push(30);

        check("Pop top element", stack.pop() == 30);
        check("Size after pop", stack.size() == 2);
        check("Pop second element", stack.pop() == 20);
        check("Pop last element", stack.pop() == 10);
        check("Empty after all pops", stack.empty());
    }

    // 4. PEEK
    private static void testPeek() {
        MyLinkedListStack<Integer> stack = new MyLinkedListStack<>();

        stack.push(10);
        stack.push(20);

        check("Peek returns top", stack.peek() == 20);
        check("Peek doesn't remove element", stack.size() == 2);
        check("Peek remains unchanged", stack.peek() == 20);
    }

    // 5. EMPTY
    private static void testEmpty() {
        MyLinkedListStack<Integer> stack = new MyLinkedListStack<>();

        check("Empty initially", stack.empty());

        stack.push(10);

        check("Not empty after push", !stack.empty());

        stack.pop();

        check("Empty after pop", stack.empty());
    }

    // 6. SIZE
    private static void testSize() {
        MyLinkedListStack<Integer> stack = new MyLinkedListStack<>();

        check("Initial size", stack.size() == 0);

        stack.push(10);
        stack.push(20);
        stack.push(30);

        check("Size after pushes", stack.size() == 3);

        stack.pop();

        check("Size after pop", stack.size() == 2);
    }

    // 7. SEARCH
    private static void testSearch() {
        MyLinkedListStack<Integer> stack = new MyLinkedListStack<>();

        stack.push(10);
        stack.push(20);
        stack.push(30);

        check("Search top element", stack.search(30) == 1);
        check("Search middle element", stack.search(20) == 2);
        check("Search bottom element", stack.search(10) == 3);
        check("Search missing element", stack.search(100) == -1);
        check("Search empty stack", new MyLinkedListStack<Integer>().search(10) == -1);
    }

    // 8. DUPLICATES
    private static void testDuplicates() {
        MyLinkedListStack<Integer> stack = new MyLinkedListStack<>();

        stack.push(10);
        stack.push(20);
        stack.push(10);

        check("Find nearest duplicate", stack.search(10) == 1);

        stack.pop();

        check("Find remaining duplicate", stack.search(10) == 2);
    }

    // 9. NULL VALUES
    private static void testNullValues() {
        MyLinkedListStack<Integer> stack = new MyLinkedListStack<>();

        stack.push(10);
        stack.push(null);
        stack.push(30);

        check("Push null", stack.size() == 3);
        check("Search null", stack.search(null) == 2);
        check("Peek top", stack.peek() == 30);

        stack.pop();

        check("Pop null", stack.pop() == null);
        check("Null removed from stack", stack.search(null) == -1);
    }

    // 10. CLEAR
    private static void testClear() {
        MyLinkedListStack<Integer> stack = new MyLinkedListStack<>();

        stack.push(10);
        stack.push(20);
        stack.push(30);

        stack.clear();

        check("Clear resets size", stack.size() == 0);
        check("Clear makes empty", stack.empty());

        stack.push(100);

        check("Push after clear", stack.peek() == 100);
    }

    // 11. LIFO
    private static void testLIFO() {
        MyLinkedListStack<String> stack = new MyLinkedListStack<>();

        stack.push("First");
        stack.push("Second");
        stack.push("Third");

        check("LIFO first", stack.pop().equals("Third"));
        check("LIFO second", stack.pop().equals("Second"));
        check("LIFO third", stack.pop().equals("First"));
    }

    // 12. MIXED OPERATIONS
    private static void testMixedOperations() {
        MyLinkedListStack<Integer> stack = new MyLinkedListStack<>();

        stack.push(10);
        stack.push(20);
        stack.pop();
        stack.push(30);
        stack.push(40);

        check("Mixed size", stack.size() == 3);
        check("Mixed peek", stack.peek() == 40);
        check("Mixed search", stack.search(10) == 3);
    }

    // 13. GENERICS
    private static void testGenerics() {

        MyLinkedListStack<String> names = new MyLinkedListStack<>();

        names.push("Harish");
        names.push("Java");

        check("String generic", names.peek().equals("Java"));

        MyLinkedListStack<Double> decimals = new MyLinkedListStack<>();

        decimals.push(10.5);
        decimals.push(20.5);

        check("Double generic", decimals.peek() == 20.5);

        MyLinkedListStack<Boolean> flags = new MyLinkedListStack<>();

        flags.push(true);
        flags.push(false);

        check("Boolean generic", !flags.peek());
    }

    // 14. LARGE DATA
    private static void testLargeData() {
        MyLinkedListStack<Integer> stack = new MyLinkedListStack<>();

        for (int i = 1; i <= 10000; i++) {
            stack.push(i);
        }

        check("Push 10000 elements", stack.size() == 10000);
        check("Top after 10000 pushes", stack.peek() == 10000);
        check("Search bottom element", stack.search(1) == 10000);

        boolean correct = true;

        for (int i = 10000; i >= 1; i--) {
            if (stack.pop() != i) {
                correct = false;
                break;
            }
        }

        check("Pop 10000 in LIFO order", correct);
        check("Empty after 10000 pops", stack.empty());
    }

    // 15. EXCEPTIONS
    private static void testExceptions() {
        MyLinkedListStack<Integer> stack = new MyLinkedListStack<>();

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

        check("Pop empty stack throws exception", popException);
        check("Peek empty stack throws exception", peekException);
    }
}
