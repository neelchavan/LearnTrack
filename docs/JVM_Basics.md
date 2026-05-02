# JVM Basics

## JDK, JRE, and JVM
The JDK (Java Development Kit) is the full toolkit used by developers. It includes the compiler (`javac`), debugging tools, and the JRE. The JRE (Java Runtime Environment) is what you need to run Java programs, and inside it is the JVM.

The JVM (Java Virtual Machine) is the engine that executes Java bytecode. So the relationship is: you write source code with the JDK, compile it into bytecode, and then the JVM inside the JRE runs that bytecode.

## What Is Bytecode
When Java source files are compiled, they become `.class` files. These `.class` files contain bytecode, which is an intermediate machine-independent format.

Bytecode is not tied to one operating system directly. Instead, it is interpreted or JIT-compiled by the JVM on each platform.

## Write Once, Run Anywhere (WORA)
"Write Once, Run Anywhere" means Java code can be written and compiled once, and the same bytecode can run on different systems that have a compatible JVM.

Because each OS has its own JVM implementation, the same Java program can run on macOS, Linux, or Windows without rewriting the core application logic.

