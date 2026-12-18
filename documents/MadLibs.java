/* 
Josey
09/28/2026
this program plays a game of mad libs with the user by collecting user input and putting it into a silly story
*/

import java.util.Scanner;

public class MadLibs {
    public static void main(String[] args) {
        createStory(); //calls method to play the game
    }
    //this method takes in user input and prints out a silly story
    public static void createStory(){
        //creates a scanner to take input from the user
        Scanner scanner = new Scanner(System.in);
        //these next lines prompt the user to enter words for the story
        System.out.println("Welcome to Jojo's Mad Libs game!\nTogether, we will create a silly story.\nUse your imagination and fill in the blanks with the appropriate words.\nWhat is your first name?");
        String userName = scanner.nextLine();
        System.out.println("Please enter a celebrity's name:");
        String celebrityName = scanner.nextLine();
        System.out.println("Please enter an adjective:");
        String castleAdjective = scanner.nextLine();
        System.out.println("Please enter the name of a city:");
        String kingdomName = scanner.nextLine();
        System.out.println("Please enter an occupation that does not start with a vowel:");
        String careerName = scanner.nextLine();
        System.out.println("Please enter a hobby ending in -ing:");
        String hobbyName = scanner.nextLine();
        System.out.println("Please enter a whole number greater than 2 (use digits):");
        int numHours = scanner.nextInt();
        scanner.nextLine();
        System.out.println("Please enter an emotion or feeling:");
        String princessEmotion = scanner.nextLine();
        System.out.println("Please enter a silly object:");
        String sillyObject = scanner.nextLine();
        System.out.println("Please enter an adverb:");
        String runningAdverb = scanner.nextLine();
        System.out.println("Please enter an emotion:");
        String masterEmotion = scanner.nextLine();
        System.out.println("Please enter a plural body part:");
        String bodyPart1 = scanner.nextLine();
        System.out.println("Please enter a different plural body part:");
        String bodyPart2 = scanner.nextLine();
        System.out.println("Please enter an adjective:");
        String tournamentAdjective = scanner.nextLine();
        System.out.println("Please enter a past tense verb:");
        String trialVerb1 = scanner.nextLine();
        System.out.println("Please enter a different past tense verb:");
        String trialVerb2 = scanner.nextLine();
        System.out.println("Please enter a sound:");
        String crowdNoise = scanner.nextLine();
        //these lines print out the silly story
        System.out.println("\n" + userName + " and Jojo's Silly Story");
        System.out.println("Once upon a time, there was a beautiful princess named " + celebrityName + ".");
        System.out.println("She lived in a very " + castleAdjective + " castle, in a kingdom called " + kingdomName + "shire.");
        System.out.println("One day, Princess " + celebrityName + " woke up and decided it was finally time for her to achieve her dream of becoming a " + careerName + ".");
        System.out.println("First, she would need to practice " + hobbyName + ", since every great " + careerName + " started there.");
        System.out.println("She knew in her heart this journey would take " + numHours + " hours, but it would be worth it if it would make her feel " + princessEmotion + ".");
        System.out.println("She grabbed her lucky " + sillyObject + ", and ran " + runningAdverb + " out of the castle.");
        System.out.println("She went straight to the local " + hobbyName + " master. Luckily, he was feeling " + masterEmotion + " that day, so he agreed to help!");
        System.out.println("For the next few weeks, the princess dutifully worked under him for the required " + numHours + " hours.");
        System.out.println("Every day, she arrived home with sore " + bodyPart1 + " and " + bodyPart2 + ", but she never gave up.");
        System.out.println("Finally, that fateful day came. She would prove that she was a " + hobbyName + " master.");
        System.out.println("She was required to compete in the " + tournamentAdjective + " tournament.");
        System.out.println("She stepped out onto the field, remembering her training. She " + trialVerb1 + " and " + trialVerb2 + " her way to victory!");
        System.out.println("The crowd let out a loud \"" + crowdNoise + "\" as she was crowned the " + hobbyName + " champion.");
        System.out.println("And Princess " + celebrityName + ", now known as Princess " + celebrityName + " the " + hobbyName + " master, lived happily ever after.");
        //closes the scanner
        scanner.close();
    }
}

/*
Where did you struggle with this coding work?
formatting, so remembering to put spaces and punctuation in the right places so it prints out correctly

What was easy?
coming up with a story was a lot of fun, I had my husband play the game

What questions do you still have?
none at this time

*/
