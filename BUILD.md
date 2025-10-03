# Build and Run Instructions

## Compilation

### Using Command Line (Windows)

1. **Create bin directory**
   ```cmd
   mkdir bin
   ```

2. **Compile all Java files**
   ```cmd
   javac -cp "lib\*" -d bin src\Main.java src\com\bankcard\entity\*.java src\com\bankcard\dao\*.java src\com\bankcard\dao\impl\*.java src\com\bankcard\service\*.java src\com\bankcard\service\impl\*.java src\com\bankcard\ui\*.java src\com\bankcard\util\*.java src\com\bankcard\config\*.java
   ```

3. **Run the application**
   ```cmd
   java -cp "bin;lib\*" Main
   ```

### Using IDE (IntelliJ IDEA / Eclipse)

1. **Import Project**
   - Open IDE
   - Import existing project
   - Select the project folder

2. **Configure Libraries**
   - Add `lib/mysql-connector-j-9.4.0.jar` to classpath
   - Configure project SDK to Java 17+

3. **Run Configuration**
   - Main class: `Main`
   - VM options: (none required)
   - Program arguments: (none required)

## Creating Executable JAR

### Using Command Line

1. **Create manifest file**
   ```cmd
   echo Main-Class: Main > manifest.txt
   echo Class-Path: lib/mysql-connector-j-9.4.0.jar >> manifest.txt
   ```

2. **Create JAR file**
   ```cmd
   jar cvfm bank-cards.jar manifest.txt -C bin . lib/
   ```

3. **Run JAR file**
   ```cmd
   java -jar bank-cards.jar
   ```

### Using Maven (Alternative)

If you want to convert to Maven project:

1. **Create pom.xml**
   ```xml
   <?xml version="1.0" encoding="UTF-8"?>
   <project xmlns="http://maven.apache.org/POM/4.0.0"
            xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
            xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 
            http://maven.apache.org/xsd/maven-4.0.0.xsd">
       <modelVersion>4.0.0</modelVersion>
       
       <groupId>com.bankcard</groupId>
       <artifactId>bank-cards-management</artifactId>
       <version>1.0.0</version>
       
       <properties>
           <maven.compiler.source>17</maven.compiler.source>
           <maven.compiler.target>17</maven.compiler.target>
           <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
       </properties>
       
       <dependencies>
           <dependency>
               <groupId>mysql</groupId>
               <artifactId>mysql-connector-java</artifactId>
               <version>8.0.33</version>
           </dependency>
       </dependencies>
       
       <build>
           <plugins>
               <plugin>
                   <groupId>org.apache.maven.plugins</groupId>
                   <artifactId>maven-compiler-plugin</artifactId>
                   <version>3.11.0</version>
                   <configuration>
                       <source>17</source>
                       <target>17</target>
                   </configuration>
               </plugin>
               
               <plugin>
                   <groupId>org.apache.maven.plugins</groupId>
                   <artifactId>maven-shade-plugin</artifactId>
                   <version>3.4.1</version>
                   <executions>
                       <execution>
                           <phase>package</phase>
                           <goals>
                               <goal>shade</goal>
                           </goals>
                           <configuration>
                               <transformers>
                                   <transformer implementation="org.apache.maven.plugins.shade.resource.ManifestResourceTransformer">
                                       <mainClass>Main</mainClass>
                                   </transformer>
                               </transformers>
                           </configuration>
                       </execution>
                   </executions>
               </plugin>
           </plugins>
       </build>
   </project>
   ```

2. **Restructure directories**
   ```
   src/main/java/
   src/main/resources/
   src/test/java/
   ```

3. **Build with Maven**
   ```cmd
   mvn clean compile
   mvn clean package
   java -jar target/bank-cards-management-1.0.0.jar
   ```

## Running Tests

### Unit Tests (when implemented)
```cmd
java -cp "bin;lib\*" org.junit.runner.JUnitCore com.bankcard.test.AllTests
```

### Integration Tests
Make sure database is running and configured before running integration tests.

## Distribution

### Prepare for Distribution
1. Copy required files:
   - `bank-cards.jar`
   - `lib/` directory
   - `resources/database_schema.sql`
   - `README.md`

2. Create distribution package:
   ```cmd
   mkdir bank-cards-distribution
   copy bank-cards.jar bank-cards-distribution\
   xcopy /E lib bank-cards-distribution\lib\
   xcopy /E resources bank-cards-distribution\resources\
   copy README.md bank-cards-distribution\
   ```

### Installation Instructions for End Users
1. Install Java 17+ on target system
2. Install MySQL and create database using provided schema
3. Configure database connection in application
4. Run: `java -jar bank-cards.jar`

## Troubleshooting

### Common Issues

**ClassNotFoundException**
- Verify JAR files are in classpath
- Check Java version compatibility

**SQLException**
- Verify database is running
- Check connection parameters
- Verify database schema is created

**Memory Issues**
- Increase heap size: `java -Xmx512m -jar bank-cards.jar`

**Encoding Issues**
- Add JVM option: `-Dfile.encoding=UTF-8`