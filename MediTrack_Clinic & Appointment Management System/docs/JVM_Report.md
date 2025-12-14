# JVM Report

## 1. Class Loader

The **Class Loader** is a subsystem of the Java Virtual Machine (JVM) responsible for loading `.class` files into memory at runtime. It follows a hierarchical delegation model to ensure security and consistency.

### Types of Class Loaders

	### 1. Bootstrap Class Loader
	- The **highest-level** class loader in the JVM
	- Loads **core Java classes** required for JVM operation  
	  Examples: `java.lang`, `java.util`, `java.io`
	- Implemented in **native code (C/C++)**
	- Loads classes from:
	  - `<JAVA_HOME>/lib`
	- Has **no parent** (represented as `null`)

	**Purpose:**  
	Ensures that essential Java APIs are loaded securely and consistently.

	---

	### 2. Extension Class Loader  
	*(Called Platform Class Loader in Java 9 and later)*

	- Child of the Bootstrap Class Loader
	- Loads classes that extend core Java functionality
	- Loads classes from:
	  - `<JAVA_HOME>/lib/ext` (Java 8 and earlier)
	  - Platform modules (Java 9+)
	- Implemented in Java

	**Purpose:**  
	Allows Java to support optional standard extensions without modifying core libraries.

	---

	### 3. Application Class Loader
	- Child of the Extension / Platform Class Loader
	- Loads **user-defined classes**
	- Loads classes from:
	  - Classpath (`-classpath` or `CLASSPATH`)
	- Implemented in Java

	**Purpose:**  
	Loads application-level classes and libraries written by developers.

---

## Class Loader Phases in JVM

	The **class loading process** in the Java Virtual Machine consists of **three main phases**:

	1. **Loading**
	2. **Linking**
	3. **Initialization**

	---

	### 1. Loading

	In this phase, the JVM loads the `.class` file into memory.

	**Key activities:**
	- Reads the binary `.class` file
	- Generates an internal representation of the class
	- Creates a `Class` object in the **method area**

	**Sources of class data:**
	- File system
	- JAR files
	- Network
	- Custom class loaders

	📌 *Output:* Class bytecode is available in memory.

	---

	### 2. Linking

	Linking connects the loaded class with other classes and ensures correctness.  
	It consists of **three sub-phases**:

		#### a) Verification
		- Ensures the bytecode is **valid and secure**
		- Checks:
		  - Bytecode format
		  - Type safety
		  - Stack integrity
		- Prevents illegal memory access

		📌 *Purpose:* Protects JVM from corrupted or malicious bytecode.

		---

		#### b) Preparation
		- Allocates memory for **static variables**
		- Assigns **default values**
		  - `int → 0`
		  - `boolean → false`
		  - `object references → null`

		📌 *Note:* Actual initialization does **not** happen here.

		---

		#### c) Resolution
		- Replaces **symbolic references** with **direct memory references**
		- Links:
		  - Classes
		  - Interfaces
		  - Methods
		  - Fields

		📌 *Note:* Resolution may occur lazily (on first use).

	---

	### 3. Initialization

	- Executes **static initialization blocks**
	- Assigns **actual values** to static variables
	- Executes in the order defined in the source code

	📌 *This phase runs only once per class.*

---

## 2. Runtime Data Areas

The JVM divides memory into several runtime data areas, each with a specific role.

	### 2.1 Heap
	- Shared across all threads
	- Stores objects and arrays
	- Managed by the Garbage Collector
	- Largest memory area in the JVM

	### 2.2 Stack
	- Each thread has its own stack
	- Stores method call frames
	- Each frame contains:
	  - Local variables
	  - Operand stack
	  - Method return information

	### 2.3 Method Area
	- Shared among all threads
	- Stores:
	  - Class metadata
	  - Static variables
	  - Runtime constant pool
	- In modern JVMs, implemented as **Metaspace**

	### 2.4 PC (Program Counter) Register
	- Each thread has its own PC register
	- Stores the address of the currently executing instruction
	- Essential for thread switching and execution flow

---

## 3. Execution Engine

The **Execution Engine** is responsible for executing the bytecode loaded into the JVM.

	### Main Responsibilities
	- Reads bytecode instructions
	- Converts them into machine-level instructions
	- Manages runtime execution

	### Components
	- **Interpreter**
	- **Just-In-Time (JIT) Compiler**
	- **Garbage Collector**

---

## 4. JIT Compiler vs Interpreter

	### Interpreter
	- Executes bytecode line by line
	- Faster startup time
	- Slower execution for repetitive code

	### JIT Compiler
	- Compiles frequently executed bytecode into native machine code
	- Improves performance over time
	- Uses optimizations like:
	  - Method inlining
	  - Loop unrolling

	### Comparison

	| Feature        | Interpreter        | JIT Compiler        |
	|----------------|-------------------|---------------------|
	| Execution      | Line-by-line       | Compiled to native  |
	| Startup Time   | Faster             | Slower              |
	| Performance    | Slower             | Faster (optimized)  |

---

## 5. Write Once, Run Anywhere (WORA)

	**Write Once, Run Anywhere** is a core principle of Java.

	### Explanation
	- Java source code is compiled into platform-independent **bytecode**
	- Bytecode runs on any system with a compatible JVM
	- Eliminates the need for platform-specific recompilation

	### Benefits
	- Platform independence
	- Reduced development effort
	- High portability across operating systems

---

## Conclusion

The JVM is a powerful runtime environment that manages memory, execution, and portability. Its components—such as the Class Loader, Runtime Data Areas, and Execution Engine—work together to deliver Java’s performance, security, and platform independence.
