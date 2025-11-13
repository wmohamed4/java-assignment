# Assignment 2 (Java Reference Implementation)

**How to compile/run:**


Go to your project folder. For example, if it’s in Downloads, type:
cd ~/Downloads/Assignment2

To compile all the Java files, type:
javac -d out $(find src -name "*.java") TestMain.java
This will create a folder called out with all the compiled files.

To run the program, type:
java -cp out TestMain
This will show the results for all parts of the assignment.

If you want to run one part at a time, type one of these commands:

java -cp out parta.Recursion

java -cp out partb.DoublyLinkedList

java -cp out partc.PartC_Demo

java -cp out partd.HashTable
