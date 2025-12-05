import java.io.*;
import java.util.*;
public class encrypt {
    static Scanner sc = new Scanner(System.in);
    // ===== BEAUTIFUL HEADER =====
    public static void header() {
        System.out.println("\n====================================================");
        System.out.println("        🔐 FILE ENCRYPTION & DECRYPTION TOOL");
        System.out.println("====================================================");
        System.out.println("               Developed by: Your Name");
        System.out.println("====================================================\n");
    }
    // ===== Stylish Loading Effect =====
    public static void loading(String msg) {
        System.out.print(msg);
        for (int i = 0; i < 5; i++) {
            System.out.print(".");
            try { Thread.sleep(200); } 
            catch (Exception e) {}
        }
        System.out.println();
    }
    // ===== Caesar Cipher Encryption =====
    public static String caesarEncrypt(String text, int shift) {
        StringBuilder result = new StringBuilder();
        for (char c : text.toCharArray()) {
            if (Character.isLetter(c)) {
                char base = Character.isLowerCase(c) ? 'a' : 'A';
                result.append((char) ((c - base + shift) % 26 + base));
            } else {
                result.append(c);
            }
        }
        return result.toString();
    }
    // ===== Caesar Cipher Decryption =====
    public static String caesarDecrypt(String text, int shift) {
        return caesarEncrypt(text, 26 - shift);
    }
    // ===== XOR Cipher (Encrypt/Decrypt) =====
    public static String xorCipher(String text, char key) {
        StringBuilder result = new StringBuilder();
        for (char c : text.toCharArray()) {
            result.append((char) (c ^ key));
        }
        return result.toString();
    }
    // ===== Read File =====
    public static String readFile(String filename) throws Exception {
        return new String(java.nio.file.Files.readAllBytes(java.nio.file.Paths.get(filename)));
    }
    // ===== Write File =====
    public static void writeFile(String filename, String data) throws Exception {
        FileWriter fw = new FileWriter(filename);
        fw.write(data);
        fw.close();
    }
    // ===== Display Menu (Stylish) =====
    public static void menu() {
        System.out.println("\n===================== MENU =====================");
        System.out.println("1️⃣  Encrypt Text (Manual Input)");
        System.out.println("2️⃣  Encrypt Text File");
        System.out.println("3️⃣  Decrypt Encrypted File");
        System.out.println("4️⃣  Exit Program");
        System.out.println("================================================");
        System.out.print("👉 Choose an option: ");
    }
    public static void main(String[] args) {
        header();
        while (true) {
            try {
                menu();
                int choice = sc.nextInt();
                sc.nextLine();  // clear buffer
                if (choice == 4) {
                    System.out.println("\n✨ Thank you for using the tool! Stay safe! ✨\n");
                    break;
                }
                String inputText = "";
                String encrypted = "";
                String decrypted = "";
                int shift;
                char key;
                switch (choice) {
                    // Manual Text Encryption
                    case 1:
                        System.out.print("\n📥 Enter text to encrypt: ");
                        inputText = sc.nextLine();
                        System.out.println("\nChoose Cipher Method:");
                        System.out.println("1️⃣  Caesar Cipher");
                        System.out.println("2️⃣  XOR Cipher");
                        int cipherChoice = sc.nextInt();
                        sc.nextLine();
                        loading("Encrypting");
                        if (cipherChoice == 1) {
                            System.out.print("\n🔑 Enter shift key (1-25): ");
                            shift = sc.nextInt();
                            sc.nextLine();
                            encrypted = caesarEncrypt(inputText, shift);
                            decrypted = caesarDecrypt(encrypted, shift);
                        } else if (cipherChoice == 2) {
                            System.out.print("\n🔑 Enter XOR key (single character): ");
                            key = sc.next().charAt(0);
                            encrypted = xorCipher(inputText, key);
                            decrypted = xorCipher(encrypted, key);
                        }
                        System.out.print("\n💾 Enter filename to save encrypted text: ");
                        String saveFile = sc.next();
                        writeFile(saveFile, encrypted);
                        System.out.println("\n✅ Encryption Successful!");
                        System.out.println("🔍 Original: " + inputText);
                        System.out.println("🔒 Encrypted: " + encrypted);
                        System.out.println("🔓 Decrypted (for verification): " + decrypted);
                        break;
                    // Encrypt File
                    case 2:
                        System.out.print("\n📄 Enter file name to encrypt: ");
                        String fileToEncrypt = sc.nextLine();
                        inputText = readFile(fileToEncrypt);
                        System.out.println("\nChoose Cipher Method:");
                        System.out.println("1️⃣  Caesar Cipher");
                        System.out.println("2️⃣  XOR Cipher");
                        int cipherChoice2 = sc.nextInt();
                        sc.nextLine();
                        loading("Encrypting file");
                        if (cipherChoice2 == 1) {
                            System.out.print("🔑 Enter shift key: ");
                            shift = sc.nextInt();
                            sc.nextLine();
                            encrypted = caesarEncrypt(inputText, shift);
                        } else {
                            System.out.print("🔑 Enter XOR key: ");
                            key = sc.next().charAt(0);
                            encrypted = xorCipher(inputText, key);
                        }
                        System.out.print("\n💾 Save encrypted file as: ");
                        String outFile = sc.nextLine();
                        writeFile(outFile, encrypted);
                        System.out.println("\n📁 File Encrypted Successfully!");
                        break;
                    // Decrypt File
                    case 3:
                        System.out.print("\n📄 Enter encrypted file name: ");
                        String fileToDecrypt = sc.nextLine();
                        encrypted = readFile(fileToDecrypt);
                        System.out.println("\nChoose Cipher Used:");
                        System.out.println("1️⃣  Caesar Cipher");
                        System.out.println("2️⃣  XOR Cipher");
                        int cipherChoice3 = sc.nextInt();
                        sc.nextLine();
                        loading("Decrypting");
                        if (cipherChoice3 == 1) {
                            System.out.print("🔑 Enter shift used: ");
                            shift = sc.nextInt();
                            decrypted = caesarDecrypt(encrypted, shift);
                        } else {
                            System.out.print("🔑 Enter XOR key used: ");
                            key = sc.next().charAt(0);
                            decrypted = xorCipher(encrypted, key);
                        }
                        System.out.println("\n🔓 Decrypted Text:\n----------------------------------");
                        System.out.println(decrypted);
                        System.out.println("----------------------------------");
                        break;
                    default:
                        System.out.println("\n❌ Invalid choice! Please try again.");
                }
            } catch (Exception e) {
                System.out.println("\n⚠️ Error: " + e.getMessage());
            }
        }
    }
}
