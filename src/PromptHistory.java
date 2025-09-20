import java.util.ArrayList;

public class PromptHistory {
    private static ArrayList<String> promptHistory = new ArrayList<>();

    public static void display(){
        if(promptHistory.isEmpty()) System.out.println("History is empty for now!");
        else promptHistory.forEach(System.out::println);
    }

    public static void addCommandRecord(String command){
        promptHistory.add(String.format("The command \u001B[32m%s\u001B[33m has been executed", command));
    }
    public static void addPositiveGuessFeedbackRecord(String guess, String guessFeedback){
        promptHistory.add(String.format("Guess\u001B[36m %s \u001B[33m with evaluation \u001B[36m %s \u001B[33m has been made", guess, guessFeedback));
    }
    public static void addNegativeGuessFeedbackRecord(String guess){
        promptHistory.add(String.format("Guess\u001B[36m %s \u001B[33m with no feedback!", guess));
    }

    public static void clear(){
        promptHistory.clear();
    }
}
