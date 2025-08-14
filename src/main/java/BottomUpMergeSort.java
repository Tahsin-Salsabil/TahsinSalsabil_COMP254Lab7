import java.util.ArrayList;
import java.util.List;

public final class BottomUpMergeSort {
    private BottomUpMergeSort() { }

    private static <E extends Comparable<? super E>>
    LinkedQueue<E> merge(LinkedQueue<E> a, LinkedQueue<E> b) {
        LinkedQueue<E> out = new LinkedQueue<>();
        while (!a.isEmpty() && !b.isEmpty()) {
            if (a.first().compareTo(b.first()) <= 0) {
                out.enqueue(a.dequeue());
            } else {
                out.enqueue(b.dequeue());
            }
        }
        while (!a.isEmpty()) out.enqueue(a.dequeue());
        while (!b.isEmpty()) out.enqueue(b.dequeue());
        return out;
    }

    public static <E extends Comparable<? super E>>
    List<E> sort(List<E> input) {
        LinkedQueue<LinkedQueue<E>> qq = new LinkedQueue<>();
        for (E x : input) {
            LinkedQueue<E> single = new LinkedQueue<>();
            single.enqueue(x);
            qq.enqueue(single);
        }
        if (qq.isEmpty()) return new ArrayList<E>();

        while (qq.size() > 1) {
            LinkedQueue<E> q1 = qq.dequeue();
            LinkedQueue<E> q2 = qq.dequeue();
            LinkedQueue<E> merged = merge(q1, q2);
            qq.enqueue(merged);
        }
        LinkedQueue<E> sorted = qq.dequeue();
        ArrayList<E> out = new ArrayList<E>(sorted.size());
        while (!sorted.isEmpty()) out.add(sorted.dequeue());
        return out;
    }
}
