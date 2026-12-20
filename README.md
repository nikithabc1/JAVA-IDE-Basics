# Java IDE Installation and Basic Programs

## Aim
To install and use a Java IDE, and write simple Java programs to understand Java program development and execution.

## Requirements
- Java Development Kit (JDK)
- An IDE such as Visual Studio Code, IntelliJ IDEA, or Eclipse
- A computer with Windows, Linux, or macOS

## 1. Install Java (JDK)
1. Download and install a JDK from [Oracle Java](https://www.oracle.com/java/technologies/downloads/) or [Eclipse Temurin](https://adoptium.net/).
2. Open a terminal or command prompt.
3. Check that Java is installed:

```bash
java -version
javac -version
```

Both commands should display the installed version.

## 2. Use an IDE
For Visual Studio Code:
1. Install Visual Studio Code from https://code.visualstudio.com/.
2. Open VS Code and install the **Extension Pack for Java**.
3. Open this project folder.
4. Open a `.java` file in the `src` folder.
5. Select **Run** above the `main` method, or run the program using the terminal commands below.

The same Java source files can also be opened as a project in IntelliJ IDEA or Eclipse.

## 3. Compile and Execute a Java Program
Open a terminal in the project folder and run:

```bash
javac -d out src/HelloWorld.java
java -cp out HelloWorld
```

For another program, replace `HelloWorld` with its class name.

## 4. Java Development and Execution Model
1. Write source code in a file with the `.java` extension.
2. The Java compiler (`javac`) checks the source code and converts it into bytecode (`.class`).
3. The Java Virtual Machine (JVM) executes the bytecode.
4. The JVM allows Java bytecode to run on different platforms that have a compatible Java runtime.

**Flow:** Java source code (`.java`) → Java compiler (`javac`) → Bytecode (`.class`) → JVM → Output

## Programs Included
| File | Description |
|---|---|
| `HelloWorld.java` | Displays a welcome message |
| `AddNumbers.java` | Adds two numbers |
| `EvenOdd.java` | Checks whether a number is even or odd |
| `SimpleInterest.java` | Calculates simple interest |
| `LargestNumber.java` | Finds the largest of three numbers |

## Sample Output
```text
Hello, Java!
Sum = 30
10 is an even number.
Simple Interest = 250.0
Largest number = 25
```

## Conclusion
Java programs were written, compiled, and executed using a Java development environment. The exercise demonstrates the role of the Java compiler, bytecode, and JVM in Java program execution.
