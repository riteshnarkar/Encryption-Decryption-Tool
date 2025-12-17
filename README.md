# Encryption and Decryption Tool

A comprehensive console-based Java application that implements multiple classical cipher algorithms for educational and practical purposes.

## 📋 Table of Contents
- [Features](#features)
- [Algorithms Implemented](#algorithms-implemented)
- [Project Structure](#project-structure)
- [Prerequisites](#prerequisites)
- [Compilation and Execution](#compilation-and-execution)
- [Usage Guide](#usage-guide)
- [Algorithm Details](#algorithm-details)
- [Error Handling](#error-handling)
- [Future Enhancements](#future-enhancements)

## ✨ Features

- **Menu-driven Interface**: Easy-to-use console interface with clear navigation
- **Multiple Algorithms**: 5 different classical cipher algorithms
- **Bidirectional Operations**: Both encryption and decryption capabilities
- **Input Validation**: Robust error handling and input validation
- **Modular Design**: Clean separation of concerns with utility class
- **User-friendly Output**: Formatted output with visual indicators
- **Cross-platform Compatibility**: Works on any system with Java installed

## 🔐 Algorithms Implemented

1. **Caesar Cipher** - Shift cipher with configurable offset
2. **Vigenère Cipher** - Polyalphabetic substitution using keyword
3. **Rail Fence Cipher** - Transposition cipher with zigzag pattern
4. **Atbash Cipher** - Substitution cipher with alphabet reversal
5. **Vernam Cipher** - One-time pad using XOR operations

## 📁 Project Structure

```
EncryptionDecryptionTool/
├── EncryptionDecryptionTool.java    # Main driver class
├── EncDec.java                      # Utility class with algorithms
└── README.md                        # Project documentation
```

### Class Breakdown

#### `EncryptionDecryptionTool.java`
- Main driver class with menu-driven interface
- Handles user input and program flow
- Provides formatted output and error handling
- Methods: `main()`, `displayMainMenu()`, `performEncryption()`, `performDecryption()`

#### `EncDec.java`
- Utility class containing all cipher algorithms
- Static methods for each encryption/decryption operation
- Clean, well-documented code with proper error handling
- Methods for each algorithm: `encryptX()` and `decryptX()`

## 🔧 Prerequisites

- **Java Development Kit (JDK)** 8 or higher
- **Command Line Interface** (Terminal/Command Prompt)
- **Text Editor** or IDE (optional, for code modification)

## 💻 Compilation and Execution

### Step 1: Save the Files
1. Create a new directory for the project
2. Save `EncryptionDecryptionTool.java` as the main file
3. Save `EncDec.java` as the utility class
4. Ensure both files are in the same directory

### Step 2: Compile the Project
```bash
# Navigate to project directory
cd /path/to/your/project

# Compile all Java files
javac *.java

# Alternative: Compile individually
javac EncDec.java
javac EncryptionDecryptionTool.java
```

### Step 3: Run the Application
```bash
# Run the main class
java EncryptionDecryptionTool
```

### Troubleshooting Compilation
If you encounter compilation errors:
- Ensure JDK is properly installed: `java -version`
- Check that both files are in the same directory
- Verify there are no syntax errors in the code
- Make sure file names match the class names exactly

## 📖 Usage Guide

### Starting the Application
1. Compile and run the program as described above
2. You'll see the main menu with two options:
   - **Encrypt Message**: Convert plaintext to ciphertext
   - **Decrypt Message**: Convert ciphertext back to plaintext

### Encryption Process
1. Choose "1" for encryption
2. Select an algorithm (1-5)
3. Enter your message
4. Provide the required key (if applicable)
5. View the encrypted result

### Decryption Process
1. Choose "2" for decryption
2. Select the same algorithm used for encryption
3. Enter the encrypted message
4. Provide the same key used for encryption
5. View the decrypted result

### Key Requirements by Algorithm
- **Caesar Cipher**: Integer (0-25)
- **Vigenère Cipher**: Text keyword
- **Rail Fence Cipher**: Integer (minimum 2)
- **Atbash Cipher**: No key required
- **Vernam Cipher**: Text key (preferably same length as message)

## 🔍 Algorithm Details

### Caesar Cipher
- **Type**: Substitution Cipher
- **Method**: Shifts each letter by a fixed number of positions
- **Key**: Integer shift value (0-25)
- **Security**: Very weak, easily broken by frequency analysis

### Vigenère Cipher
- **Type**: Polyalphabetic Substitution
- **Method**: Uses keyword to determine shift for each letter
- **Key**: Text keyword (repeats if shorter than message)
- **Security**: More secure than Caesar, but vulnerable to statistical analysis

### Rail Fence Cipher
- **Type**: Transposition Cipher
- **Method**: Writes message in zigzag pattern across multiple rails
- **Key**: Number of rails
- **Security**: Weak for short messages, moderate for longer texts

### Atbash Cipher
- **Type**: Substitution Cipher
- **Method**: Maps each letter to its reverse position (A→Z, B→Y, etc.)
- **Key**: None (fixed substitution)
- **Security**: Very weak, historically significant

### Vernam Cipher
- **Type**: Stream Cipher (One-time pad)
- **Method**: XOR operation between message and key
- **Key**: Binary key (ideally same length as message)
- **Security**: Theoretically unbreakable if key is truly random and used only once

## ⚠️ Error Handling

The application includes comprehensive error handling for:

- **Invalid Menu Choices**: Prompts user to enter valid options
- **Empty Inputs**: Prevents processing of empty messages or keys
- **Invalid Numeric Inputs**: Handles non-numeric input for integer keys
- **Invalid Key Ranges**: Ensures keys are within acceptable ranges
- **Runtime Exceptions**: Catches and handles unexpected errors gracefully

## 🚀 Future Enhancements

Potential improvements for future versions:

1. **Additional Algorithms**: RSA, AES, DES implementation
2. **File I/O Support**: Encrypt/decrypt files directly
3. **GUI Interface**: Swing or JavaFX graphical interface
4. **Key Generation**: Automatic random key generation
5. **Batch Processing**: Process multiple messages at once
6. **Configuration File**: Save user preferences
7. **Logging System**: Keep track of operations performed
8. **Network Support**: Client-server encryption/decryption

## 🎯 Learning Objectives

This project demonstrates:
- **Object-Oriented Programming**: Classes, methods, and encapsulation
- **Algorithm Implementation**: Classical cryptography algorithms
- **User Interface Design**: Console-based menu systems
- **Error Handling**: Input validation and exception management
- **Code Organization**: Modular design and separation of concerns
- **Documentation**: Comprehensive code comments and README

## 📝 License

This project is created for educational purposes. Feel free to use, modify, and distribute as needed for learning and teaching cryptography concepts.

## 🤝 Contributing

Contributions are welcome! Areas for contribution:
- Bug fixes and improvements
- Additional cipher algorithms
- Enhanced user interface
- Performance optimizations
- Documentation improvements

---

**Note**: This tool implements classical ciphers for educational purposes. These algorithms are not suitable for protecting sensitive data in real-world applications. For actual security needs, use modern cryptographic libraries and algorithms.