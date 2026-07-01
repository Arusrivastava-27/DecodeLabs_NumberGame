/**
 * DecodeLabs_Java_P1.java
 * Project: Number Game
 * Batch: 2026 | Powered by DecodeLabs
 * 
 * A comprehensive number guessing game with:
 * - Random number generation (1-100)
 * - User input with validation
 * - High/Low feedback
 * - Attempt limiting
 * - Multiple rounds
 * - Score tracking
 */

import java.util.Random;
import java.util.Scanner;
import java.util.InputMismatchException;

public class DecodeLabs_Java_P1 {
    
    // Game Constants
    private static final int MIN_RANGE = 1;
    private static final int MAX_RANGE = 100;
    private static final int MAX_ATTEMPTS = 10;
    
    // Game Statistics
    private static int totalRounds = 0;
    private static int totalWins = 0;
    private static int totalAttempts = 0;
    
    // Scanner - Single instance for entire program
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        printWelcomeBanner();
        
        boolean playAgain;
        
        do {
            playAgain = playGame();
            totalRounds++;
        } while (playAgain);
        
        printFinalStatistics();
        scanner.close();
        System.out.println("\n🎯 Thank you for playing! - DecodeLabs");
    }
    
    /**
     * Main game logic for a single round
     * @return true if player wants to play again, false otherwise
     */
    private static boolean playGame() {
        // Generate random number
        Random random = new Random();
        int targetNumber = random.nextInt(MAX_RANGE - MIN_RANGE + 1) + MIN_RANGE;
        int attemptsUsed = 0;
        boolean guessedCorrectly = false;
        
        System.out.println("\n" + "=".repeat(50));
        System.out.println("🎮 NEW ROUND STARTED!");
        System.out.println("=".repeat(50));
        System.out.println("🔢 Guess a number between " + MIN_RANGE + " and " + MAX_RANGE);
        System.out.println("💡 You have " + MAX_ATTEMPTS + " attempts!");
        System.out.println("=".repeat(50));
        
        // Debug mode (remove in production)
        // System.out.println("[DEBUG] Target: " + targetNumber);
        
        while (attemptsUsed < MAX_ATTEMPTS && !guessedCorrectly) {
            int guess = getValidGuess(attemptsUsed + 1);
            attemptsUsed++;
            
            if (guess == targetNumber) {
                System.out.println("\n🎉 CONGRATULATIONS!");
                System.out.println("✅ You guessed the number " + targetNumber + " correctly!");
                System.out.println("📊 Attempts used: " + attemptsUsed);
                System.out.println("⭐ Score: " + calculateScore(attemptsUsed) + " points");
                
                totalWins++;
                totalAttempts += attemptsUsed;
                guessedCorrectly = true;
                
                // Bonus for perfect game
                if (attemptsUsed == 1) {
                    System.out.println("🏆 PERFECT GUESS! You're a psychic! 🏆");
                } else if (attemptsUsed <= 3) {
                    System.out.println("🌟 AMAZING! You're a natural! 🌟");
                } else if (attemptsUsed <= 7) {
                    System.out.println("👏 Good job! Well played! 👏");
                }
            } else if (guess < targetNumber) {
                System.out.println("📈 Too LOW! Try a higher number.");
                System.out.println("🔋 Attempts left: " + (MAX_ATTEMPTS - attemptsUsed));
                // Hint system
                if (attemptsUsed >= MAX_ATTEMPTS - 3) {
                    int difference = targetNumber - guess;
                    if (difference > 20) {
                        System.out.println("💡 Hint: You're far off! The number is much higher.");
                    } else if (difference > 10) {
                        System.out.println("💡 Hint: You're getting closer! Go higher.");
                    } else {
                        System.out.println("💡 Hint: You're very close! Just a bit higher.");
                    }
                }
            } else {
                System.out.println("📉 Too HIGH! Try a lower number.");
                System.out.println("🔋 Attempts left: " + (MAX_ATTEMPTS - attemptsUsed));
                if (attemptsUsed >= MAX_ATTEMPTS - 3) {
                    int difference = guess - targetNumber;
                    if (difference > 20) {
                        System.out.println("💡 Hint: You're far off! The number is much lower.");
                    } else if (difference > 10) {
                        System.out.println("💡 Hint: You're getting closer! Go lower.");
                    } else {
                        System.out.println("💡 Hint: You're very close! Just a bit lower.");
                    }
                }
            }
            
            // Progress bar
            if (!guessedCorrectly && attemptsUsed < MAX_ATTEMPTS) {
                printProgressBar(attemptsUsed, MAX_ATTEMPTS);
            }
        }
        
        if (!guessedCorrectly) {
            System.out.println("\n😞 SORRY! You've used all " + MAX_ATTEMPTS + " attempts!");
            System.out.println("🎯 The correct number was: " + targetNumber);
            System.out.println("💪 Better luck next time!");
        }
        
        return askPlayAgain();
    }
    
    /**
     * Gets a valid integer input from user with exception handling
     * @param attemptNumber Current attempt number
     * @return Valid integer guess
     */
    private static int getValidGuess(int attemptNumber) {
        int guess = 0;
        boolean validInput = false;
        
        while (!validInput) {
            try {
                System.out.print("\n🔹 Attempt " + attemptNumber + ": Enter your guess (1-100): ");
                guess = scanner.nextInt();
                
                // Validate range
                if (guess < MIN_RANGE || guess > MAX_RANGE) {
                    System.out.println("⚠️ ERROR: Please enter a number between " + MIN_RANGE + " and " + MAX_RANGE + "!");
                    continue;
                }
                validInput = true;
                
            } catch (InputMismatchException e) {
                System.out.println("❌ ERROR: Invalid input! Please enter a numeric value!");
                scanner.next(); // Clear the invalid input
            }
        }
        return guess;
    }
    
    /**
     * Calculates score based on attempts used
     * @param attemptsUsed Number of attempts taken
     * @return Score points
     */
    private static int calculateScore(int attemptsUsed) {
        if (attemptsUsed <= 3) {
            return 100;
        } else if (attemptsUsed <= 5) {
            return 80;
        } else if (attemptsUsed <= 7) {
            return 60;
        } else {
            return 40;
        }
    }
    
    /**
     * Asks if player wants to play another round
     * @return true if player wants to continue, false otherwise
     */
    private static boolean askPlayAgain() {
        String choice = "";
        boolean validResponse = false;
        
        while (!validResponse) {
            try {
                System.out.print("\n🔄 Would you like to play again? (yes/no): ");
                choice = scanner.next().toLowerCase();
                
                if (choice.equals("yes") || choice.equals("y")) {
                    return true;
                } else if (choice.equals("no") || choice.equals("n")) {
                    return false;
                } else {
                    System.out.println("⚠️ Please enter 'yes' or 'no'!");
                }
            } catch (Exception e) {
                System.out.println("❌ Error reading input. Please try again!");
                scanner.next();
            }
        }
        return false;
    }
    
    /**
     * Prints a progress bar showing attempts used
     */
    private static void printProgressBar(int current, int max) {
        int progress = (current * 100) / max;
        int barLength = 30;
        int filled = (progress * barLength) / 100;
        
        System.out.print("📊 Progress: [");
        for (int i = 0; i < barLength; i++) {
            if (i < filled) {
                System.out.print("▓");
            } else {
                System.out.print("░");
            }
        }
        System.out.print("] " + progress + "%\n");
    }
    
    /**
     * Prints welcome banner
     */
    private static void printWelcomeBanner() {
        System.out.println("\n" + "🌟".repeat(20));
        System.out.println("   DECODELABS - NUMBER GAME");
        System.out.println("   Batch: 2026 | Java Developer");
        System.out.println("🌟".repeat(20));
        System.out.println("\n📌 Objective: Guess the secret number (1-100)");
        System.out.println("📌 Max Attempts: " + MAX_ATTEMPTS);
        System.out.println("📌 Score System: 100 (≤3 attempts) → 40 (≥8 attempts)");
        System.out.println("\n🎯 Press ENTER to start...");
        scanner.nextLine(); // Wait for enter
    }
    
    /**
     * Prints final statistics for the session
     */
    private static void printFinalStatistics() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("📊 SESSION STATISTICS");
        System.out.println("=".repeat(50));
        System.out.println("🏆 Total Rounds Played: " + totalRounds);
        System.out.println("✅ Total Rounds Won: " + totalWins);
        System.out.println("📉 Total Rounds Lost: " + (totalRounds - totalWins));
        
        if (totalRounds > 0) {
            double winRate = (totalWins * 100.0) / totalRounds;
            System.out.printf("📈 Win Rate: %.1f%%\n", winRate);
            
            if (totalWins > 0) {
                double avgAttempts = (double) totalAttempts / totalWins;
                System.out.printf("🎯 Average Attempts (when winning): %.1f\n", avgAttempts);
            }
        }
        System.out.println("=".repeat(50));
        
        // Rating system
        if (totalRounds > 0) {
            double winRate = (totalWins * 100.0) / totalRounds;
            String rating;
            if (winRate >= 80) {
                rating = "🌟 MASTERMIND! Excellent performance! 🌟";
            } else if (winRate >= 60) {
                rating = "💪 GREAT! You're getting better! 💪";
            } else if (winRate >= 40) {
                rating = "📚 GOOD! Keep practicing! 📚";
            } else {
                rating = "🤔 ROOKIE! Practice makes perfect! 🤔";
            }
            System.out.println("\n" + rating);
        }
    }
}