import java.math.BigInteger;

class Rsa
{
    int p, q, e, n, d, phi;

    static int gcd(int a, int m)
    {
        int t;

        while (m != 0) {
            t = a;
            a = m;
            m = t % m;
        }

        return a;
    }

    static int modinv(int a, int m)
    {
        int r = m, t;
        int x = 0, y = 1;

        while (r != 0) {
            t = x;
            x = y - (a / r) * x;
            y = t;

            t = r;
            r = a % r;
            a = t;
        }

        if (y < 0) {
            y += m;
        }

        return y;
    }

    Rsa(int p, int q, int e)
    {
        assert(p != q);

        int phi = (p-1)*(q-1);

        assert(1 < e && e < phi);
        assert(gcd(e, phi) == 1);

        int n = p*q;
        assert(n <= 46340); /* sqrt(0x7fffffff) */
        int d = modinv(e, phi);
        assert(BigInteger.valueOf(e).modInverse(BigInteger.valueOf(phi)).intValue() == d);

        this.p = p;
        this.q = q;
        this.n = n;
        this.e = e;
        this.d = d;
        this.phi = phi;
    }

    void print()
    {
        System.out.printf("p    = %12d\n", p);
        System.out.printf("q    = %12d\n", q);
        System.out.printf("n    = %12d\n", n);
        System.out.printf("φ(n) = %12d\n", phi);
        System.out.printf("e    = %12d\n", e);
        System.out.printf("d    = %12d\n", d);
    }

    /* pow(a, e) mod m */
    static int modpow(int a, int e, int m)
    {
        int r = 1 % m;
        a = a % m;
        while (e > 0) {
            if (e % 2 == 1)
                r = (r * a) % m;
            a = (a * a) % m;
            e = e/2;
        }
        return r;
    }

    int decrypt(int val)
    {
        int r = modpow(val, d, n);
        assert(BigInteger.valueOf(val).modPow(BigInteger.valueOf(d), BigInteger.valueOf(n)).intValue() == r);
        return r;
    }

    int encrypt(int val)
    {
        int r = modpow(val, e, n);
        assert(BigInteger.valueOf(val).modPow(BigInteger.valueOf(e), BigInteger.valueOf(n)).intValue() == r);
        return r;
    }

    static int trialDivision(int n)
    {
        int i = 2;
        int k = (int)Math.ceil(Math.sqrt(n));

        while(i <= k) {
            if(n % i == 0)
                return i;
            i += 1;
        }

        throw new RuntimeException("n is not a prime");
    }

    public static void main(String[] args)
        throws Exception
    {
        int p = 157;
        int q = 163;
        int e = 7;
        int n = 0;
        boolean decrypt = false;
        boolean force = false;

        int optind = 0;
        while (optind < args.length) {
            String arg = args[optind];
            if (arg.charAt(0) != '-')
                break;
            ++optind;
            char opt = arg.charAt(1);
            switch (opt) {
            case 'p':
                p = Integer.parseInt(args[optind++]);
                break;
            case 'q':
                p = Integer.parseInt(args[optind++]);
                break;
            case 'e':
                e = Integer.parseInt(args[optind++]);
                break;
            case 'd':
                decrypt = true;
                break;
            case 'n':
                force = true;
                decrypt = true;
                n = Integer.parseInt(args[optind++]);
                break;
            default:
                System.err.println("unknown option "+arg);
                System.exit(1);
            }
        }

        if (force) {
            p = trialDivision(n);
            q = n / p;
        }

        Rsa rsa = new Rsa(p, q, e);
        rsa.print();

        if (optind < args.length) {
            String text = args[optind];
            int num = Integer.parseInt(text);
            if (decrypt) {
                num = rsa.decrypt(num);
            } else {
                num = rsa.encrypt(num);
            }
            System.out.println(num);
        }
    }
}
