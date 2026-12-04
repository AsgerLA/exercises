import java.util.function.Function;

class Node
{
    Node next;
}

class CycleDetection
{
    /* Time: O(n), Space: O(1) */
    static long floyd(Node head)
    {
        int taillen = 0;
        int ringlen = 0;
        Node tortoise = head;
        Node hare = head;

        while (hare != null && hare.next != null) {
            tortoise = tortoise.next;
            hare = hare.next.next;
            if (tortoise == hare) {
                /* cycle detected */

                /* find tail length */
                tortoise = head;
                while (tortoise != hare) {
                    tortoise = tortoise.next;
                    hare = hare.next;
                    ++taillen;
                }

                /* find ring length */
                ringlen = 1;
                hare = tortoise.next;
                while (tortoise != hare) {
                    hare = hare.next;
                    ++ringlen;
                }

                return (long)ringlen << 32 | taillen;
            }
        }

        return 0;
    }

    public static void main(String[] args)
    {
        /*
         *           ,---------.
         *           v         |
         * a -> b -> c -> d -> e    f
         */
        Node a = new Node();
        Node b = new Node();
        Node c = new Node();
        Node d = new Node();
        Node e = new Node();
        Node f = new Node();

        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;
        e.next = c;
        f.next = null;

        long r = floyd(a);
        int taillen = (int)r;
        int ringlen = (int)(r >> 32);
        System.out.printf("ring length : %d\ntail length : %d\n", ringlen, taillen);
    }
}
