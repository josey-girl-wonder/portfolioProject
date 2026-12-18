/* 
Josey
12/15/2026
This program allows the user to play a word guessing game
*/ 

import java.util.Scanner;
import java.util.Random;

public class FinalProject {
    public static void main(String[] args) {

        //create a scanner
        Scanner sc = new Scanner(System.in);

        //print the rules to the screen
        System.out.println("Hi! Welcome to the Crazy Difficult Guessing Game 3000.");
        System.out.println("I'll think of a super secret word, and you will have to guess that word, one letter at a time.");
        System.out.println("But beware! You only have 7 guesses to figure out the word before it's GAME OVER!!!");
        System.out.println("So, the stakes are pretty high. Good luck!");

        //print asking the user if they want to play and pretend they have a choice
        System.out.println();
        System.out.println("After all of that, are you sure you still want to play?");
        sc.nextLine();
        System.out.println("Just kidding, it doesn't matter what you said, because I'M the boss here and EVERYONE has to play! >:)");
        System.out.println("Press enter to start!");
        sc.nextLine();
        
        //create the array of guess words
        String[] words = {"FUNK", "BURP", "POOF", "QUACK", "SNAIL", "PANTS", "GNOME", "SMUSH", "PUTTY", "FLAPJACKS"};

        //calls a method to pick the guess word
        String guessWord = selectWord(words);

        //test code allows me to see what the guess word is
        //System.out.println(guessWord);

        //calls a method to play the game
        playGame(guessWord, sc);

        //close the scanner
        sc.close();
    }
    //this method selects a random String from an array of Strings
    public static String selectWord(String[] words) {
        //create a random number generator
        Random rand = new Random();

        //set the guessWord to a random word in the array and return it to the main method
        String guessWord = words[rand.nextInt(words.length)];
        return guessWord;
    }
    //this method plays the actual word guessing game with the user
    //as the user guesses letters, it fills in the blanks, and let's them know if they won or not
    public static void playGame(String guessWord, Scanner sc) {
        //test code that allows me to set the guess word for debugging
        //guessWord = "BIN";

        //create an array of blank lines the length of the guessWord
        char[] revealWord = new char[guessWord.length()];
        for(int i = 0; i < guessWord.length(); i++) {
            revealWord[i] = '_';
        }
        
        //print to screen to let the user know we're starting and show them how many blanks there are
        System.out.println("Alright buddy, it's guessing time.");
        System.out.println("Now it may help you to remember you can only guess one letter at a time.");
        System.out.println("If you guess more than one letter at a time, I am going to assume you just meant to guess the first letter.");
        System.out.println("Also, if you guess the same letter multiple times, you still lose a guess.");
        System.out.println("Why? Because it's my game, my rules!");

        //while loop to keep the game going until the user guesses the whole word or the number of guesses runs out
        int numGuesses = 7;
        int lettersLeft = guessWord.length();
        char[] guessedLetters = new char[numGuesses]; //array to hold the letters guessed so far
        while (lettersLeft > 0 && numGuesses > 0) {
            //prompts the user to guess a letter and takes the first char as their guess, converting to upper case  
            System.out.println();
            displayArray(revealWord);//calls the method to display the reveal word      
            System.out.println("\n\nGuess a letter:");
            char guess = sc.next().toUpperCase().charAt(0);
            System.out.println();

            //check to see if the player has already guessed that letter
            boolean alreadyGuessed = false;
            for(int i = 0; i < guessedLetters.length; i++) {
                if(guess == guessedLetters[i]) {
                    alreadyGuessed = true;
                }
            }

            //update guessedLetters array to include the new guess
            guessedLetters[7 - numGuesses] = guess;

            //for loop to search the string and see if the guess is in there, and if it is update the reveal word
            //we have a boolean to track if the guess was in there
            boolean found = false;
            for(int i = 0; i < guessWord.length(); i++) {
                if(guess == guessWord.charAt(i) && revealWord[i] == '_') {
                    revealWord[i] = guessWord.charAt(i); //update the reveal word to show the correct letter guessed
                    lettersLeft--;
                    found = true;               
                }
            }
            if(!found && !alreadyGuessed) {
                System.out.println("Incorrect!");
            } else if(alreadyGuessed) {
                System.out.println("You guessed that already!");
            } else {
                System.out.println("Correct!");
            }

            numGuesses--; //decrease number of guesses each turn
            System.out.print("Guesses Remaining: " + numGuesses + "\nGuessed Letters: ");
            displayArray(guessedLetters);//calls the method to display the guessed letters
        }

        //if statement to print whether or not the user lost or won, or if they were unlucky enough to draw Flapjacks as the guess word
        if(guessWord.equals("FLAPJACKS")) {
            System.out.println();
            System.out.println();
            System.out.println("GAME OVER!!!");
            System.out.println("My super secret word was " + guessWord);
            System.out.println("Which...now that I think about it...is impossible to guess in 7 guesses.");
            System.out.println("To be fair, I did say this was a crazy difficult game.");
            System.out.println("Thanks for playing!");
        } else if(lettersLeft > 0) {
            System.out.println();
            System.out.println();
            System.out.println("GAME OVER!!!");
            System.out.println("Don't feel too bad, this is, after all, a crazy difficult game.");
            System.out.println("My super secret word was " + guessWord);
            System.out.println("Thanks for playing!");
        } else {
            System.out.println();
            System.out.println();
            System.out.println("WOAH! YOU'RE A WINNER!");
            System.out.println("Honestly, I didn't expect that. But props to you for guessing my super secret word.");
            System.out.println("I guess I should've thought of something harder than " + guessWord);
            System.out.println("Thanks for playing!");
        }
    }
    //this method prints an array to the screen with spaces inbetween 
    public static void displayArray(char[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }  
    }
    
}

/*
What were the most difficult problems you worked through on this project? How did you solve them?
Figuring out how to let the user guess one letter was difficult. I had to do some research into that one. Because if they type more than
one letter I still wanted to just pull the first letter they typed. charAt was something we used before, but I just did some research
to help me implement it properly.
I started with a string for the answer, but then changed it to an array because it made it easier to update each letter as I went.
I also had to move code in and out of loops a lot and test, initially I was consuming multiple guesses for words that had the same letter
twice because I had the numGuesses incrementor inside of the for loop that looks to see if the guess matches. So I guess figuring out
what needs to happen once every time the player gets a guess vs what needs to happen once every time we look for a letter.
Overall, it was a lot more complex than I thought it would be with the nested loops, but it was a lot of fun! I actually ended up
with something pretty different than what I wrote out on my notebook paper with all the debugging lol

Any last questions or thoughts about the project or the course?
I like that there were options for the project since it gives us the choice to do something that we find fun! I learned a lot
and am grateful for the experience, and excited to continue on and learn more. 
*/