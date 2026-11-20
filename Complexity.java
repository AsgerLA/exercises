import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.TreeSet;

class Entity implements Comparable<Entity>
{
    Integer id;
    Entity(Integer id) {this.id = id;}

    @Override
    public int compareTo(Entity other)
    {
        return Integer.compare(id, other.id);
    }

    @Override
    public int hashCode()
    {
        return Integer.hashCode(id);
    }

    @Override
    public boolean equals(Object other)
    {
        return id.equals(((Entity)other).id);
    }
}

public class Complexity
{
    static void get(String label, List<Integer> l, int i, int loop)
    {
        int it;
        long time1, time2, time;

        time = 0;
        for (it = 0; it < loop; ++it) {
            time1 = System.nanoTime();
            l.get(i);
            time2 = System.nanoTime();
            time += time2 - time1;
        }

        System.out.printf("%20s  : %12dns %12dns\n", label, time, time/loop);
    }

    static void add(String label, List<Integer> l, int i, int v, int loop)
    {
        int it;
        long time1, time2, time;

        time = 0;
        for (it = 0; it < loop; ++it) {
            time1 = System.nanoTime();
            l.add(i, v);
            time2 = System.nanoTime();
            time += time2 - time1;
        }

        System.out.printf("%20s  : %12dns %12dns\n", label, time, time/loop);
    }

    static void rem(String label, List<Integer> l, int i, int loop)
    {
        int it;
        long time1, time2, time;

        time = 0;
        for (it = 0; it < loop; ++it) {
            time1 = System.nanoTime();
            l.remove(i);
            time2 = System.nanoTime();
            time += time2 - time1;
        }

        System.out.printf("%20s  : %12dns %12dns\n", label, time, time/loop);
    }

    static void arrayListVsLinkedList()
    {
        int i;
        ArrayList<Integer> array = new ArrayList<>();
        LinkedList<Integer> linked = new LinkedList<>();

        System.out.println("ArrayList vs LinkedList");
        for (i = 0; i < 500_000; ++i) {
            array.add(i);
            linked.add(i);
        }

        System.out.println("Get element:");
        get("array", array, 250_000, 1000);
        get("linked", linked, 250_000, 1000);

        System.out.println("Add element:");
        add("array", array, 250_000, 99, 1000);
        add("linked", linked, 250_000, 99, 1000);

        System.out.println("Remove element:");
        rem("array", array, 250_000, 1000);
        rem("linked", linked, 250_000, 1000);

        System.out.println("Add element (front):");
        add("array", array, 0, 99, 1000);
        add("linked", linked, 0, 99, 1000);
    }

    static void contains(String label, Collection<Integer> c, Integer o, int loop)
    {
        int it;
        long time1, time2, time;

        time = 0;
        for (it = 0; it < loop; ++it) {
            time1 = System.nanoTime();
            c.contains(o);
            time2 = System.nanoTime();
            time += time2 - time1;
        }

        System.out.printf("%20s  : %12dns %12dns\n", label, time, time/loop);
    }

    static void arrayListVsHashSet()
    {
        int i;
        ArrayList<Integer> array = new ArrayList<>();
        HashSet<Integer> set = new HashSet<>();

        System.out.println("ArrayList vs HashSet");
        for (i = 0; i < 500_000; ++i) {
            array.add(i);
            set.add(i);
        }

        System.out.println("Contains front:");
        contains("array", array, 1000, 1000);
        contains("set", set, 1000, 1000);

        System.out.println("Contains back:");
        contains("array", array, 400_000, 1000);
        contains("set", set, 400_000, 1000);

        System.out.println("Contains not:");
        contains("array", array, 600_000, 1000);
        contains("set", set, 600_000, 1000);
    }

    static void comparable()
    {
        TreeSet<Entity> ts = new TreeSet<>();
        HashSet<Entity> hs = new HashSet<>();
        Entity e;
        long time1, time2;

        System.out.println("Comparable");

        time1 = System.nanoTime();
        ts.add(new Entity(0));
        ts.add(new Entity(1));
        ts.add(new Entity(2));
        time2 = System.nanoTime();
        System.out.printf("tree.add      %12d ns\n", time2-time1);

        e = new Entity(1);
        time1 = System.nanoTime();
        ts.remove(e);
        time2 = System.nanoTime();
        System.out.printf("tree.remove   %12d ns\n", time2-time1);

        e = new Entity(2);
        time1 = System.nanoTime();
        ts.contains(e);
        time2 = System.nanoTime();
        System.out.printf("tree.contains %12d ns\n", time2-time1);

        time1 = System.nanoTime();
        hs.add(new Entity(0));
        hs.add(new Entity(1));
        hs.add(new Entity(2));
        time2 = System.nanoTime();
        System.out.printf("hash.add      %12d ns\n", time2-time1);

        e = new Entity(1);
        time1 = System.nanoTime();
        hs.remove(e);
        time2 = System.nanoTime();
        System.out.printf("hash.remove   %12d ns\n", time2-time1);

        e = new Entity(2);
        time1 = System.nanoTime();
        hs.contains(e);
        time2 = System.nanoTime();
        System.out.printf("hash.contains %12d ns\n", time2-time1);
    }

    public static void main(String[] args)
    {
        arrayListVsLinkedList();
        arrayListVsHashSet();
        comparable();
    }
/*
| Struktur              | Sætte ind | Tage ud   |
|-----------------------|-----------|-----------|
| `PriorityQueue`       | O(log(n)) | O(log(n)) |
| `ArrayDeque` som kø   | O(1)      | O(1)      |
| `ArrayDeque` som stak | O(1)      | O(1)      |
*/
}
