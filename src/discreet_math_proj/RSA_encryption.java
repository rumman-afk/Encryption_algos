package discreet_math_proj;

import java.math.BigInteger;
import java.util.Random;
import java.util.Scanner;

public class RSA_encryption {
    Random rand = new Random();
    BigInteger prime_int1, prime_int2;

    public BigInteger getPrime1() {
        return prime_int1;
    }

    public BigInteger getPrime2() {
        return prime_int2;
    }

    public void generatePrime() {
        // Generate two distinct prime numbers and assign them to the class variables
        prime_int1 = BigInteger.probablePrime(512, rand);
        do {
            prime_int2 = BigInteger.probablePrime(512, rand);
        } while (prime_int1.equals(prime_int2)); // Ensure they are distinct
    }

    public BigInteger generateN() {
        return prime_int1.multiply(prime_int2); // n = p * q
    }

    public BigInteger eulerTotient() {
        // phi = (p - 1) * (q - 1)
        return prime_int1.subtract(BigInteger.ONE).multiply(prime_int2.subtract(BigInteger.ONE));
    }

    public BigInteger publicKey() {
        BigInteger phi = eulerTotient();
        BigInteger e = BigInteger.valueOf(65537); // Commonly used public exponent
        if (e.gcd(phi).equals(BigInteger.ONE)) {
            return e;
        }
        throw new IllegalArgumentException("Public key is not coprime with phi.");
    }

    public BigInteger privateKey() {
        BigInteger phi = eulerTotient();
        BigInteger e = publicKey();
        // Calculate the modular multiplicative inverse of e mod phi
        return e.modInverse(phi);
    }

    public String encrypt(String password) {
        BigInteger n = generateN();
        BigInteger e = publicKey();
        StringBuilder encryptedPassword = new StringBuilder();

        for (int i = 0; i < password.length(); i++) {
            BigInteger charCode = BigInteger.valueOf(password.charAt(i));
            BigInteger encryptedChar = charCode.modPow(e, n);
            encryptedPassword.append(encryptedChar).append(" ");
        }
        return encryptedPassword.toString().trim();
    }

    public String decrypt(String encryptedPassword) {
        BigInteger n = generateN();
        BigInteger d = privateKey();
        StringBuilder decryptedPassword = new StringBuilder();
        String[] s = encryptedPassword.split(" ");

        for (String codeStr : s) {
            BigInteger code = new BigInteger(codeStr);
            BigInteger decryptedChar = code.modPow(d, n);
            // Ensure decrypted character stays within ASCII range
            decryptedPassword.append((char) decryptedChar.intValue());
        }

        return decryptedPassword.toString();
    }

    public static void main(String[] args) {
        RSA_encryption rsa = new RSA_encryption();
        rsa.generatePrime();

        System.out.println("Prime 1: " + rsa.getPrime1());
        System.out.println("Prime 2: " + rsa.getPrime2());

        BigInteger n = rsa.generateN();
        BigInteger e = rsa.publicKey();
        BigInteger d = rsa.privateKey();

        System.out.println("Public key: (" + e + ", " + n + ")");
        System.out.println("Private key: " + d + " " + n);
        System.out.print("Please enter the string to encrypt: ");

        try (Scanner input = new Scanner(System.in)) {
            String password = input.nextLine();
            String encrypted = rsa.encrypt(password);
            System.out.println("The encrypted password: " + encrypted);
            String decrypted = rsa.decrypt(encrypted);
            System.out.println("The decrypted password: " + decrypted);
        }
    }
}
