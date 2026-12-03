/**
 *  Java program to store key-valued pairs.
 */

package com.mycollections;

import java.util.HashMap;
import java.util.Map;

/**
 *  Main class.
 */
public class Main {

    // JVM entry point.
    public static void main(String[] args) {

        // Create.
        Map<Integer, String> storage = new HashMap<>();

        // Add.
        storage.put(0, "Santa");
        storage.put(1, "Deer");
        storage.put(2, "Silvester Tree");

        // Print.
        System.out.println(storage); // Output: {0=Santa, 1=Deer, 2=Silvester Tree}

        // Update.
        storage.put(3, "Candle");

        // Print.
        System.out.println(storage); // Output: {0=Santa, 1=Deer, 2=Silvester Tree, 3=Candle}

        // Clear.
        storage.clear();

    }
}