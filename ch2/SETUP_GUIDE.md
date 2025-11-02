# Java Testing Workspace Setup Guide

This guide shows you how to create a proper Java testing environment for experimenting with book examples and exercises.

## Quick Setup Steps

### 1. Create Directory Structure

```bash
mkdir -p src/main/java src/test/java
```

This creates the standard Maven project layout:
- `src/main/java` - Your production code goes here
- `src/test/java` - Your test code goes here

### 2. Create pom.xml

Create a `pom.xml` file in the root directory with this template:

```xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0
         http://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>

    <groupId>com.effectivetesting</groupId>
    <artifactId>CHAPTER-NAME</artifactId>
    <version>1.0-SNAPSHOT</version>

    <properties>
        <maven.compiler.source>11</maven.compiler.source>
        <maven.compiler.target>11</maven.compiler.target>
        <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
    </properties>

    <dependencies>
        <dependency>
            <groupId>org.junit.jupiter</groupId>
            <artifactId>junit-jupiter</artifactId>
            <version>5.9.3</version>
            <scope>test</scope>
        </dependency>
    </dependencies>

    <build>
        <plugins>
            <plugin>
                <groupId>org.apache.maven.plugins</groupId>
                <artifactId>maven-surefire-plugin</artifactId>
                <version>2.22.2</version>
            </plugin>
        </plugins>
    </build>
</project>
```

**Remember to update:** Change `CHAPTER-NAME` to match your current chapter (e.g., `ch2-examples`, `ch3-examples`)

### 3. Add Your Main Code

Place your class files in `src/main/java/`. For example:

```java
// src/main/java/YourClassName.java
public class YourClassName {
    public static void yourMethod() {
        // Your code here
    }
}
```

### 4. Create Test File

Create corresponding test files in `src/test/java/`:

```java
// src/test/java/YourClassNameTest.java
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class YourClassNameTest {

    @Test
    void testYourMethod() {
        // Your test code here
        assertEquals(expected, actual);
    }
}
```

## Running Your Tests

```bash
# Run all tests
mvn test

# Compile without running tests
mvn compile

# Clean and rebuild everything
mvn clean test

# Run tests with more verbose output
mvn test -X
```

## Tips for New Chapters

1. Copy this SETUP_GUIDE.md to the new chapter directory
2. Update the `artifactId` in pom.xml to match the chapter
3. Keep the same directory structure for consistency
4. Each chapter can be completely independent

## Common JUnit 5 Assertions

```java
assertEquals(expected, actual)           // Check equality
assertArrayEquals(expectedArray, actualArray)  // Check array equality
assertNull(object)                       // Check if null
assertNotNull(object)                    // Check if not null
assertTrue(condition)                    // Check if true
assertFalse(condition)                   // Check if false
assertThrows(Exception.class, () -> {})  // Check if exception thrown
```

## Troubleshooting

**Problem:** `mvn` command not found
**Solution:** Install Maven: `brew install maven` (macOS)

**Problem:** Tests don't run
**Solution:** Make sure test class name ends with `Test` and test methods have `@Test` annotation

**Problem:** Class not found errors
**Solution:** Check that your package structure matches your directory structure

## Project Structure Example

```
ch2/
├── pom.xml
├── SETUP_GUIDE.md (this file)
├── src/
│   ├── main/
│   │   └── java/
│   │       └── YourClass.java
│   └── test/
│       └── java/
│           └── YourClassTest.java
└── target/ (created by Maven - don't commit to git)
```
