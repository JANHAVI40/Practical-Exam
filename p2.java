import java.util.Scanner;

public class SimpleChatBot {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);  //Scanner used so as to print anything you want
        String userInput;
        
        System.out.println("Hello! I am ChatBot. Type 'bye' to exit.");
        
        // used while loop to make it a continuous interaction.
        while (true) {
            System.out.print("You: ");
            userInput = sc.nextLine().toLowerCase();
            
            if (userInput.equals("hi") || userInput.equals("hello") || userInput.equals("hey")) {
                System.out.println("ChatBot: Hello! How are you?");
            } 
            else if (userInput.equals("i am fine") || userInput.equals("fine") || userInput.equals("good")) {
                System.out.println("ChatBot: Nice to hear that! What can I do for you?");
            } 
            else if (userInput.contains("name")) {
                System.out.println("ChatBot: My name is ChatBot.");
            } 
            else if (userInput.contains("who are you") || userInput.contains("what are you")) {
                System.out.println("ChatBot: I am a simple chatbot created in Java.");
            } 
            else if (userInput.contains("time")) {
                System.out.println("ChatBot: Sorry, I cannot tell time yet.");
            } 
            else if (userInput.equals("bye") || userInput.equals("exit")) {
                System.out.println("ChatBot: Goodbye! Have a nice day.");
                break;
            } 
            else {
                System.out.println("ChatBot: Sorry, I didn’t understand that.");
            }
        }
        
        sc.close();
    }
}
