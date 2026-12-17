package com.joysistvi.s10.activity;

public class StringMethods_Activity {

    public static void main(String[] args) {

        /*
         * contains(): Looks through all characters of "Java Programming Fundamentals" to see if
         * the exact letters "Programming" appear together anywhere inside it. Since they are there,
         * it gives back true.
         */
        String course = "Java Programming Fundamentals";
        boolean hasProgramming = course.contains("Programming");
        System.out.println("contains(): " + hasProgramming);

        /*
         * endsWith(): Checks only the last 5 characters of "StringMethods_Activity.java" to see
         * if they spell ".java". Because the ending matches, it gives back true.
         */
        String fileName = "StringMethods_Activity.java";
        boolean isJavaFile = fileName.endsWith(".java");
        System.out.println("endsWith(): " + isJavaFile);

        /*
         * startsWith(): Checks only the first 4 characters of "com.joysistvi.s10.activity" to see
         * if they spell "com.". Because the start matches, it gives back true.
         */
        String pkgName = "com.joysistvi.s10.activity";
        boolean startsWithCom = pkgName.startsWith("com.");
        System.out.println("startsWith(): " + startsWithCom);

        /*
         * indexOf(): Counts positions starting from 0 from left to right across
         * "Practice makes progress in Java" until it reaches where "Java" begins (position 27).
         * If "Java" weren't there at all, it would return -1.
         */
        String sentence = "Practice makes progress in Java";
        int javaIndex = sentence.indexOf("Java");
        System.out.println("indexOf(): " + javaIndex);

        /*
         * trim(): Scans from the front and back of "   Heirich Matre   " and cuts off the
         * blank spaces on the outside, while leaving the space between "Heirich" and "Matre" alone.
         */
        String rawInput = "   Heirich Matre   ";
        String trimmedName = rawInput.trim();
        System.out.println("trim(): \"" + trimmedName + "\"");

        /*
         * replace(): Goes through "com/joysistvi/s10/activty", finds every match of "activty",
         * and swaps it with "activity" in a new string—leaving the original brokenPath unchanged.
         */
        String brokenPath = "com/joysistvi/s10/activty";
        String fixedPath = brokenPath.replace("activty", "com/joysistvi/s16/discussion/activity");
        System.out.println("replace(): " + fixedPath);


        /*
         * toCharArray(): Unpacks "COBY" and puts each letter into its own slot in a char array
         * (index 0 = 'C', 1 = 'O', 2 = 'B', 3 = 'Y') in order; the for loop visits each index
         * from 0 up to letters.length - 1 and prints each character.
         */
        String word = "COBY";
        char[] letters = word.toCharArray();
        System.out.print("toCharArray(): ");
        for (int x = 0; x < letters.length; x++) {
            System.out.print(letters[x] + " ");
        }
        System.out.println();


        /*
         * String.valueOf(): Takes the raw number 95 and wraps it into text ("95") so Java treats it
         * as a String instead of math. Calling .length() proves it is text with 2 characters.
         */
        int score = 95;
        String scoreAsText = String.valueOf(score);
          System.out.println("valueOf(): \"" + scoreAsText + "\" (length: " + scoreAsText.length() + ")");
    }
}