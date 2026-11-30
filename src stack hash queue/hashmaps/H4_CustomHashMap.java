package hashmaps;

import java.util.*;

public class H4_CustomHashMap {
    static class MyHashMap<K, V> {
        private static class Node<K, V> {
            final K key; V value; Node<K, V> next;
            Node(K k, V v, Node<K, V> n) { key = k; value = v; next = n; }
        }

        private Node<K, V>[] table;
        private int size;
        private static final double LOAD_FACTOR = 0.75;

        @SuppressWarnings("unchecked")
        MyHashMap() { table = (Node<K, V>[]) new Node[16]; }

        private int index(K key, int length) {
            return (key == null ? 0 : key.hashCode() & 0x7fffffff) % length;
        }

        void put(K key, V value) {
            int i = index(key, table.length);
            for (Node<K, V> n = table[i]; n != null; n = n.next)
                if (Objects.equals(n.key, key)) { n.value = value; return; }   // update
            table[i] = new Node<>(key, value, table[i]);                       // insert at head
            if (++size > table.length * LOAD_FACTOR) resize();
        }

        V get(K key) {
            for (Node<K, V> n = table[index(key, table.length)]; n != null; n = n.next)
                if (Objects.equals(n.key, key)) return n.value;
            return null;
        }

        boolean remove(K key) {
            int i = index(key, table.length);
            Node<K, V> prev = null, cur = table[i];
            while (cur != null) {
                if (Objects.equals(cur.key, key)) {
                    if (prev == null) table[i] = cur.next; else prev.next = cur.next;
                    size--;
                    return true;
                }
                prev = cur; cur = cur.next;
            }
            return false;
        }

        boolean containsKey(K key) { return get(key) != null; }
        int size() { return size; }

        @SuppressWarnings("unchecked")
        private void resize() {
            Node<K, V>[] old = table;
            table = (Node<K, V>[]) new Node[old.length * 2];
            for (Node<K, V> head : old)
                for (Node<K, V> n = head; n != null; n = n.next) {
                    int i = index(n.key, table.length);
                    table[i] = new Node<>(n.key, n.value, table[i]);
                }
        }
    }

    public static void main(String[] args) {
        MyHashMap<String, Integer> m = new MyHashMap<>();
        m.put("apple", 10); m.put("banana", 20); m.put("cherry", 30);
        m.put("apple", 15);                                    // update
        System.out.println("get(apple)      = " + m.get("apple"));
        System.out.println("get(banana)     = " + m.get("banana"));
        System.out.println("get(grape)      = " + m.get("grape"));
        System.out.println("remove(banana)  = " + m.remove("banana"));
        System.out.println("get(banana)     = " + m.get("banana"));
        System.out.println("size            = " + m.size());
        for (int i = 0; i < 100; i++) m.put("k" + i, i);       // forces resizing
        System.out.println("size after 100 inserts = " + m.size() + ", get(k57) = " + m.get("k57"));
    }
}
