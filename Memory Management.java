1. Explain the role of the JVM in memory management.

                   --->  JVM automatically manages memory for Java programs.

                   --->  Divides memory into Heap, Stack, Metaspace, etc.

                   --->  Allocates memory for objects and methods.

                   --->  Uses Garbage Collector to free unused objects.

                   --->  Prevents manual memory handling issues (like in C/C++).

2. Differentiate between Heap and Stack memory in Java.

  * Heap vs Stack Memory in Java:-

                1.Heap Memory

                2.Stores objects & instance variables.

                3.Shared by all threads.

                4.Slower access.

                5.Managed by Garbage Collector.

                6.Object lives until no reference points to it.

 * Stack Memory:-

               1.Stores method calls & local variables.

               2.Each thread has its own stack.

               3.Faster access.

               4.Automatically managed by JVM.

               5.Variables live until the method ends.

3. What are the different generations in the Heap memory?

              1.Young Generation → Stores newly created objects (Eden + Survivor spaces). Minor GC happens here.

              2.Old Generation → Stores long-lived objects. Major GC happens here.

              3.PermGen (Java 7 and below) / Metaspace (Java 8+) .


4. Explain the working of Garbage Collection in Java.

             1.GC finds unreferenced objects.

             2.Removes them to free memory.

             3.Uses algorithms like Mark & Sweep, Copying, Generational GC.

             4.Runs automatically; developers cannot force it.


5. What is the difference between CMS GC and G1 GC?

          * CMS (Concurrent Mark Sweep):-

                 ->  Focus: Low pause time.

                 ->  Problem: Heap fragmentation.

          * G1 (Garbage First):-

                ->  Focus: Predictable pause + compaction.

                ->  Divides heap into regions, cleans incrementally.

                ->  Default from Java 9+.


6. How does Java handle memory leaks despite having Garbage Collection?


                1. GC only removes unreferenced objects.

                2. If objects are still referenced but unused, memory leaks occur (e.g., static collections).

                3. Tools: VisualVM, Eclipse MAT help detect leaks.

                4. Use WeakReference / try-with-resources to prevent leaks.



7. What is the difference between PermGen and Metaspace?

        * PermGen (Java 7 and below):-

                1. Part of JVM heap, fixed size.

                2. Stores class metadata, methods, static vars.

                     Error: OutOfMemoryError: PermGen space.

       * Metaspace (Java 8+):

              1. Uses native memory, grows dynamically.

              2.Stores same data, but flexible.






1. Write a Java program to demonstrate object creation and automatic garbage collection.


public class GCDemo 
{
    public static void main(String[] args) 
{
        GCDemo obj1 = new GCDemo();
        GCDemo obj2 = new GCDemo();

        obj1 = null; 
        obj2 = null; 

        System.out.println("Objects are now eligible for Garbage Collection.");
    }
}




2. Create a program that causes a memory leak using a collection (e.g., HashMap) and explain why it happens.



import java.util.HashMap;
import java.util.Map;

public class MemoryLeakDemo
 {
    static Map<Integer, String> map = new HashMap<>();

    public static void main(String[] args)
 {
        for (int i = 0; i < 1000000; i++)
 {
            map.put(i, "Value" + i); 
        }
        System.out.println("Potential memory leak created.");
    }
}


3. Implement a program with try-with-resources to show how memory/resource management is handled.

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class TryWithResourcesDemo 
{
    public static void main(String[] args)
 {
        try (BufferedReader br = new BufferedReader(new FileReader("test.txt"))) 
{
            System.out.println(br.readLine());
        }
 catch (IOException e)
 {
            e.printStackTrace();
        }
    }
}


4. Use `System.gc()` in a program and explain why relying on it is not a best practice.


public class SystemGCDemo
 {
    public static void main(String[] args)
 {
        SystemGCDemo obj = new SystemGCDemo();
        obj = null;

        System.out.println("Requesting Garbage Collection...");
        System.gc(); 
    }
}


5. Write a program that uses weak references and explain how it helps in memory management.



import java.lang.ref.WeakReference;

public class WeakReferenceDemo 
{
    public static void main(String[] args)
 {
        String strongRef = new String("Hello GC!");
        WeakReference<String> weakRef = new WeakReference<>(strongRef);

        System.out.println("Before GC: " + weakRef.get());

        strongRef = null; 
        System.gc();

        System.out.println("After GC: " + weakRef.get());
    }
}


