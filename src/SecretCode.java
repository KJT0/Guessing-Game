import java.util.Arrays;
import java.util.Random;

public class SecretCode {
    private static String secretCode = generateSecretCode();

    private static String generateSecretCode(){
        final int MAX_SECRET_CODE_LENGTH = 4;

        Random randomNumberGenerator = new Random();
        char[] allowedCharacters = {'a', 'b', 'c', 'd', 'e', 'f'};

        StringBuilder secretCode = new StringBuilder();
        for(int i = 0; i < MAX_SECRET_CODE_LENGTH; i++){
            int generatedRandomNumber = randomNumberGenerator.nextInt(0, allowedCharacters.length);
            char generatedCharacter = allowedCharacters[generatedRandomNumber];
            secretCode.append(generatedCharacter);
        }
        return secretCode.toString();
    }

    public static String getSecretCode(){
        return secretCode;
    }

    public static void evaluateUserPrompt(String userPrompt){
        char[] duplicatedUserPrompt = userPrompt.toCharArray();
        String duplicatedSecretCode = secretCode;
        StringBuilder xFeedback = new StringBuilder();
        StringBuilder minusesFeedback = new StringBuilder();
        for(int i = 0; i < duplicatedUserPrompt.length; i++){
            if(secretCode.charAt(i) == duplicatedUserPrompt[i]) {
                xFeedback.append("X");
                duplicatedUserPrompt[i] = '.';
                duplicatedSecretCode = duplicatedSecretCode.replaceFirst(String.valueOf(secretCode.charAt(i)), "");
            }
        }
        for (char userPromptCharacter : duplicatedUserPrompt) {
            if (duplicatedSecretCode.contains(String.valueOf(userPromptCharacter))) {
                minusesFeedback.append("-");
            }
        }
        String feedback = xFeedback.toString() + minusesFeedback;
        System.out.println(feedback);
        if(!feedback.isEmpty()) PromptHistory.addPositiveGuessFeedbackRecord(String.valueOf(duplicatedUserPrompt), feedback);
        else PromptHistory.addNegativeGuessFeedbackRecord(String.valueOf(duplicatedUserPrompt));
        RefactoredGuessingGame.decreasePlayerAttemptsBy(1);
    }

    public static void regenerateSecretCode(){
        secretCode = generateSecretCode();
    }
}
