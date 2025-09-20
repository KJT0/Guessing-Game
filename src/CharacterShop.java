import java.util.Random;

public class CharacterShop {
    private static char[] purchasedCharacters = {'.', '.', '.', '.'};
    
    public static void purchaseACharacter(){
        if(!isCharacterPurchasable()) return;
        final int ALREADY_BOUGHT = -1;
        Random numberGenerator = new Random();
        int randomIndex = ALREADY_BOUGHT;
        while(randomIndex == ALREADY_BOUGHT){
            String secretCode = SecretCode.getSecretCode();
            randomIndex = numberGenerator.nextInt(0, secretCode.length() - 1);
            if(purchasedCharacters[randomIndex] == '.') purchasedCharacters[randomIndex] = secretCode.charAt(randomIndex);
            else if(purchasedCharacters[randomIndex] != '.') randomIndex = -1;
        }
        System.out.print("|- You bought a letter, thus 5 attempts have been subtracted\n|- Your hint is: ");
        for(char purchasedCharacter : purchasedCharacters) {
            System.out.println(purchasedCharacter);
        }
        System.out.println();
        RefactoredGuessingGame.decreasePlayerAttemptsBy(5);
        PromptHistory.addCommandRecord("buy");
    }

    public static void displayAllPurchasedCharacters(){
        System.out.println("|*****************************************************************|");
        for(char boughtCharacter: CharacterShop.purchasedCharacters){
            System.out.println(boughtCharacter);
        }
        System.out.println("\n|*****************************************************************|");
    }

    public static void resetPurchasedCharacters(){
        purchasedCharacters = new char[]{'.', '.', '.', '.'};
    }

    private static boolean isCharacterPurchasable(){
        int playerAttempts = RefactoredGuessingGame.getPlayerAttempts();
        if(playerAttempts <= 5){
            System.out.println("You do not have enough tries!");
            return false;
        }
        return true;
    }
}
