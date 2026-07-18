import java.util.*;

public class StringQ1 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the string : ");
		String str = sc.nextLine();
		int vowels = 0;
		int consonants = 0;
		for(int i=0;i<str.length();i++)
		{
			//Character.toLowerCase - convert the to its lower case form
			//(s.charAt(i)) - extract the characters at index i from the string str..
			char ch = Character.toLowerCase(str.charAt(i));
			if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u')
			{
				vowels++;
			}
			else if(ch>='a' && ch<='z')
			{
				consonants++;
			}
		}
		System.out.print("Vowels count : "+vowels);
		System.out.println("\nConsonants count : "+consonants);
	}
}
