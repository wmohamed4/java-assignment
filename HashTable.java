package partd;

import java.util.*;


public class HashTable<K, V> {

    private static class Entry<K, V> {
        final K key;
        V value;
        Entry<K, V> next;
        Entry(K k, V v, Entry<K,V> next) {
            this.key = k;
            this.value = v;
            this.next = next;
        }
    }

    private Entry<K, V>[] buckets;
    private int size;
    private final int capacity;

    @SuppressWarnings("unchecked")
    public HashTable(int capacity) {
        if (capacity <= 0) throw new IllegalArgumentException("capacity must be > 0");
        this.capacity = capacity;
        this.buckets = (Entry<K, V>[]) new Entry[capacity];
        this.size = 0;
    }

    public HashTable() {
        this(10);
    }

    private int index(K key) {
        return Math.floorMod(key.hashCode(), capacity);
    }

    public int size() { return size; }

    public boolean containsKey(K key) {
        return get(key) != null;
    }

    public V get(K key) {
        int idx = index(key);
        Entry<K, V> e = buckets[idx];
        while (e != null) {
            if (Objects.equals(e.key, key)) return e.value;
            e = e.next;
        }
        return null;
    }

    public void put(K key, V value) {
        int idx = index(key);
        Entry<K, V> head = buckets[idx];
        for (Entry<K, V> e = head; e != null; e = e.next) {
            if (Objects.equals(e.key, key)) {
                e.value = value;
                return;
            }
        }
    
        buckets[idx] = new Entry<>(key, value, head);
        size++;
    }

    public V remove(K key) {
        int idx = index(key);
        Entry<K, V> e = buckets[idx];
        Entry<K, V> prev = null;
        while (e != null) {
            if (Objects.equals(e.key, key)) {
                if (prev == null) {
                    buckets[idx] = e.next;
                } else {
                    prev.next = e.next;
                }
                size--;
                return e.value;
            }
            prev = e;
            e = e.next;
        }
        return null;
    }


    public void debugPrint() {
        for (int i = 0; i < capacity; i++) {
            System.out.print(i + ": ");
            Entry<K,V> e = buckets[i];
            if (e == null) {
                System.out.println("[]");
                continue;
            }
            StringBuilder sb = new StringBuilder("[");
            while (e != null) {
                sb.append("{").append(e.key).append("=>").append(e.value).append("}");
                e = e.next;
                if (e != null) sb.append(" -> ");
            }
            sb.append("]");
            System.out.println(sb.toString());
        }
    }

    /**
     * Reflection prompt (answers):
     *
     * Q: What happens when multiple keys map to the same index?
     * A: They are stored in a linked list (chain) at that bucket index. New entries are inserted at the head.
     *
     * Q: How would resizing (rehashing) improve performance?
     * A: By increasing capacity and redistributing entries into more buckets, average chain length shrinks,
     *    improving average-case O(1) performance for get/put/remove. Rehashing recomputes indices with the new capacity.
     *
     * Q: Average vs. worst-case complexity for put() and get()?
     * A: Average: O(1) time with a low load factor (short chains). Worst-case: O(n) if many keys collide into the
     *    same bucket (a long chain), requiring linear traversal.
     */
    public static void main(String[] args) {
        HashTable<String, Integer> table = new HashTable<>(10);
        table.put("Alice", 1);
        table.put("Bob", 2);
        table.put("Eve", 5);
        table.put("Mallory", 9);
        table.put("Carol", 3);

    
        table.put("Aa", 11);
        table.put("BB", 22);

        System.out.println("size = " + table.size());
        System.out.println("get(Bob) = " + table.get("Bob"));
        System.out.println("containsKey(Eve) = " + table.containsKey("Eve"));
        System.out.println("remove(Eve) = " + table.remove("Eve"));
        System.out.println("containsKey(Eve) = " + table.containsKey("Eve"));
        System.out.println("size = " + table.size());
        System.out.println("-- debugPrint --");
        table.debugPrint();
    }
}