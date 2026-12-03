import java.util.*;

public class CollectionClassesDemo {
    public static void main(String[] args) {
        // ===================== ArrayList =====================
        System.out.println("===== ArrayList =====");
        List<String> arrayList = new ArrayList<>();
        arrayList.add("Java");
        arrayList.add("Python");
        arrayList.add("C++");
        //[Java, Python, C++]
        arrayList.add(1, "Go");                 // insert at index 1
        //[Java, "Go", Python, C++]
        System.out.println("ArrayList: " + arrayList);
        System.out.println("get(1): " + arrayList.get(1));
        System.out.println("size(): " + arrayList.size());
        System.out.println("contains(\"Java\"): " + arrayList.contains("Java"));
        System.out.println("indexOf(\"C++\"): " + arrayList.indexOf("C++"));
        arrayList.set(0, "JavaSE");             // replace element at index 0
        //[JavaSE, "Go", Python, C++]
        System.out.println("After set(0, \"JavaSE\"): " + arrayList);
        arrayList.remove("Go");                 // remove by value
        System.out.println("After remove(\"Go\"): " + arrayList);
        System.out.println("isEmpty(): " + arrayList.isEmpty());

        // ===================== LinkedList =====================
        System.out.println("\n===== LinkedList =====");
        LinkedList<String> linkedList = new LinkedList<>();
        linkedList.add("Java");
        linkedList.add("Python");
        linkedList.add("C++");
        linkedList.addFirst("Rust");
        linkedList.addLast("Kotlin");
        System.out.println("LinkedList: " + linkedList);
        System.out.println("getFirst(): " + linkedList.getFirst());
        System.out.println("getLast(): " + linkedList.getLast());
        System.out.println("removeFirst(): " + linkedList.removeFirst());
        System.out.println("removeLast(): " + linkedList.removeLast());
        System.out.println("After removals: " + linkedList);

        // ===================== HashSet vs. TreeSet =====================
        System.out.println("\n===== HashSet vs. TreeSet =====");
        Set<Integer> hashSet = new HashSet<>();
        hashSet.add(40);
        hashSet.add(10);
        hashSet.add(30);
        boolean added = hashSet.add(10);        // duplicate -> returns false
        System.out.println("add(10) again returned: " + added);
        System.out.println("HashSet (unordered, unique): " + hashSet);
        System.out.println("contains(30): " + hashSet.contains(30));
        hashSet.remove(40);
        System.out.println("After remove(40): " + hashSet + ", size = " + hashSet.size());

        TreeSet<Integer> treeSet = new TreeSet<>();
        treeSet.add(40);
        treeSet.add(10);
        treeSet.add(30);
        treeSet.add(20);
        treeSet.add(10);                        // duplicate ignored
        System.out.println("TreeSet (sorted, unique): " + treeSet);
        System.out.println("first(): " + treeSet.first() + ", last(): " + treeSet.last());
        System.out.println("headSet(30): " + treeSet.headSet(30));
        System.out.println("tailSet(30): " + treeSet.tailSet(30));

        // ===================== HashMap vs. TreeMap =====================
        System.out.println("\n===== HashMap vs. TreeMap =====");
        Map<String, Integer> hashMap = new HashMap<>();
        hashMap.put("Banana", 2);
        hashMap.put("Apple", 5);
        hashMap.put("Cherry", 1);
        hashMap.put("Apple", 7);                // same key -> value overwritten
        System.out.println("HashMap: " + hashMap);
        System.out.println("get(\"Apple\"): " + hashMap.get("Apple"));
        System.out.println("getOrDefault(\"Mango\", 0): " + hashMap.getOrDefault("Mango", 0));
        System.out.println("containsKey(\"Banana\"): " + hashMap.containsKey("Banana"));
        System.out.println("containsValue(1): " + hashMap.containsValue(1));
        hashMap.remove("Cherry");
        System.out.println("After remove(\"Cherry\"): " + hashMap);
        System.out.println("keySet(): " + hashMap.keySet());
        System.out.println("values(): " + hashMap.values());
        for (Map.Entry<String, Integer> e : hashMap.entrySet()) {
            System.out.println("  " + e.getKey() + " -> " + e.getValue());
        }

        TreeMap<String, Integer> treeMap = new TreeMap<>();
        treeMap.put("Banana", 2);
        treeMap.put("Apple", 5);
        treeMap.put("Cherry", 1);
        System.out.println("TreeMap (sorted by key): " + treeMap);
        System.out.println("firstKey(): " + treeMap.firstKey() + ", lastKey(): " + treeMap.lastKey());

        // ===================== Iteration & Safe removal =====================
        System.out.println("\n===== Iteration & Safe removal =====");
        arrayList.add("Python");
        for (String lang : arrayList) {         // for-each loop
            System.out.print(lang + " ");
        }
        System.out.println();

        Iterator<String> it = arrayList.iterator();
        while (it.hasNext()) {
            System.out.println(">>>>" + it.next());
            //if (it.next().equals("Python")) {
            //    it.remove(); // Prevents ConcurrentModificationException
            //}
        }
        System.out.println("ArrayList after Iterator removal: " + arrayList);

        // ===================== Utility: Collections =====================
        System.out.println("\n===== Collections utility =====");
        List<Integer> numbers = new ArrayList<>();
        numbers.add(5);
        numbers.add(2);
        numbers.add(9);
        numbers.add(1);
        Collections.sort(numbers);
        System.out.println("sorted: " + numbers);
        Collections.reverse(numbers);
        System.out.println("reversed: " + numbers);
        System.out.println("max: " + Collections.max(numbers) + ", min: " + Collections.min(numbers));
        numbers.clear();
        System.out.println("After clear(): " + numbers + ", isEmpty() = " + numbers.isEmpty());
    }
}
