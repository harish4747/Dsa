
package dsa.arraylist;

import java.util.Objects;

public class Main {

    public static void main(String[] args) {

        IO.println("Hello World");
        DynamicArray<Integer> list = new DynamicArray<>(3);

        // 1. Add elements
        test("Add elements",
                list.add(10) &&
                        list.add(20) &&
                        list.add(30));

        // 2. Automatic growth
        list.add(40);
        test("Automatic growth",
                list.size() == 4 &&
                        list.get(3) == 40);

        // 3. Insert at beginning
        list.add(0, 99);
        test("Insert at beginning",
                list.get(0) == 99);

        // 4. Insert in middle
        list.add(2, 55);
        test("Insert in middle",
                list.get(2) == 55);

        // 5. Insert at end
        list.add(list.size(), 100);
        test("Insert at end",
                list.get(list.size() - 1) == 100);

        // 6. Get
        test("Get element",
                list.get(1) == 10);

        // 7. Set
        Integer oldValue = list.set(1, 200);
        test("Set element",
                oldValue == 10 && list.get(1) == 200);

        // 8. Index-based removal
        Integer removed = list.remove(1);
        test("Remove by index",
                removed == 200 && list.get(1) == 55);

        // 9. Contains
        test("Contains existing element",
                list.contains(55));

        test("Contains missing element",
                !list.contains(999));

        // 10. IndexOf
        test("IndexOf",
                list.indexOf(55) == 1);

        // 11. LastIndexOf
        list.add(55);
        test("LastIndexOf",
                list.lastIndexOf(55) == 5);

        // 12. Remove by value
        test("Remove by value",
                list.remove(Integer.valueOf(55)) &&
                        list.indexOf(55) == 5);

        // 13. Size
        test("Size",
                list.size() == 5);

        // 14. IsEmpty
        test("IsEmpty - non-empty",
                !list.isEmpty());

        // 15. Clear
        list.clear();
        test("Clear",
                list.size() == 0 && list.isEmpty());

        // 16. Add after clear
        list.add(500);
        test("Add after clear",
                list.get(0) == 500);

        // 17. Empty constructor
        DynamicArray<Integer> zeroCapacity =
                new DynamicArray<>(0);

        zeroCapacity.add(10);
        test("Zero capacity growth",
                zeroCapacity.get(0) == 10);

        // 18. Duplicate values
        DynamicArray<Integer> duplicates =
                new DynamicArray<>();

        duplicates.add(10);
        duplicates.add(20);
        duplicates.add(10);
        duplicates.add(10);

        test("Duplicate indexOf",
                duplicates.indexOf(10) == 0);

        test("Duplicate lastIndexOf",
                duplicates.lastIndexOf(10) == 3);

        // 19. Null values
        DynamicArray<String> strings =
                new DynamicArray<>();

        strings.add("Java");
        strings.add(null);
        strings.add("Python");

        test("Null support",
                strings.contains(null));

        test("Remove null",
                strings.remove(null) &&
                        !strings.contains(null));

        // 20. String equality
        strings.add(new String("Java"));

        test("Object equality",
                strings.contains(new String("Java")));

        // 21. Index out of bounds
        testException("Negative index",
                () -> list.get(-1));

        testException("Index equal to size",
                () -> list.get(list.size()));

        testException("Invalid insertion index",
                () -> list.add(list.size() + 1, 10));

        // 22. Negative capacity
        testException("Negative initial capacity",
                () -> new DynamicArray<Integer>(-5));

        System.out.println("\nAll tests completed!");
        System.out.println("Final list: " + list);
    }

    static void test(String name, boolean condition) {
        System.out.println(
                (condition ? "PASS: " : "FAIL: ") + name
        );
    }

    static void testException(String name, Runnable action) {
        try {
            action.run();
            test(name, false);
        } catch (IndexOutOfBoundsException |
                 IllegalArgumentException e) {
            test(name, true);
        }
    }
}
