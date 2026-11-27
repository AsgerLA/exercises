import java.util.function.Consumer;

class Data implements Comparable<Data>
{
    int k;
    int v;
    Data(int key, int val)
    {
        k = key;
        v = val;
    }
    @Override
    public int compareTo(Data o)
    {
        return k - o.k;
    }

    @Override
    public String toString()
    {
        return k+":"+v;
    }
}

public class Sort
{
    /* O(n^2) */
    static void bubble(Data[] a)
    {
        boolean swp;
        int i, j;
        Data tmp;
        for (i = 0; i < a.length-1; ++i) {
            swp = false;
            for (j = 0; j < a.length-1-i; ++j) {
                if (a[j+1].compareTo(a[j]) < 0) {
                    tmp = a[j];
                    a[j] = a[j+1];
                    a[j+1] = tmp;
                    swp = true;
                }
            }
            if (!swp) break;
        }
    }

    /* Merge sort: O(n log n)
     *
     *    d b c a
     *    /     \
     *   d b    c a
     *    X      X
     *   b d    a c
     *     \    /
     *     a b c d
     */
    static void merge(Data[] in)
    {
        int i = 0;
        int l = 0;
        int r = 0;
        int half;

        half = in.length/2;
        if (half >= 1) {
            Data[] left  = new Data[half];
            Data[] right = new Data[in.length-half];
            System.arraycopy(in, 0,    left,  0, left.length);
            System.arraycopy(in, half, right, 0, right.length);

            merge(left);
            merge(right);

            while (l < left.length && r < right.length) {
                if (left[l].compareTo(right[r]) <= 0) {
                    in[i++] = left[l++];
                } else {
                    in[i++] = right[r++];
                }
            }
            while(l < left.length) {
                in[i++] = left[l++];
            }
            while(r < right.length) {
                in[i++] = right[r++];
            }
        }
    }

    /* O(n log n) */
    static void qsort(Data[] a, int beg, int end)
    {
        int pivot;
        int i, j;
        Data tmp;

        if (beg < end) {
            pivot = end;
            i = beg-1;
            for (j = beg; j <= end; ++j) {
                if (a[j].compareTo(a[pivot]) <= 0) {
                    ++i;
                    tmp = a[i];
                    a[i] = a[j];
                    a[j] = tmp;
                }
            }
            pivot = i;

            qsort(a, beg, pivot-1);
            qsort(a, pivot, end);
        }
    }
    static void qsort(Data[] a)
    {
        qsort(a, 0, a.length-1);
    }

    /* O(n log n) */
    static void heap(Data[] a)
    {
        Data tmp;
        int beg = a.length/2;
        int end = a.length;
        int root, child;

        while (end > 1) {
            if (beg > 0) {
                /* build heap in O(n) */
                --beg;
            } else {
                /* sift down in O(log n)*/
                --end;
                /* swap a[0] a[end] */
                tmp = a[0];
                a[0] = a[end];
                a[end] = tmp;
            }

            /* left child  = 2*i+1
             * right child = 2*i+2
             */
            root = beg;
            while ((child = 2*root+1) < end) {
                if (child+1 < end && a[child].compareTo(a[child+1]) < 0) {
                    child += 1;
                }
                if (a[root].compareTo(a[child]) < 0) {
                    /* swap a[root] a[child] */
                    tmp = a[root];
                    a[root] = a[child];
                    a[child] = tmp;
                    root = child;
                } else {
                    break;
                }
            }
        }
    }

    static void sort(String name, Data[] in, Consumer<Data[]> op)
    {
        Data[] arr = new Data[in.length];
        System.arraycopy(in, 0, arr, 0, arr.length);
        op.accept(arr);
        Data pred = arr[0];
        System.out.printf("%-8s:", name);
        for (Data e : arr) {
            System.out.print(" "+e);
            if (pred.compareTo(e) <= 0)
                pred = e;
            else
                throw new RuntimeException("Not sorted");
        }
        System.out.println();
    }

    public static void main(String[] args)
    {
        if (args.length == 0) {
            System.err.println("no input data");
            System.exit(1);
        }
        Data[] src = new Data[args.length];
        for (int i = 0; i < args.length; ++i)
            src[i] = new Data(Integer.parseInt(args[i]), i);

        sort("bubble", src, Sort::bubble);
        sort("merge",  src, Sort::merge);
        sort("qsort",  src, Sort::qsort);
        sort("heap",   src, Sort::heap);
    }
}
