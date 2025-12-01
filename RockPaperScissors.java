/*
 * Kameron Morris
 */

import java.util.Random;
import java.util.Scanner;

public class RockPaperScissors 
{
	public static void print(String s)
	{
		System.out.println(s);
	}
	
	public static void main(String[] args) 
	{
		//Ask user for rock, paper, or scissors																			(done)
		//Have computer randomly select rock, paper, or scissors														(done)
		//Determine winner of round																						(done)
		//Display the choice of both player and computer and the result (player, computer, or tie) + overall score		(done)
		//Repeat 3 times																								(done)
		//Display overall winner alongside overall score																(done)
		//Ask user of they would like to play again																		(done)
		
		Scanner k = new Scanner(System.in);
		
		print("Rock Paper Scissors game, best 2 out of 3!");
		
		String[] choices = {"Rock","Paper","Scissors"};		//establishes an array that will be used for deciding the computer choice
		
		boolean playAgain = true;
		
		while(playAgain)
		{
			int i;
			int playerWins = 0;
			int computerWins = 0;
			for(i = 1; i <= 3; i++)		//the program will go through 3 rounds assuming valid inputs
			{
				print("Enter 'Rock', 'Paper', or 'Scissors'");
				String userInput = k.next();	//sets userInput to the next String input by the user
				
				Random rockPaperScissors =  new Random();
				int randomIndex = rockPaperScissors.nextInt(choices.length);	//this line will randomly decide an index of the choices array to use for the computer input
				String computerChoice = choices[randomIndex];	//this line establishes the computer choice using the choices array and the index number chosen by the previous line
				
				if(userInput.equals("Rock") || userInput.equals("rock"))	//handles the possible outcomes if the player chooses rock
				{
					if(computerChoice.equals("Rock"))
					{
						print(userInput + " v " + computerChoice + "! Tie!");
						
					}
					else if(computerChoice.equals("Paper"))
					{
						print(userInput + " v " + computerChoice + "! Computer wins!");
						computerWins++;
					}
					else
					{
						print(userInput + " v " + computerChoice + "! Player wins!");
						playerWins++;
					}
				}
				else if(userInput.equals("Paper") || userInput.equals("paper"))		//handles the possible outcomes if the player chooses paper
				{
					if(computerChoice.equals("Rock"))
					{
						print(userInput + " v " + computerChoice + "! Player wins!");
						playerWins++;
					}
					else if(computerChoice.equals("Paper"))
					{
						print(userInput + " v " + computerChoice + "! Tie!");
					}
					else
					{
						print(userInput + " v " + computerChoice + "! Computer wins!");
						computerWins++;
					}
				}
				else if(userInput.equals("Scissors") || userInput.equals("scissors"))	//handles the possible outcomes if the player chooses scissors
				{
					if(computerChoice.equals("Rock"))
					{
						print(userInput + " v " + computerChoice + "! Computer wins!");
						computerWins++;
					}
					else if(computerChoice.equals("Paper"))
					{
						print(userInput + " v " + computerChoice + "! Player wins!");
						playerWins++;
					}
					else
					{
						print(userInput + " v " + computerChoice + "! Tie!");
					}
				}
				else	//if the user gives an input other than rock, paper, or scissors, the program informs them of an invalid input and ends the round
				{
					print("Invalid input! Computer wins!");
					computerWins++;
				}
				
				print("Player - " + playerWins + " | Computer - " + computerWins);
			}
			
			print("");
			
			if(playerWins > computerWins)
			{
				print("Player wins " + playerWins + " - " + computerWins + "!");
			}
			else if(playerWins < computerWins)
			{
				print("Computer wins " + playerWins + " - " + computerWins + "!");
			}
			else
			{
				print("It's a tie! " + playerWins + " - " + computerWins + "!");
			}
			
			print("Play again? Yes/No");
			String continuePlaying = k.next();
			
			if(continuePlaying.equals("No") || continuePlaying.equals("no"))	//if the user opts to quit playing, the program breaks the while-loop, ending the program
			{
				print("Goodbye!");
				break;
			}
			else
			{
				print("Next Game");
				print("");
			}
		}
	}
}
