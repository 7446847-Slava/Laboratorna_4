import java.io.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Розробник: Дiхтяренко В. В.\n");

        Scanner scanner = new Scanner(System.in);

        System.out.print("Введiть iм'я або шлях до вхiдного файлу (наприклад, input.txt): ");
        String inputFilePath = scanner.nextLine();

        System.out.print("Введiть iм'я або шлях до вихiдного файлу (наприклад, output.txt): ");
        String outputFilePath = scanner.nextLine();

        File inputFile = new File(inputFilePath);
        File outputFile = new File(outputFilePath);

        if (!inputFile.exists() || !inputFile.isFile()) {
            System.out.println("Помилка: Вхiдний файл не знайдено!");
            return;
        }

        System.out.println("\n--- Починаємо обробку файлу ---");

        try (BufferedReader reader = new BufferedReader(new FileReader(inputFile));
             BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile))) {

            String line;
            int lineNumber = 1;

            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    writer.newLine();
                    lineNumber++;
                    continue;
                }

                System.out.println("Рядок " + lineNumber + " (оригiнал): " + line);

                String[] words = line.split("\\s+");
                int targetWordsCount = 0;

                for (String word : words) {

                    String cleanWord = word.replaceAll("[^\\p{L}]", "");
                    if (cleanWord.length() >= 3 && cleanWord.length() <= 5) {
                        targetWordsCount++;
                    }
                }

                int wordsToRemove = targetWordsCount - (targetWordsCount % 2);
                int removedCount = 0;

                StringBuilder processedLine = new StringBuilder();

                for (String word : words) {
                    String cleanWord = word.replaceAll("[^\\p{L}]", "");
                    
                    if (cleanWord.length() >= 3 && cleanWord.length() <= 5 && removedCount < wordsToRemove) {
                        removedCount++;
                        System.out.println("  [-] Видалено слово: '" + word + "'");
                    } else {
                        processedLine.append(word).append(" ");
                    }
                }

                String resultLine = processedLine.toString().trim();
                
                writer.write(resultLine);
                writer.newLine();

                System.out.println("Рядок " + lineNumber + " (результат): " + resultLine);
                System.out.println("--------------------------------------------------");
                lineNumber++;
            }

            System.out.println("Обробку успiшно завершено! Результат записано у файл: " + outputFilePath);

        } catch (IOException e) {
            System.out.println("Сталася помилка вводу/виводу: " + e.getMessage());
        }
    }
}