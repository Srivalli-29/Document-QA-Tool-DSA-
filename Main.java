import java.io.*;
import java.util.*;

/*
DSA Project
Document Based Question Answering System
CO1: Searching algorithm
CO2: Linked List ADT
CO3: Stack for search history
CO4: HashMap for word frequency lookup
*/

public class Main {

    /* ---------------- CO2: Linked List Node ---------------- */

    static class Node {

        String sentence;
        Node next;

        Node(String sentence) {
            this.sentence = sentence;
            this.next = null;
        }
    }

    static Node head = null;

    /* ---------------- CO3: Stack (Search History) ---------------- */

    static Stack<String> history = new Stack<>();

    /* ---------------- CO4: HashMap (Word Frequency Table) ---------------- */

    static HashMap<String, Integer> wordMap = new HashMap<>();


    /* ---------------- CO2: Insert Sentence into Linked List ---------------- */

    static void insertSentence(String sentence) {

        Node newNode = new Node(sentence);

        if (head == null) {
            head = newNode;
        } else {

            Node temp = head;

            while (temp.next != null) {
                temp = temp.next;
            }

            temp.next = newNode;
        }

        /* Store words in HashMap */
        storeWords(sentence);
    }


    /* ---------------- CO4: Store Words using HashMap ---------------- */

    static void storeWords(String sentence) {

        String[] words = sentence.toLowerCase().split(" ");

        for (String word : words) {

            word = word.replaceAll("[^a-zA-Z]", "");

            if (word.length() == 0)
                continue;

            wordMap.put(word, wordMap.getOrDefault(word, 0) + 1);
        }
    }


    /* ---------------- CO1: Searching Algorithm ---------------- */

    static String findAnswer(String question) {

        String[] words = question.toLowerCase().split(" ");

        Node temp = head;

        String bestMatch = "";
        int highestScore = 0;

        while (temp != null) {

            String sentence = temp.sentence.toLowerCase();

            int score = 0;

            for (String word : words) {

                if (sentence.contains(word)) {
                    score++;
                }
            }

            if (score > highestScore) {

                highestScore = score;
                bestMatch = temp.sentence;
            }

            temp = temp.next;
        }

        if (bestMatch.equals("")) {
            return "Answer not found in document.";
        }

        return bestMatch;
    }


    /* ---------------- Display Word Frequency (CO4 Demonstration) ---------------- */

    static void showWordStats() {

        System.out.println("\nWord Frequency Table:");

        for (Map.Entry<String, Integer> entry : wordMap.entrySet()) {

            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }


    /* ---------------- MAIN PROGRAM ---------------- */

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== Document Question Answering System =====");

        /* CO1: Read document file */

        System.out.print("Enter document file path: ");

        String path = sc.nextLine();

        File file = new File(path);

        Scanner fileScanner = new Scanner(file);

        while (fileScanner.hasNextLine()) {

            String line = fileScanner.nextLine();

            String[] sentences = line.split("[.!?]");

            for (String s : sentences) {

                if (s.trim().length() > 0) {
                    insertSentence(s.trim());
                }
            }
        }

        fileScanner.close();

        System.out.println("\nDocument loaded successfully.");


        /* ---------------- User Interaction ---------------- */

        while (true) {

            System.out.println("\nMenu:");
            System.out.println("1. Ask Question");
            System.out.println("2. Show Search History");
            System.out.println("3. Show Word Frequency");
            System.out.println("4. Exit");

            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter your question: ");

                    String question = sc.nextLine();

                    /* CO3: Push question into stack */

                    history.push(question);

                    String answer = findAnswer(question);

                    System.out.println("Answer: " + answer);

                    break;


                case 2:

                    System.out.println("\nSearch History:");

                    Stack<String> tempStack = (Stack<String>) history.clone();

                    while (!tempStack.isEmpty()) {

                        System.out.println(tempStack.pop());
                    }

                    break;


                case 3:

                    showWordStats();

                    break;


                case 4:

                    System.out.println("Exiting program...");
                    System.exit(0);

                default:

                    System.out.println("Invalid choice.");
            }
        }
    }
}