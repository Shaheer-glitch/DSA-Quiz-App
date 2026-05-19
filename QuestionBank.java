/**
 * Provides a pre-defined set of DSA questions.
 */
public class QuestionBank {
    private static MyArrayList<Question> questions;

    public static MyArrayList<Question> getQuestions() {
        if (questions == null) {
            loadQuestions();
        }
        return questions;
    }

    private static void loadQuestions() {
        questions = new MyArrayList<>();

        // Arrays
        questions.add(new Question(
            "What is the time complexity of accessing an element in an array by index?",
            new String[]{"O(n)", "O(log n)", "O(1)", "O(n^2)"},
            2,
            "Arrays"
        ));

        questions.add(new Question(
            "Which data structure uses LIFO (Last In First Out) principle?",
            new String[]{"Queue", "Stack", "Array", "Linked List"},
            1,
            "Stacks"
        ));

        questions.add(new Question(
            "What is the time complexity of binary search on a sorted array?",
            new String[]{"O(n)", "O(log n)", "O(n log n)", "O(1)"},
            1,
            "Searching"
        ));

        questions.add(new Question(
            "Which of the following is NOT a linear data structure?",
            new String[]{"Array", "Linked List", "Tree", "Stack"},
            2,
            "Trees"
        ));

        questions.add(new Question(
            "In a singly linked list, how do you insert a node at the beginning?",
            new String[]{"O(1)", "O(n)", "O(log n)", "O(n^2)"},
            0,
            "Linked Lists"
        ));

        questions.add(new Question(
            "What is the worst-case time complexity of QuickSort?",
            new String[]{"O(n log n)", "O(log n)", "O(n^2)", "O(n)"},
            2,
            "Sorting"
        ));

        questions.add(new Question(
            "Which data structure is used for breadth-first traversal of a graph?",
            new String[]{"Stack", "Queue", "Priority Queue", "Array"},
            1,
            "Graphs"
        ));

        questions.add(new Question(
            "What is the space complexity of a recursive Fibonacci implementation without memoization?",
            new String[]{"O(1)", "O(n)", "O(2^n)", "O(n^2)"},
            1,
            "Recursion"
        ));

        questions.add(new Question(
            "Which sorting algorithm has the best average-case time complexity?",
            new String[]{"Bubble Sort", "Selection Sort", "Insertion Sort", "Merge Sort"},
            3,
            "Sorting"
        ));

        questions.add(new Question(
            "A hash table with chaining handles collisions by:",
            new String[]{"Open addressing", "Linear probing", "Linked lists at each bucket", "Quadratic probing"},
            2,
            "Hashing"
        ));

        questions.add(new Question(
            "What is the height of a balanced binary tree with n nodes?",
            new String[]{"O(n)", "O(log n)", "O(n log n)", "O(1)"},
            1,
            "Trees"
        ));

        questions.add(new Question(
            "Which data structure is best for implementing a priority queue?",
            new String[]{"Array", "Linked List", "Heap", "Stack"},
            2,
            "Heaps"
        ));

        questions.add(new Question(
            "Dijkstra's algorithm is used to find:",
            new String[]{"Minimum spanning tree", "Shortest path", "Longest path", "Hamiltonian cycle"},
            1,
            "Graphs"
        ));

        questions.add(new Question(
            "What does DFS stand for?",
            new String[]{"Data Flow Search", "Depth-First Search", "Direct-First Search", "Double-First Search"},
            1,
            "Graphs"
        ));

        questions.add(new Question(
            "Which sorting algorithm uses a divide and conquer approach?",
            new String[]{"Bubble Sort", "Insertion Sort", "Merge Sort", "Selection Sort"},
            2,
            "Sorting"
        ));
    }

    public static MyArrayList<Question> getRandomQuestions(int count) {
        MyArrayList<Question> allQuestions = getQuestions();
        MyArrayList<Question> selected = new MyArrayList<>();
        
        // Create a copy of indices using custom list
        MyArrayList<Integer> indices = new MyArrayList<>();
        for (int i = 0; i < allQuestions.size(); i++) {
            indices.add(i);
        }
        
        // Fisher-Yates shuffle
        java.util.Random rand = new java.util.Random();
        for (int i = indices.size() - 1; i > 0; i--) {
            int j = rand.nextInt(i + 1);
            int temp = indices.get(i);
            indices.set(i, indices.get(j));
            indices.set(j, temp);
        }
        
        // Take first 'count' questions
        int takeCount = Math.min(count, allQuestions.size());
        for (int i = 0; i < takeCount; i++) {
            selected.add(allQuestions.get(indices.get(i)));
        }
        
        return selected;
    }
}