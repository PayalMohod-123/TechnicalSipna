
public class StringQ2 
{
	public static void main(String[] args) 
	{
		String str = "Banana";
		String result = str.replace('a', 'i');
		
		System.out.println(result);
	}

}

/*
 * public static void main(String args[])
 * {
 * System.out.println(replace("Banana",'a','o'));
 * 
 * }
 * static String replace(String str,char oldChar,char newChar)
 * {
 * char[] ch = str.toCharArray();
 * 
 * for(int i = 0; i<str.length();i++)
 * {
 * if(ch[i]==oldChar)
 * {
 * ch[i] =newChar;
 * }
 * }
 * return new String(ch);
 * }
 */
 
