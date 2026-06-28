package tech.security;

public class CascadeCipher {

    /**
     * Encrypts the input byte array using the provided secret key.
     * 
     * @param data The plaintext data block.
     * @param key  The symmetric secret key.
     * @return The resulting ciphertext byte array.
     */
    public byte[] encrypt(byte[] data, byte[] key) {
        if (data == null || key == null) {
            return new byte[0];
        }
        if (key.length == 0) {
            throw new IllegalArgumentException("Secret key cannot be empty.");
        }
        if (data.length == 0) {
            return new byte[0];
        }

        byte[] cipherBytes = new byte[data.length];
        for (int i = 0; i < data.length; i++) {
            byte p = data[i];
            byte k = key[i % key.length];

            // STEP 1: Substitution (Confusion)
            // XORing the plaintext byte with the key byte hides the relationship
            // between the plaintext and ciphertext.
            byte xorResult = (byte) (p ^ k);

            // STEP 2: Transposition (Diffusion)
            // To spread out the bit patterns, we perform a Left Circular Shift
            // (Bit-Rotation).
            // The amount to shift is dynamically based on the current key byte,
            // making the diffusion sequence key-dependent.
            int rotation = k % 8;
            if (rotation < 0) {
                rotation += 8; // Ensure positive shift amount
            }

            cipherBytes[i] = rotateLeft8(xorResult, rotation);
        }

        return cipherBytes;
    }

    /**
     * Decrypts the ciphertext block back into plaintext.
     * This is the exact mathematical inverse of the encryption method.
     * 
     * @param data The ciphertext array to be decrypted.
     * @param key  The symmetric secret key used during encryption.
     * @return The recovered plaintext byte array.
     */
    public byte[] decrypt(byte[] data, byte[] key) {
        if (data == null || key == null) {
            return new byte[0];
        }
        if (key.length == 0) {
            throw new IllegalArgumentException("Secret key cannot be empty.");
        }
        if (data.length == 0) {
            return new byte[0];
        }

        byte[] plainBytes = new byte[data.length];

        for (int i = 0; i < data.length; i++) {
            byte c = data[i];
            byte k = key[i % key.length];

            int rotation = k % 8;
            if (rotation < 0) {
                rotation += 8;
            }

            // REVERSE STEP 2: Reverse Transposition (Diffusion)
            // We must undo the Left Shift by performing a Right Shift.
            byte rotatedRight = rotateRight8(c, rotation);

            // REVERSE STEP 1: Reverse Substitution (Confusion)
            // XORing again with the same key recovers the plaintext (A ^ B ^ B = A).
            plainBytes[i] = (byte) (rotatedRight ^ k);
        }

        return plainBytes;
    }

    /**
     * Helper Method: 8-bit unsigned circular left shift.
     * We mask with 0xFF to prevent Java's automatic sign extension issues.
     */
    private byte rotateLeft8(byte value, int shift) {
        int v = value & 0xFF;
        shift = shift % 8;
        if (shift == 0)
            return value; // No shift needed
        return (byte) ((v << shift) | (v >>> (8 - shift)));
    }

    /**
     * Helper Method: 8-bit unsigned circular right shift.
     */
    private byte rotateRight8(byte value, int shift) {
        int v = value & 0xFF;
        shift = shift % 8;
        if (shift == 0)
            return value; // No shift needed
        return (byte) ((v >>> shift) | (v << (8 - shift)));
    }
}
