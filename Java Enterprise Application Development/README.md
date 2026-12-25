# Java Enterprise Application Development (MCA Semester III)

![Java](https://img.shields.io/badge/Java-17%2B-orange?style=for-the-badge&logo=openjdk)
![Status](https://img.shields.io/badge/Status-Active-brightgreen?style=for-the-badge)
![Academic Unit](https://img.shields.io/badge/Course-MCA%20Sem%20III-blue?style=for-the-badge)

A structured repository containing coursework, practical programs, core language concepts, and enterprise Java demonstrations for **MCA Semester III - Java Enterprise Application Development**.

---

## 📁 Repository Directory Structure

```text
Java Enterprise Application Development/
├── .gitignore               # Comprehensive Git ignore rules for Java, IDEs, and OS files
├── README.md                # Repository documentation & guide
└── src/                     # Source code directory
    └── programs/               # Unit 1: Java Fundamentals & Core Language Concepts
        ├── ArrayClass.java         # Array reflection, runtime type descriptors & char[] printing
        ├── Myths.java              # Java language specification myths vs facts
        ├── Practice.java           # Source file compilation rules & multiple top-level classes
        ├── StringCompression.java  # Run-Length Encoding (RLE) string algorithm with StringBuilder
        └── Unit1Runner.java        # Interactive master CLI menu runner for Unit 1 modules
```

---

## 📚 Unit 1: Core Java Concepts & Practical Modules

### 1. Array Reflection & Type Exploration (`ArrayClass.java`)
- **Key Concepts**:
  - Runtime class type descriptors: Java encodes array types using specialized internal descriptors (e.g., `[[I` for 2D `int`, `[Ljava.lang.String;` for reference arrays, `[C` for `char[]`).
  - Overloaded `PrintStream.println(char[])` prints character sequences directly, whereas string concatenation (`"" + charArray`) invokes standard `Object.toString()` returning array references (`[C@hashcode`).
  - Arrays content inspection using `java.util.Arrays.toString()`.

### 2. Java Language Specification Myths vs Facts (`Myths.java`)
- **Key Concepts**:
  - **Implicit Primitive Widening**: In Java, `char` is a 16-bit unsigned integer (Unicode code point), so assigning `char` to `int` is a valid implicit widening conversion (JLS 5.1.2).
  - **Array `toString()` Mechanics**: Invoking `arr.toString()` prints memory type hash descriptors. Formatting array contents requires `Arrays.toString()`.
  - **Declaration Syntax Options**: Both `int[] x` and `int x[]` are valid Java syntax, with `int[] x` being the preferred standard style.

### 3. Source File Compilation Rules (`Practice.java`)
- **Key Concepts**:
  - A single `.java` file can contain multiple top-level non-public (package-private) classes.
  - At most **one** class per file can be declared `public`.
  - The name of the `public` class **must match** the filename (`Practice.java` -> `public class Practice`).
  - Compiling `Practice.java` generates separate bytecode files for every class: `Practice.class`, `ClassA.class`, and `ClassB.class`.

### 4. String Compression Algorithm (`StringCompression.java`)
- **Key Concepts**:
  - Implements **Run-Length Encoding (RLE)** compression using `StringBuilder`.
  - **Time Complexity**: $\mathcal{O}(N)$ where $N$ is the length of the string.
  - **Space Complexity**: $\mathcal{O}(N)$ for building the output.
  - Returns the original string if the compressed result is not strictly shorter.
  - Handles boundary conditions: `null`, empty string `""`, single-character strings, and uncompressible patterns (`"abcdef"`).

### 5. Master Interactive Runner (`Unit1Runner.java`)
- Provides an interactive command-line interface (CLI) menu to execute any Unit 1 program individually or run all demonstrations in sequence (`--all`).

---

## 🚀 How to Compile and Run

### Option 1: Command Line (CLI)

1. **Clone the Repository**:
   ```bash
   git clone https://github.com/your-username/Java-Enterprise-Application-Development.git
   cd "Java-Enterprise-Application-Development"
   ```

2. **Compile All Source Files**:
   ```bash
   javac -d out src/programs/*.java
   ```

3. **Run Individual Programs**:
   ```bash
   # Run Array Class Demonstration
   java -cp out programs.ArrayClass

   # Run Java Myths vs Facts
   java -cp out programs.Myths

   # Run Multiple Class Practice
   java -cp out programs.Practice

   # Run String Compression
   java -cp out programs.StringCompression
   ```

4. **Run via Master Interactive Menu**:
   ```bash
   java -cp out programs.Unit1Runner
   ```

5. **Run All Unit 1 Modules in Batch Mode**:
   ```bash
   java -cp out programs.Unit1Runner --all
   ```

---

### Option 2: IDE (IntelliJ IDEA / Eclipse / VS Code)

1. Open the project root directory in your favorite Java IDE.
2. Mark `src/` as the **Sources Root** (`Right click src directory -> Mark Directory as -> Sources Root` in IntelliJ IDEA).
3. Open any `.java` file in `src/programs/` and click **Run**.

---

## 📊 Sample Execution Output

```text
>>> Running All Unit 1 Demonstrations <<<

==================================================
   Unit 1: Array Reflection & Type Exploration    
==================================================

[1] Runtime Class Type Descriptors:
 - 2D int array (int[][])     : [[I
 - String array (String[])    : [Ljava.lang.String;
 - Char array (char[])        : [C

[2] Character Array Printing Behavior:
 - Direct PrintStream (char[]) : Java EAD
 - String Concatenation        : [C@251a69d7

[3] Array Content Inspection:
 - Default String[] elements   : [null, null, null, null, null]
 - Formatted char[] elements   : [J, a, v, a,  , E, A, D]
==================================================

==================================================
     Unit 1: String Compression Demonstration     
==================================================
Input: "aabcccccaaa"   | Result: "a2b1c5a3"     
Input: "abcdef"        | Result: "abcdef"       
Input: "aabbcc"        | Result: "aabbcc"       
Input: "aaaaa"         | Result: "a5"           
==================================================
```

---

## 📝 License & Attribution

Developed for academic coursework in **MCA Semester III: Java Enterprise Application Development**.  
Open source under the [MIT License](LICENSE) (or academic free use).
