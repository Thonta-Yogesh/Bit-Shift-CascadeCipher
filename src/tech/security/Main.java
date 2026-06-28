package tech.security;

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        CascadeCipher cipher = new CascadeCipher();

        // Standard console header for project presentation
        System.out.println("==========================================================");
        System.out.println("||              INFORMATION SECURITY COURSE             ||");
        System.out.println("||                 END OF COURSE PROJECT                ||");
        System.out.println("||                 Student: Yogesh                      ||");
        System.out.println("==========================================================");
        System.out.println("\nInitializing CascadeCipher module...");
        System.out.println("Applying Confusion (XOR) and Diffusion (Bit-Rotation)...");

        boolean isRunning = true;

        // Simple while-loop for menu driven UI
        while (isRunning) {
            System.out.println("\n----------------------------------------------------------");
            System.out.println("[ PROJECT MENU ]");
            System.out.println("  1) Run Encryption/Decryption Demonstration");
            System.out.println("  2) Exit Application");
            System.out.print("Please enter your choice (1 or 2): ");

            String choice = input.nextLine().trim();

            if (choice.equals("1")) {
                runDemonstration(input, cipher);
            } else if (choice.equals("2")) {
                System.out.println("\nExiting academic project demonstration. Goodbye!");
                isRunning = false;
            } else {
                System.out.println("\n[ERROR] Invalid input. Please enter '1' or '2'.");
            }
        }

        input.close();
    }

    private static void runDemonstration(Scanner input, CascadeCipher cipher) {
        System.out.println("\n==========================================================");
        System.out.println("                  CIPHER DEMONSTRATION                  ");
        System.out.println("==========================================================");

        // --- STEP A: Data Collection ---
        System.out.print("==> Enter the plaintext message: ");
        String message = input.nextLine();

        System.out.print("==> Enter the secret key       : ");
        String secretKey = input.nextLine();
        while (secretKey.isEmpty()) {
            System.out.println("[!] Error: Secret key cannot be empty.");
            System.out.print("==> Enter the secret key       : ");
            secretKey = input.nextLine();
        }

        // --- STEP B: Encryption Phase ---
        System.out.println("\n[*] Executing Encryption Algorithm...");
        byte[] encryptedBytes = cipher.encrypt(message.getBytes(), secretKey.getBytes());

        // Convert the raw bytes to Hexadecimal so it can be cleanly printed on screen
        String hexOutput = bytesToHex(encryptedBytes);
        System.out.println("    [+] Ciphertext Sequence (HEXADECIMAL):");
        System.out.println("    " + hexOutput);

        // --- STEP C: Pause for Presentation ---
        System.out.println("\n----------------------------------------------------------");
        System.out.print("Press [ENTER] to verify correct decryption of the ciphertext...");
        input.nextLine(); // Pause execution until user hits Enter

        // --- STEP D: Decryption Phase ---
        System.out.println("\n[*] Executing Decryption Algorithm...");
        byte[] decryptedBytes = cipher.decrypt(encryptedBytes, secretKey.getBytes());
        String recoveredMessage = new String(decryptedBytes);

        System.out.println("    [+] Recovered Plaintext:");
        System.out.println("    " + recoveredMessage);

        // --- STEP E: Result Verification ---
        System.out.println("\n[*] Integrity Check:");
        if (message.equals(recoveredMessage)) {
            System.out.println("    [STATUS] PASS. The original message is perfectly recovered.");
            System.out.println("    [STATUS] Zero data loss during bit-shifting operations.");
        } else {
            System.out.println("    [STATUS] FAIL. Output mismatch.");
        }
        System.out.println("==========================================================");
    }

    private static String bytesToHex(byte[] bytes) {
        if (bytes == null || bytes.length == 0)
            return "[EMPTY]";
        StringBuilder builder = new StringBuilder();
        for (byte b : bytes) {
            builder.append(String.format("%02X ", b));
        }
        return builder.toString().trim();
    }
}
