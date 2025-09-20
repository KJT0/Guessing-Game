public class PromptHandler {

    public static void handleUserPrompt(String userPrompt){
        if(userPrompt.length() > 4) return;
        switch(userPrompt){
            case "help" -> helpCommand();
            case "new" -> RefactoredGuessingGame.initializeNewGame();
            case "buy" -> CharacterShop.purchaseACharacter();
            case "cart" -> CharacterShop.displayAllPurchasedCharacters();
            case "h" -> PromptHistory.display();
            case "r" -> System.out.println(SecretCode.getSecretCode());
            case "quit" -> RefactoredGuessingGame.displayGameOverScreen();
            default -> SecretCode.evaluateUserPrompt(userPrompt);
        }
    }

    public static void helpCommand(){
        System.out.println("\u001B[32m|*****************************************************************|");
        System.out.println("\tHere's a list of all available commands");
        System.out.println("\t|- New: starts a new game:");
        System.out.println("\t|- Buy: Buys one random letter of the secret code, however it decreases your attempts by 5");
        System.out.println("\t|- Cart: displays the currently bought letters using the buy command");
        System.out.println("\t|- H: shows history of all guesses and relative evaluations");
        System.out.println("\t|- Quit: reveals the solution and quits the game");
        System.out.println("|*****************************************************************|\u001B[0m");
        PromptHistory.addCommandRecord("help");
    }
}
