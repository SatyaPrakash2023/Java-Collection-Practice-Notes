package com.practice.CollectionPractice;

import java.util.Comparator;  // ✅ Missing import added
import java.util.TreeSet;

public class TreeSetCustomeSortOrder {
    public static void main(String[] args) {
        // Define custom order: sort by string length
        TreeSet<String> set = new TreeSet<>(new Comparator<String>() {
            public int compare(String s1, String s2) {
                // Compare by length first
                int result = Integer.compare(s1.length(), s2.length());
                // If same length, compare alphabetically
                if (result == 0) {
                    result = s1.compareTo(s2);
                }
                return result;
            }
        });
        set.add("abcder");
        set.add("Apple");
        set.add("Kiwi");
        set.add("Banana");
        set.add("Mango");

        System.out.println(set);
    }
}
