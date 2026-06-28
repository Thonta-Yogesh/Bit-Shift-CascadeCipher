package tech.security;

import java.util.Base64;
public class TestCipher {

    private static CascadeCipher cipher = new CascadeCipher();
    private static int testsPassed = 0;
    private static int testsFailed = 0;

    public static void main(String[] args) {
        System.out.println("=========================================");
        System.out.println("     CascadeCipher Verification Suite    ");
        System.out.println("=========================================\n");

        // Test 1: Standard Alphanumeric Data
        runTest("Standard Alphanumeric",
                "Information Security is important! 12345!@#",
                "SuperSecretKey2026");

        // Test 2: Empty String
        runTest("Empty String",
                "",
                "EmptyKeyTest");

        // Test 3: Highly Repetitive Data (AAAAA)
        runTest("Highly Repetitive Data",
                "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA",
                "ShortKey");

        // Test 4: Single Character
        runTest("Single Character",
                "X",
                "Key123");

        // Test 5: Special Characters
        runTest("Special Characters",
                "~`!@#$%^&*()_+{}|:\"<>?-=[]\\;',./",
                "ComplexKey!@#");

        System.out.println("=========================================");
        System.out.println("               TEST SUMMARY              ");
        System.out.println("=========================================");
        System.out.println("Total Passed: " + testsPassed);
        System.out.println("Total Failed: " + testsFailed);

        if (testsFailed > 0) {
            System.exit(1);
        }
    }

    private static void runTest(String testName, String plaintext, String key) {
        System.out.println("-----------------------------------------");
        System.out.println("TESTING: " + testName);
        System.out.println("Plaintext: '" + plaintext + "'");
        System.out.println("Key: '" + key + "'");

        try {
            // Encode
            byte[] cipherBytes = cipher.encrypt(plaintext.getBytes(), key.getBytes());
            String encodedCiphertext = Base64.getEncoder().encodeToString(cipherBytes);
            System.out.println("Ciphertext (Base64): " + encodedCiphertext);

            // Decode
            byte[] decryptedBytes = cipher.decrypt(cipherBytes, key.getBytes());
            String decryptedText = new String(decryptedBytes);
            System.out.println("Decrypted: '" + decryptedText + "'");

            // Evaluate
            if (plaintext.equals(decryptedText)) {
                System.out.println("RESULT: [PASS] - No data loss.");
                testsPassed++;
            } else {
                System.out.println("RESULT: [FAIL] - Data mismatch!");
                testsFailed++;
            }
        } catch (Exception e) {
            System.out.println("RESULT: [FAIL] - Exception occurred: " + e.getMessage());
            testsFailed++;
        }
        System.out.println();
    }
}
