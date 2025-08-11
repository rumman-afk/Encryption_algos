package discreet_math_proj;

import java.io.*;

public class ceaser_cypher {
	private String val;
	private int shift;
	
	public ceaser_cypher(String a,int b)
	{
		val=a;
		shift=b;
		
	}
	public ceaser_cypher(String in) {
		// TODO Auto-generated constructor stub
	}
	
	public void set_var(String a)
	{
		val=a;
	}
	public void set_shift(int b)
	{
		shift=b;
	}
	public String get_val()
	{
		return val;
	}
	public int get_shift()
	{
		return shift;
	}
	

	public String encrypt(String val,int key)
	{
		
		
		StringBuilder encrypted=new StringBuilder();
		int len=val.length();
		for(int i=0 ; i<len ; i++)
		{
			char currentchar=val.charAt(i);
			if(Character.isLetter(currentchar))
			{
				char encryptedchar = 0;
				if(Character.isUpperCase(currentchar))
					encryptedchar=(char)(((currentchar-'A'+key)%26)+'A');
				else if(Character.isLowerCase(currentchar))
				{
					encryptedchar=(char)(((currentchar-'a'+key)%26)+'a');
				}
				encrypted.append(encryptedchar);
				
			}
			else
			{
				encrypted.append(currentchar);
			}
			
		}
		return encrypted.toString();
	
	}
	
	public String Decrypt(String mssg,int key)
	{
		StringBuilder Decrypted=new StringBuilder();
		int len=mssg.length();
		for(int i=0 ; i<len;i++)
		{
			char currentchar=mssg.charAt(i);
			if(Character.isLetter(currentchar))
			{
				char decryptedchar=0;
				if(Character.isUpperCase(currentchar))
				{
					decryptedchar=(char)(((currentchar-'A'-key+26)%26)+'A');
				}
				else if(Character.isLowerCase(currentchar)) {
					decryptedchar=(char)(((currentchar-'a'-key+26)%26)+'a');
				}
				Decrypted.append(decryptedchar);
			}
			else
			{
				Decrypted.append(currentchar);
			}
			
		}
		return Decrypted.toString();
			
	}
	
	public void saveEncryptedData(String encryptedText,String filename) {
		try(BufferedWriter writer = new BufferedWriter(new FileWriter(filename)))
		{
			writer.write(encryptedText);
		}
		catch(IOException e)
		{
			e.printStackTrace();
		}
	}
	  public String loadEncryptedTextFromFile(String filename) {
	        StringBuilder encryptedText = new StringBuilder();
	        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
	            String line;
	            while ((line = reader.readLine()) != null) {
	                encryptedText.append(line).append(" ");
	            }
	        } catch (IOException e) {
	            e.printStackTrace();
	        }
	        return encryptedText.toString().trim();
	    }
	
   
	
	public int[] freq_analysis(String cipher)
	{
		final String english_order = "ETAOINSHRDLCUMWFGYPBVKJXQZ";
		int len=cipher.length();
		
		int[] freq=new int[256];
		char[] charArr=cipher.toCharArray();
		for(int i=0 ; i<len ; i++)
		{
			char currentchar=Character.toUpperCase(charArr[i]);
			if(currentchar>='A' && currentchar<='Z')
			{
				freq[currentchar]++;
			}
			
		}
		int []fin = {};
		
		 System.out.println("Character Frequency Analysis:");
	        for (int i = 0; i < freq.length; i++) {
	            if (freq[i] > 0) {
	               
	                fin[i]+= freq[i];
	            }
	        }
			return fin;
	
	
		
	}
	

}
