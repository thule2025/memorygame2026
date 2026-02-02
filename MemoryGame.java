/**
 * Project 3.1.5
 *
 * The Memory Game shows a random sequence of "memory strings" in a variety of buttons.
 * After wathcing the memory strings appear in the buttons one at a time, the
 * player recreates the sequence from memory.
 */

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

// import javax.swing.JOptionPane;

public class MemoryGame
{
  public static void main(String[] args) {

    Boolean playing = true;
    int score = 0;
    int rounds = 0;

    MemoryGameGUI game = new MemoryGameGUI();
    game.createBoard(3, true);

    String dif = game.difficulty();

    if (dif == null) {
        dif = "1";
    }
    try {
        Integer.parseInt(dif);
    } catch (NumberFormatException e) {
        dif = "1"; // Conversion failed
    }

    if (Integer.parseInt(dif) > 4)
    {
      dif = "4";
    }

    double gameSpeed = .5;

    String[] memoryStrings = {"A","B","C","D"};

    if (dif.equals("2"))
    {
      memoryStrings = new String[] {"A","B","C","D","E"};
      gameSpeed = .45;
    }
    else if (dif.equals("3"))
    {
      memoryStrings = new String[] {"A","B","C","D","E","F"};
      gameSpeed = .25;
    }
    else if (dif.equals("4"))
    {
      memoryStrings = new String[] {"A","B","C","D","E","F","G","H","I","J","K","L","M","N","O","P","Q","R","S","T","U","V","W","X","Y","Z"};
      gameSpeed = .01;
    }

    System.out.println(dif);

    while (playing) 
    {
      


    // TO DO: Create the "memory strings" - an array of at least 4 single character  
    // strings to show in the buttons, one element at a time. This is the sequence
    // the player will have to remember.

    // Create the game and gameboard. Configure a randomized board with 3 buttons.
    // (Later, you can change options to configure more or less buttons
    // and turn randomization on or off.))

    // TO DO: Play the game until user wants to quit.
  
        // TO DO: Call the next method in RandomPermutation to create a random version 
        // of the "memory strings"

        List<String> stringList = Arrays.asList(memoryStrings);
        Collections.shuffle(stringList);
        String[] newSeq = stringList.toArray(new String[0]);
        // TO DO: Play one sequence with a .5 second delay. Save the player's guess. 
        // (Later, you can speed up or slow down the game.)

        rounds += 1;

        String guess = game.playSequence(newSeq, gameSpeed);
        String answer = String.join("", stringList);

        System.out.println(guess);
        System.out.println(answer);

        // TO DO: If the guess is not null, determine a match
        
            Boolean matched = false;
            
            // TO DO: Cleanup the guess - repalce commas and spaces with the empty string.
            // Refer to a new String method replace.

            if (guess != null && ! guess.equals("") && ! guess.equals(" "));
            {

            guess = guess.replaceAll("[,\\s]", "");
            guess = guess.replaceAll("[.\\s]", "");
            guess = guess.replaceAll("[ \\s]", "");
            
            // TO DO: Iterate to determine if all elements of the guess match sequence
    
            if (guess.equals(answer))
            {
              matched = true;
            }

            }

            // If match, signal a match, otherwise, try again.
            if (matched)
            {
              game.matched();
              score += 1;
             }
            else
            {
              game.tryAgain();
            }
            
  
        // TO DO: Ask if user wants to play another round of the game 
        // and track the number of games played.
   
    // When done playing, show score and end the game.
    game.showScore(score, rounds);
    
    Boolean pAgain = game.playAgain();
    if (pAgain == true)
    {
      // Lets go!
    }
    else
    {
      playing = false;
      game.quit();
    }
 
  }

  }
}