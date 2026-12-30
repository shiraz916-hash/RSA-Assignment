public class RSA {

    private int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    public int checkPublicKey(int p, int q, int e) {
        int phi = (p - 1) * (q - 1);

        if (e > 1 && e < phi && gcd(e, phi) == 1) {
            return 1;
        }

        return 0;
    }
    public int calculatePrivateKey(int p, int q, int e) {
    int phi = (p - 1) * (q - 1);

    if (checkPublicKey(p, q, e) == 0) {
        return -1;
    }

    for (int d = 1; d < phi; d++) {
        if (((long) e * d) % phi == 1) {
            return d;
        }
    }

    return -1;
}
public int encryptMessage(int m, int k, int n) {
    long result = 1;

    for (int i = 0; i < k; i++) {
        result = (result * m) % n;
    }

    return (int) result;
}
public int decryptMessage(int c, int k, int n) {
    return encryptMessage(c, k, n);
}
public int createSignature(int m, int k, int n, int s) {
    int hash = m % s;
    return encryptMessage(hash, k, n);
}
public int validateSignature(int signature, int m, int k, int n, int s) {
    int hash = m % s;
    int decryptedHash = decryptMessage(signature, k, n);

    if (hash == decryptedHash) {
        return 1;
    }

    return 0;
}
}