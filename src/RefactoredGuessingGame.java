import java.util.Scanner;

public class RefactoredGuessingGame {
    private static String prompt = "";
    private static final int MAX_NUMBER_OF_ATTEMPTS = 20;
    private static int playerAttempts = MAX_NUMBER_OF_ATTEMPTS;

    public static void main(String[] args) {
        try(Scanner scanner = new Scanner(System.in)){
            displayWelcomeMessage();
            do{
                displayCongratulationsIfCodeIsGuessed();
                System.out.printf("%d>", playerAttempts);
                prompt = scanner.next().toLowerCase();
                PromptHandler.handleUserPrompt(prompt);
            }while(playerAttempts > 0);
            terminateGame();
        }catch(Exception e){
            throw new RuntimeException(e);
        }
    }

    public static void initializeNewGame(){
        System.out.println("|*****************************************************************|");
        System.out.println("\t|- A new game has been instantiated, a new code has been generated, the attempts and the History have been restored.");
        System.out.println("|*****************************************************************|");
        PromptHistory.clear();
        CharacterShop.resetPurchasedCharacters();
        SecretCode.regenerateSecretCode();
    }

    private static void terminateGame(){
        System.out.println("|*****************************************************************|");
        System.out.println("\t|- Thanks for playing, better luck next time ;)");
        System.out.println("\t|- The code was " + SecretCode.getSecretCode());
        System.out.println("|*****************************************************************|");
        System.exit(0);
    }

    private static void displayWelcomeMessage(){
        System.out.println("\u001B[36m|*****************************************************************|");
        System.out.println("\tWelcome to the GuessingGameBZ");
        System.out.println("\tIn this game your goal is to guess the secret code, you've got 20 attempts at your disposal");
        System.out.println("\tType a 4 character guess and the console will respond with a feedback string made of two symbols:");
        System.out.println("\tThe X symbol which means \n\tthat the character you guessed is correct, and it's in the right position");
        System.out.println("\tThe - symbol which means \n\tthat the character you guessed is present in the code, but it's not in the correct position");
        System.out.println("\tKeep in mind however, that the X symbol is placed first in the \n\tfeedback, thus this means that the first character entered isn't necessarily the correct one...");
        System.out.println("\tProgrammed by Trolese Kevin");
        System.out.println("|*****************************************************************|\u001B[0m");
    }

    private static void displayCongratulationsIfCodeIsGuessed(){
        if(prompt.equals(SecretCode.getSecretCode())){
            System.out.println("\u001B[32m--------------------------------------");
            System.out.println("Congratulations :D you've guessed the code!");
            System.out.println("--------------------------------------\u001B[0m");
            System.exit(0);
        }
    }

    public static void displayGameOverScreen(){
        System.out.println("|*****************************************************************|");
        System.out.printf("|- Game Over, the code was \u001B[32m%s\u001B[0m\n", SecretCode.getSecretCode());
        System.out.println("|*****************************************************************|");
        System.exit(1);
    }

    public static int getPlayerAttempts(){
        return RefactoredGuessingGame.playerAttempts;
    }

    public static void decreasePlayerAttemptsBy(int decreaseBy) {
        RefactoredGuessingGame.playerAttempts = RefactoredGuessingGame.playerAttempts - decreaseBy;
    }
}
