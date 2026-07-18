
public class StringQ4 
{
	public static void main(String[] args) 
	{
		System.out.println(reverseWords("India Maharashtra Amravati Sipna "));
	}
	static String reverseWords(String input)
	{
		char[] ch = input.toCharArray();
		int n = ch.length;
		//step1 - Reverse the entire string 
		reverse(ch,0,n-1);
		
		//step2 - reverse each word
		int start = 0;
		for(int end=0;end<n;end++)
		{
			if(ch[end]==' ')
			{
				reverse(ch,start,end-1);
				start = end + 1;
			}
		}
		reverse(ch,start,n-1);
		return new String(ch);
	}
	static void reverse(char[] ch,int start, int end)
	{
		while(start<end)
		{
			char temp = ch[start];
			ch[start] = ch[end];
			ch[end] = temp;
			start++;
			end--;
		}
	}

}
