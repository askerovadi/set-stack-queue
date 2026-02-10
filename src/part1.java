import java.util.*;
//practic 1-10
public class part1 {
    public static void main(String[] args) {

        // 1. Unique Integers
        System.out.println("1. Unique Integers:");
        List<Integer> numbers = Arrays.asList(1, 2, 2, 3, 4, 4, 4, 5);
        HashSet<Integer> uniqueNumbers = new HashSet<>(numbers);
        System.out.println(uniqueNumbers);
        System.out.println();

        // 2. Check Membership
        System.out.println("2. Check Membership:");
        HashSet<String> allowedUsers = new HashSet<>();
        allowedUsers.add("Aida");
        allowedUsers.add("Diana");
        allowedUsers.add("Madina");

        System.out.println(isAllowed("Diana", allowedUsers));
        System.out.println(isAllowed("Emir", allowedUsers));
        System.out.println();

        // 3. Set Size & Emptiness
        System.out.println("3. Set Size & Emptiness:");
        HashSet<Integer> setSizeTest = new HashSet<>();
        setSizeTest.add(10);
        setSizeTest.add(20);
        setSizeTest.add(30);
        System.out.println("Size: " + setSizeTest.size());
        setSizeTest.clear();
        System.out.println("Is empty: " + setSizeTest.isEmpty());
        System.out.println();

        // 4. Remove Elements
        System.out.println("4. Remove Elements:");
        HashSet<String> names = new HashSet<>();
        names.add("Emir");
        names.add("Elida");
        names.add("Erlan");
        names.add("Diana");
        names.add("Aida");

        boolean removed = names.remove("Diana");
        System.out.println("Removed successfully: " + removed);
        System.out.println("Resulting set: " + names);
        System.out.println();

        // 5. Bulk Add (addAll)
        System.out.println("5. Bulk Add:");
        HashSet<Integer> set1 = new HashSet<>(Arrays.asList(7, 2, 8));
        HashSet<Integer> set2 = new HashSet<>(Arrays.asList(3, 9, 5));
        set1.addAll(set2);
        System.out.println(set1);
        System.out.println();

        // 6. Bulk Remove (removeAll)
        System.out.println("6. Bulk Remove:");
        HashSet<Integer> setA = new HashSet<>(Arrays.asList(1, 2, 3, 4));
        HashSet<Integer> setB = new HashSet<>(Arrays.asList(3, 4, 5));
        setA.removeAll(setB);
        System.out.println(setA);
        System.out.println();

        // 7. Retain Common (retainAll)
        System.out.println("7. Retain Common:");
        HashSet<Integer> setX = new HashSet<>(Arrays.asList(1, 2, 3, 4));
        HashSet<Integer> setY = new HashSet<>(Arrays.asList(3, 4, 5));
        setX.retainAll(setY);
        System.out.println(setX);
        System.out.println();

        // 8. Contains All
        System.out.println("8. Contains All:");
        if (set2.containsAll(setY)) {
            System.out.println("set2 contains all elements of setY");
        } else {
            System.out.println("set2 does NOT contain all elements of setY");
        }
        System.out.println();

        // 9. Deduplicate Words
        System.out.println("9. Deduplicate Words:");
        String sentence = "my name is Askerova Diana";
        String[] words = sentence.split(" ");
        HashSet<String> uniqueWords = new HashSet<>(Arrays.asList(words));
        System.out.println(uniqueWords);
        System.out.println();

        // 10. Case-Insensitive Unique Words
        System.out.println("10. Case-Insensitive Unique Words:");
        String[] mixedCaseWords = {"Diana", "diana", "DIANA", "askerova"};
        HashSet<String> normalizedSet = new HashSet<>();
        for (String word : mixedCaseWords) {
            normalizedSet.add(word.toLowerCase());
        }
        System.out.println(normalizedSet);
    }

    public static boolean isAllowed(String name, HashSet<String> allowedUsers) {
        return allowedUsers.contains(name);
    }
}
