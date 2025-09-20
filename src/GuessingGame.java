import java.time.LocalTime;
import java.util.*;
public class GuessingGame {
    private static int attempts = 20;
    private static String prompt = "";
    private static ArrayList<String> History = new ArrayList<>();
    private static String secretCode = generateSecretCode();
    private static char[] boughtCharacters = {'.', '.', '.', '.'};
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("\u001B[36m|*****************************************************************|");
        System.out.printf("\tWelcome %s to the GuessingGameBZ\n");
        System.out.println("\tIn this game your goal is to guess the secret code, you've got 20 attempts at your disposal");
        System.out.println("\tType a 4 character guess and the console will respond with a feedback string made of two symbols:");
        System.out.println("\tThe X symbol which means \n\tthat the character you guessed is correct, and it's in the right position");
        System.out.println("\tThe - symbol which means \n\tthat the character you guessed is present in the code, but it's not in the correct position");
        System.out.println("\tKeep in mind however, that the X symbol is placed first in the \n\tfeedback, thus this means that the first character entered isn't necessarily the correct one...");
        System.out.println("\tProgrammed by Trolese Kevin");
        System.out.println("|*****************************************************************|\u001B[0m");
        while(attempts > 0){
            if(prompt.equals(secretCode)){
                System.out.println("\u001B[32m--------------------------------------");
                System.out.println("Congratulations :D you've guessed the code!");
                System.out.println("--------------------------------------\u001B[0m");
                System.exit(0);
            }
            System.out.printf("%d>", attempts);
            //The scanner.next() method is being used since whole words are not needed
            sc.nextLine();
            prompt = sc.next().toLowerCase();
            if(!prompt.isEmpty()) handlePrompt(prompt);
            else return;
        }
        System.out.println("|*****************************************************************|");
        System.out.printf("|- Game Over, the code was \u001B[32m%s\u001B[0m\n", secretCode);
        System.out.println("|*****************************************************************|");
        sc.close();
    }
    /**
     * Method that handles the prompt of the user, first a check is performed to see if the prompt is a valid command, if
     * that's the case, then the corresponding method is executed, otherwise, in the default case,
     * the evaluate method is called.
     */
    private static void handlePrompt(String prompt) {
        switch(prompt){
            case "help" -> help();
            case "new" -> newGame();
            case "buy" -> buy();
            case "cart" -> cart();
            case "h" -> displayHistory();
            case "r" -> System.out.println(secretCode);
            case "p" -> presetSecretCode();
            case "quit" -> quitGame();
            default -> evaluate();
        }
    }
    private static void help(){
        System.out.println("\u001B[32m|*****************************************************************|");
        System.out.println("\tHere's a list of all available commands");
        System.out.println("\t|- New: starts a new game:");
        System.out.println("\t|- Buy: Buys one random letter of the secret code, however it decreases your attempts by 5");
        System.out.println("\t|- Cart: displays the currently bought letters using the buy command");
        System.out.println("\t|- H: shows history of all guesses and relative evaluations");
        System.out.println("\t|- Quit: reveals the solution and quits the game");
        System.out.println("|*****************************************************************|\u001B[0m");
        addHistory("The command \u001B[32mhelp\u001B[33m has been executed");
    }
    private static void newGame(){
        System.out.println("|*****************************************************************|");
        System.out.println("\t|- A new game has been instantiated, a new code has been generated, the attempts and the History have been restored.");
        System.out.println("|*****************************************************************|");
        secretCode = generateSecretCode();
        for(int i = 0; i < boughtCharacters.length; i++) boughtCharacters[i] = '.';
        attempts = 20;
        History.clear();
    }
    private static void buy(){
        if(attempts <= 5) System.out.println("You cannot afford to buy a hint!");
        else {
            Random rand = new Random();
            int randomIndex = -1;
            while(randomIndex == -1){
                randomIndex = rand.nextInt(0, secretCode.length() - 1);
                if(boughtCharacters[randomIndex] == '.') boughtCharacters[randomIndex] = secretCode.charAt(randomIndex);
                else if(boughtCharacters[randomIndex] != '.') randomIndex = -1;
            }
            System.out.print("|- You bought a letter, thus 5 attempts have been subtracted\n|- Your hint is: ");
            for(char c: boughtCharacters) System.out.print(c);
            System.out.println();
            attempts -= 5;
            addHistory("The command \u001B[32mbuy\u001B[33m has been executed");
        }
    }
    private static void cart(){
        System.out.println("|*****************************************************************|");
        if(String.valueOf(boughtCharacters).equals("....")) System.out.print("\t|- No characters have been purchased yet...");
        else {
            System.out.print("\t");
            for(char c: boughtCharacters) System.out.print(c);
        }
        System.out.println("\n|*****************************************************************|");
    }
    private static void displayHistory(){
        System.out.println("\u001B[33m|*****************************************************************|");
        if(!History.isEmpty()){
            for(String record: History){
                System.out.println(record);
            }
        }else System.out.println("\t|- History is empty");
        System.out.println("|*****************************************************************|\u001B[0m");
    }
    private static void presetSecretCode(){
        do{
            System.out.println("Insert a code manually (4 chars):");
            secretCode = sc.next().toLowerCase();
        }
        while(secretCode.length() != 4);
        for(int i = 0; i < boughtCharacters.length; i++) boughtCharacters[i] = '.';
    }
    private static void quitGame(){
        System.out.println("|*****************************************************************|");
        System.out.println("\t|- Thanks for playing, better luck next time ;)");
        System.out.println("\t|- The code was " + secretCode);
        System.out.println("|*****************************************************************|");
        System.exit(0);
    }
    /**
     * Method that evaluates the user's input, first a check is made to ensure that the number of characters in the prompt
     * is 4, if that's the case, the evaluation is made.
     */
    private static void evaluate(){
        if(prompt.length() != 4){
            System.out.println("You need to enter a 4 character code, no more, no less!");
            return;
        }
        char[] dupliPrompt = prompt.toCharArray();
        String dupliCode = secretCode;
        StringBuilder Xs = new StringBuilder();
        StringBuilder minuses = new StringBuilder();
        for(int i = 0; i < dupliPrompt.length; i++){
            if(secretCode.charAt(i) == dupliPrompt[i]) {
                Xs.append("X");
                dupliPrompt[i] = '.';
                dupliCode = dupliCode.replaceFirst(String.valueOf(secretCode.charAt(i)), "");
            }
        }
        for(int i = 0; i < dupliPrompt.length; i++){
            if(dupliCode.contains(String.valueOf(dupliPrompt[i]))){
                minuses.append("-");
            }
        }
        String feedback = Xs.toString() + minuses;
        System.out.println(feedback);
        if(!feedback.isEmpty()) addHistory("Guess\u001B[36m " + prompt +  "\u001B[33m with evaluation \u001B[36m" + feedback + "\u001B[33m has been made");
        else addHistory("Guess\u001B[36m " + prompt + "\u001B[33m has been made by the user with no feedback");
        attempts--;
    }
    /**
     * Method that generates a 4 char secret made of letters [a,b,c,d,e,f]
     * @return the new generated secret code as a String
     */
    private static String generateSecretCode(){
        Random rand = new Random();
        char[] chars = {'a', 'b', 'c', 'd', 'e', 'f'};
        /* StringBuilder (Mutable String) is being used, since attaching every individual character to a String would entail
         * a new String Object being instantiated for every single character generated, thus allocating unnecessary memory */
        StringBuilder code = new StringBuilder();
        for(int i = 0; i < 4; i++){
            code.append(chars[rand.nextInt(0, chars.length - 1)]);
        }
        return code.toString();
    }
    /**
     * Utility method that adds a record, determined by the recordVoice parameter, in the history ArrayList along the corresponding current time
     * @param recordVoice
     */
    private static void addHistory(String recordVoice){
        LocalTime time = LocalTime.now();
        History.add(String.format("\t|- %02d", time.getHour()) + ":" + String.format("%02d", time.getMinute()) + " " + recordVoice);
    }
}