# Bit-Shift CascadeCipher

A Symmetric-Key Cryptography Implementation using Confusion and Diffusion at the bit-level. This project was developed as an Information Security End of Course Project.

## About the Project
This project demonstrates a custom encryption and decryption engine, utilizing a combination of substitution (confusion) and transposition (diffusion) to secure data. It encrypts a given plaintext message with a provided secret key and is capable of fully decrypting the ciphertext without any data loss.

### Cryptographic Techniques Used
- **Confusion (Substitution):** Accomplished by XORing plaintext bytes with the secret key bytes, concealing the relationship between the plaintext and the ciphertext.
- **Diffusion (Transposition):** Accomplished by performing a Left Circular Shift (Bit-Rotation) on the bytes, where the shift amount is determined dynamically by the secret key.

## Project Structure
- `tech.security.CascadeCipher`: Core engine that performs the mathematical encryption and decryption algorithm.
- `tech.security.Main`: A menu-driven command line interface to run a live demonstration of the cipher.
- `tech.security.TestCipher`: A verification suite that tests the integrity of the algorithm against various edge cases (empty strings, repetitive data, special characters).

## How to Run

1. **Compile the Java files:**
   Open your terminal/command prompt, navigate to the root of the project (where the `src` folder is), and run:
   ```bash
   javac src/tech/security/*.java
   ```

2. **Run the Interactive Demonstration:**
   ```bash
   java -cp src tech.security.Main
   ```
   Follow the on-screen prompts to encrypt and decrypt a message.

3. **Run the Verification Test Suite:**
   ```bash
   java -cp src tech.security.TestCipher
   ```
   This will run internal tests to verify the cipher is working flawlessly and without data loss.
