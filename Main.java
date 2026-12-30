public class Main {
    public static void main(String[] args) {
        RSA rsa = new RSA();

        int p = 11;
        int q = 13;
        int e = 7;
        int n = p * q;
        int m = 20;
        int s = 10;

        System.out.println("Public key valid: " 
            + rsa.checkPublicKey(p, q, e));

        int d = rsa.calculatePrivateKey(p, q, e);
        System.out.println("Private key: " + d);

        int c = rsa.encryptMessage(m, e, n);
        System.out.println("Encrypted: " + c);

        System.out.println("Decrypted: " 
            + rsa.decryptMessage(c, d, n));

        int signature = rsa.createSignature(m, d, n, s);
        System.out.println("Signature: " + signature);

        System.out.println("Signature valid: " 
            + rsa.validateSignature(signature, m, e, n, s));
    }
}