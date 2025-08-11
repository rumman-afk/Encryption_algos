package discreet_math_proj;

import java.util.Scanner;


public class TEST_DM {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        while(true)
        {
        
        System.out.println("\u001B[33m"+"please select 1 for encryption and 2 for decryption: "+ "\u001B[0m");
        while(!input.hasNextInt())
        {
        	System.out.print("\u001B[91m" + "Invalid input. Please enter a number for selection." + "\u001B[0m");
        	input.next();
        	System.out.println("\n");
        }
        int sel=input.nextInt();
        
        if(sel!=1&& sel!=2)
        {
        	System.out.println("\u001B[91m"+"invalid input please try again."+ "\u001B[0m");
        	input.nextLine();
        	System.out.println("\n");
        	continue;
      
        }
        if(sel==1) {
        	input.nextLine();
        
        System.out.print("\u001B[94m"+"Enter the message you want to encrypt: "+"\u001B[0m");
        String in = input.nextLine();
        
        System.out.print("\u001B[94m"+"please enter the amount of shift: "+"\u001B[0m");
        int shift=input.nextInt();
          // Create array based on input size
        ceaser_cypher cipher=new ceaser_cypher(in,shift);
       

      String encryptedmessage=cipher.encrypt(in, shift);
      System.out.println("\u001B[92m"+"the encrypted message is: "+"\u001B[0m"+"\n"+encryptedmessage);
      System.out.println("\n");
        }
        else {
        	input.nextLine();
        	System.out.print("\u001B[94m"+"enter the message u want to decrypt: "+"\u001B[0m");
        	String in=input.nextLine();
        	System.out.print("select the method for the decryption"+"\n"+"1 for normal decryption and 2 for frequemcy analysis: ");
        	int op = input.nextInt(); 
        	if(op==1) {
        	System.out.print("\u001B[94m"+"please enter the key: "+"\u001B[0m");
        	int key=input.nextInt();
        	ceaser_cypher cipher2=new ceaser_cypher(in,key);
        	String decryptedmessag=cipher2.Decrypt(in, key);
        	System.out.println("\u001B[96m"+"the decrypted message is: "+"\u001B[0m"+"\n"+decryptedmessag);
        	}
        	else if(op==2)
        	{
        		System.out.print("please enter the message u want to decrypt using freq analyisi: ");
        		input.nextLine();
        		String ciphertext=input.nextLine();
        		ceaser_cypher cipher3=new ceaser_cypher(ciphertext);
        		int[] decr=cipher3.freq_analysis(ciphertext);
        		System.out.print("the analysis: "+decr);
        	}
        	
        }
        System.out.println("\n")
        ;
        System.out.println("do u want to continue? Y / N:");
        char pick=input.next().charAt(0);
        if(pick=='Y' || pick=='y')
        {
        	continue;
        }
        else
        {
        	System.out.println("\u001B[93m"+"Program ended"+"\n"+"Have a nice day!"+"\u001B[0m");
        	System.out.println("\n");
        	break;
        }
        }
      
      
      

       
    }
}
