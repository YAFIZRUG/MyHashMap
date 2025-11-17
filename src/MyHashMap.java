import java.util.Objects;

public class MyHashMap<K, V> implements MyMap<K, V>{

    private Node<K, V>[] buckets;
    private int size;
    private int capacity;
    private final float loadFactor;

    public MyHashMap() {
        this(4, 0.75f);
    }

    @SuppressWarnings("unchecked")
    public MyHashMap(int multiplierCapacity, float loadFactor) {
        this.capacity = multiplierCapacity * multiplierCapacity;
        this.loadFactor = loadFactor;
        this.buckets = (Node<K, V>[]) new Node[capacity];
        this.size = 0;
    }

    @Override
    public void put(K key, V value) {
        int hash = hash(key);
        int bucketIndex = getBucketIndex(hash);

        Node<K, V> current = buckets[bucketIndex];
        while (current != null) {

            if (current.hash == hash && (Objects.equals(key, current.key))) {
                current.value = value;
                return;
            }
            current = current.next;
        }

        Node<K, V> newNode = new Node<>(key, value, buckets[bucketIndex], hash);
        buckets[bucketIndex] = newNode;
        size++;

        if ((float) size / capacity > loadFactor) {
            resize();
        }
    }

    @Override
    public V get(K key) {
        int hash = hash(key);
        int bucketIndex = getBucketIndex(hash);

        Node<K, V> current = buckets[bucketIndex];
        while (current != null) {

            if (current.hash == hash && (Objects.equals(key, current.key))) {
                return current.value;
            }
            current = current.next;
        }

        return null;
    }

    @Override
    public V remove(K key) {
        int hash = hash(key);
        int bucketIndex = getBucketIndex(hash);

        Node<K, V> current = buckets[bucketIndex];
        Node<K, V> prev = null;

        while (current != null) {
            //Сравнение по хешу и ключу
            if (current.hash == hash && Objects.equals(key, current.key)) {

                if (prev == null) {
                    buckets[bucketIndex] = current.next;
                } else {
                    prev.next = current.next;
                }

                size--;
                return current.value;
            }

            prev = current;
            current = current.next;
        }

        return null;
    }

    public void display() {
        System.out.println("=== MyHashMap Content ===");
        System.out.println("Size: " + size + ", Capacity: " + capacity + ", Load Factor: " + loadFactor);
        System.out.println("--------------------------");

        for (int i = 0; i < capacity; i++) {
            Node<K, V> current = buckets[i];
            if (current != null) {
                System.out.print("Bucket[" + i + "]: ");
                while (current != null) {
                    System.out.print("[" + current.key + "=" + current.value + "]");
                    if (current.next != null) {
                        System.out.print(" → ");
                    }
                    current = current.next;
                }
                System.out.println();
            }
        }

        if (size == 0) {
            System.out.println("HashMap is empty");
        }
        System.out.println("==========================");
    }

    @SuppressWarnings("unchecked")
    private void resize() {
        int newCapacity = capacity * 2;

        Node<K, V>[] newBuckets = (Node<K, V>[]) new Node[newCapacity];

        for (int i = 0; i < capacity; i++) {
            Node<K, V> current = buckets[i];
            while (current != null) {
                Node<K, V> next = current.next;

                int newBucketIndex = current.hash & (newCapacity - 1);

                current.next = newBuckets[newBucketIndex];
                newBuckets[newBucketIndex] = current;

                current = next;
            }
        }

        this.buckets = newBuckets;
        this.capacity = newCapacity;

        System.out.println("\nResized! New capacity: " + capacity + "\n");
    }

    private int hash(K key) {
        if (key == null) {
            return 0;
        }
        int h = key.hashCode();
        return h ^ (h >>> 16);
    }

    private int getBucketIndex(int hash) {
        return hash & (capacity - 1);
    }

    private int getBucketIndex(K key) {
        return getBucketIndex(hash(key));
    }

    static class Node<K, V> {

        final K key;
        V value;
        Node<K, V> next;
        final int hash;

        public Node(K key, V value, Node<K, V> next, int hash) {

            this.key = key;
            this.value = value;
            this.next = next;
            this.hash = hash;
        }
    }
}
