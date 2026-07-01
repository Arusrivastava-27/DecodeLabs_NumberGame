# 🛠️ DecodeLabs Number Game - Build Guide

Welcome to the build guide for the **DecodeLabs Number Game** project.

This document explains how to compile, run, debug, and troubleshoot the project.

---

# 📋 Prerequisites

Before running the project, ensure you have:

| Requirement | Version |
|-------------|---------|
| Java Development Kit (JDK) | 11 or higher |
| Visual Studio Code | Latest |
| Java Extension Pack | Recommended |

---

# ✅ Verify Java Installation

Open Command Prompt or Terminal and run:

```bash
java -version
javac -version
```

If both commands display version information, Java is installed correctly.

---

# 📁 Project Structure

```text
DecodeLabs_NumberGame/
│
├── src/
│   └── DecodeLabs_Java_P1.java
│
├── .vscode/
│   └── settings.json
│
├── README.md
├── BUILD.md
├── project_notes.txt
└── .gitignore
```

---

# 📥 Getting the Project

## Clone Repository

```bash
git clone <repository-url>
cd DecodeLabs_NumberGame
```

Or simply download and extract the project ZIP.

---

# ⚙️ VS Code Setup

Install the following extensions:

- Extension Pack for Java
- Debugger for Java
- Java Test Runner
- Maven for Java (Optional)

---

# 📝 VS Code Configuration

Create `.vscode/settings.json` and paste:

```json
{
    "java.project.sourcePaths": ["src"],
    "java.project.outputPath": "bin",
    "java.project.referencedLibraries": [],
    "editor.formatOnSave": true,
    "files.autoSave": "onFocusChange",
    "java.configuration.updateBuildConfiguration": "automatic"
}
```

---

# 🏗️ Build Instructions

## Method 1 — VS Code

1. Open the project folder.
2. Wait for the Java Extension Pack to initialize.
3. Open `DecodeLabs_Java_P1.java`.
4. Click **Run ▶**.
5. Or press:

- **Windows/Linux:** `Ctrl + F5`
- **macOS:** `Cmd + F5`

---

## Method 2 — Terminal

Compile:

```bash
javac src/DecodeLabs_Java_P1.java
```

---

## Method 3 — Compile to `bin`

Create the output folder:

```bash
mkdir bin
```

Compile:

```bash
javac -d bin src/DecodeLabs_Java_P1.java
```

---

# ▶️ Run the Program

### If compiled in `src`

```bash
java -cp src DecodeLabs_Java_P1
```

### If compiled in `bin`

```bash
java -cp bin DecodeLabs_Java_P1
```

---

# ⚡ Compile & Run Together

```bash
javac src/DecodeLabs_Java_P1.java && java -cp src DecodeLabs_Java_P1
```

---

# 🐞 Debugging

## VS Code

1. Set breakpoints.
2. Press **F5**.
3. Select Java Environment.
4. Use the debug controls.

---

## Terminal

```bash
java -cp src -verbose:class DecodeLabs_Java_P1
```

---

# 📦 Dependencies

This project uses only the Java Standard Library.

```java
import java.util.Random;
import java.util.Scanner;
import java.util.InputMismatchException;
```

No external libraries are required.

---

# 🧪 Testing Checklist

- ✅ Valid Input
- ✅ Invalid Characters
- ✅ Empty Input
- ✅ Numbers below 1
- ✅ Numbers above 100
- ✅ Multiple Game Rounds
- ✅ Attempt Limit
- ✅ Score Calculation

---

# 🎮 Expected Startup Screen

```text
🌟🌟 DECODELABS - NUMBER GAME 🌟🌟

Batch: 2026

Objective:
Guess the secret number between 1 and 100.

Maximum Attempts: 10

Scoring:
1-3 Attempts  → 100
4-5 Attempts  → 80
6-7 Attempts  → 60
8-10 Attempts → 40

Press ENTER to begin...
```

---

# 📂 Build Output

```text
DecodeLabs_NumberGame/
│
├── src/
│   ├── DecodeLabs_Java_P1.java
│   └── DecodeLabs_Java_P1.class
│
├── bin/
│   └── DecodeLabs_Java_P1.class
│
├── .vscode/
│   └── settings.json
│
├── README.md
├── BUILD.md
├── project_notes.txt
└── .gitignore
```

---

# 🧹 Clean Build

### Linux / macOS

```bash
rm -f src/*.class
rm -f bin/*.class
```

### Windows

```cmd
del src\*.class
del bin\*.class
```

Rebuild:

```bash
javac src/DecodeLabs_Java_P1.java
java -cp src DecodeLabs_Java_P1
```

---

# ❗ Common Issues

## javac is not recognized

Install JDK 11+ and ensure `JAVA_HOME` and `PATH` are configured.

---

## Cannot find or load main class

Run:

```bash
java -cp src DecodeLabs_Java_P1
```

Not:

```bash
java DecodeLabs_Java_P1
```

---

## UnsupportedClassVersionError

Compile using Java 11 compatibility:

```bash
javac --release 11 src/DecodeLabs_Java_P1.java
```

---

## InputMismatchException

The application already handles invalid input using exception handling.

---

# ✅ Build Success Checklist

- [ ] No compilation errors
- [ ] Program starts successfully
- [ ] Game runs without crashes
- [ ] Multiple rounds work
- [ ] Error handling works
- [ ] Statistics display correctly
- [ ] Score calculation is accurate

---

# 📄 Project Files

| File | Purpose |
|------|---------|
| `src/DecodeLabs_Java_P1.java` | Main source code |
| `README.md` | Project overview |
| `BUILD.md` | Build instructions |
| `project_notes.txt` | Development notes |
| `.vscode/settings.json` | VS Code configuration |
| `.gitignore` | Ignore compiled files |

---

# 🚫 Not Required

- ❌ requirements.txt
- ❌ package.json
- ❌ pom.xml
- ❌ build.gradle

---

# 📤 Submission Checklist

- [ ] Java code completed
- [ ] README.md added
- [ ] BUILD.md added
- [ ] project_notes.txt completed
- [ ] VS Code settings configured
- [ ] Program tested
- [ ] Documentation completed

---

# 👨‍💻 Project Information

| Item | Value |
|------|-------|
| Project | DecodeLabs Number Game |
| Language | Java |
| JDK | 11+ |
| IDE | VS Code |
| Company | DecodeLabs |
| Batch | 2026 |
| Build Tool | javac |

---

# ⭐ Build Status

```text
Build Tool : javac
Java Version : 11+
Dependencies : None
Platform : Cross Platform
Status : ✅ Ready to Build
```

---

**Happy Coding! 🚀**