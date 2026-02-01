import java.util.ArrayList;
import java.util.Scanner;

public class FlashcardQuiz {

    private static ArrayList<Flashcard> flashcards = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            System.out.println("\nFlashcard Quiz Menu:");
            System.out.println("1. Add Flashcard");
            System.out.println("2. Take Quiz");
            System.out.println("3. View All Flashcards");
            System.out.println("4. Exit");

            System.out.print("Choose an option: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    addFlashcard();
                    break;
                case "2":
                    takeQuiz();
                    break;
                case "3":
                    viewFlashcards();
                    break;
                case "4":
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }

        System.out.println("Goodbye!");
    }

    private static void addFlashcard() {
        System.out.print("Enter question: ");
        String question = scanner.nextLine();
        System.out.print("Enter answer: ");
        String answer = scanner.nextLine();

        flashcards.add(new Flashcard(question, answer));
        System.out.println("Flashcard added!");
    }

    private static void takeQuiz() {
        if (flashcards.isEmpty()) {
            System.out.println("No flashcards to quiz!");
            return;
        }

        int score = 0;
        for (Flashcard card : flashcards) {
            System.out.println("Q: " + card.getQuestion());
            System.out.print("Your answer: ");
            String userAnswer = scanner.nextLine();

            if (userAnswer.trim().equalsIgnoreCase(card.getAnswer().trim())) {
                System.out.println("Correct! ✅");
                score++;
            } else {
                System.out.println("Wrong! ❌ The correct answer is: " + card.getAnswer());
            }
        }

        System.out.println("Quiz complete! Your score: " + score + "/" + flashcards.size());
    }

    private static void viewFlashcards() {
        if (flashcards.isEmpty()) {
            System.out.println("No flashcards available.");
            return;
        }

        for (int i = 0; i < flashcards.size(); i++) {
            Flashcard card = flashcards.get(i);
            System.out.println((i + 1) + ". " + card.getQuestion() + " -> " + card.getAnswer());
        }
    }
}
