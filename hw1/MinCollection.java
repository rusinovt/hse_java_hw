import java.util.AbstractCollection;
import java.util.Iterator;
import java.util.PriorityQueue;

public class MinCollection<T extends Comparable<T>> extends AbstractCollection<T> {
    private final PriorityQueue<T> queue = new PriorityQueue<>();

    @Override
    public boolean add(T element) {
        return queue.add(element);
    }

    @Override
    public Iterator<T> iterator() {
        return queue.iterator();
    }

    @Override
    public int size() {
        return queue.size();
    }

    public T get() {
        return queue.poll();
    }

    public static void main(String[] args) {
        MinCollection<Integer> collection = new MinCollection<>();
        collection.add(5);
        collection.add(1);
        collection.add(3);
        collection.add(1);

        while (!collection.isEmpty()) {
            System.out.println(collection.get());
        }
        System.out.println(collection.get());
    }
}
