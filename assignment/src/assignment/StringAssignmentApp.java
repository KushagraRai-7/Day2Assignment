package assignment;
import java.util.Scanner;

public class StringAssignmentApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		StringUtility util = new StringUtility();
		String ipString = "";
		
		int choice;
			do {
				 System.out.println("\n********** MENU **********");
		            System.out.println("1. Enter a new string");
		            System.out.println("2. Count vowels");
		            System.out.println("3. Count consonants");
		            System.out.println("4. Check if palindrome");
		            System.out.println("5. Reverse string");
		            System.out.println("6. Convert to UPPERCASE");
		            System.out.println("7. Convert to lowercase");
		            System.out.println("8. Replace a word");
		            System.out.println("9. Exit");
		            System.out.println("**************************");
		            System.out.print("Enter your choice: ");
		            choice = sc.nextInt();
		            sc.nextLine();
		            
		            switch(choice) {
		            
		            case 1:{
		            	System.out.print("enter a string: ");
		            	ipString = sc.nextLine();
		            	break;
		            }
			        case 2:
			        	System.out.println("Vowels: " + util.countVowels(ipString));
			        	break;
			        	
                    case 3:
                    	System.out.println("Consonants: " + util.countConsonants(ipString));
                    	break;
                    	
                    case 4:{
                    	if (util.isPalindrome(ipString)) {
                    	   System.out.println("the string is palindrome");
                    	} else {
                    		System.out.println("The string is NOT a palindrome.");	
                    	}
                    	break;
                    }
                    
                    case 5:
                    	System.out.println("Reversed: " + util.reverseString(ipString));
                    	break;
                    	
                    case 6:
                    	System.out.println("Uppercase: " + util.toUpperCase(ipString));
                    	break;
                    	
                    case 7:
                    	System.out.println("lowercase: " + util.toLowerCase(ipString));
                    	break;
                    	
                    case 8: {
                    	 System.out.print("Enter word to replace: ");
                         String oldWord = sc.nextLine();
                         System.out.print("Enter new word: ");
                         String newWord = sc.nextLine();
                         ipString = util.replaceWord(ipString, oldWord, newWord);
                         System.out.println("Updated string: " + ipString);
                         break;
                    }
                    
                    case 9:
                    	System.out.println("Exiting... Goodbye!");
                    	break;
                    default:
                    	 System.out.println("Invalid choice! Try again.");
                    }
		         
			} while(choice !=9);
		sc.close();
	}

}
