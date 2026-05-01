# Setup Instructions

## JDK Version
- Recommended: JDK 17+
- JDK Version being used in this project: JDK 25

## Run the Program

#### Make sure you run the following commands from the root directory of the project, where the `src` folder is located.
```bash
javac -d out -sourcepath src/main/java src/main/java/com/airtribe/learntrack/Main.java
java -cp out com.airtribe.learntrack.Main
```

## Hello World Verification
The main method acts as the entry point, calling the helper method printHelloWorld(). This method executes System.out.println, which sends the text "Hello World" to the standard output (the console).

![img.png](img.png)