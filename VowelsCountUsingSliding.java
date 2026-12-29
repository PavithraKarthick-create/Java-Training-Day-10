public class VowelsCountUsingSliding 
{
    static public boolean isVowel(char ch)
    {
        return ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u';
    }
    static public int Vowelcount(String s, int k)//abcdefgh k=3
    {
        int l = 0;
        int max=0;
        int c=0;
        for(int i=0;i<s.length();i++)
        {
            if (isVowel(s.charAt(i))) {
                c++;
            }
            if (i >= k && isVowel(s.charAt(i-k))) {
                c--;
            }
            if (i >= k - 1) {
                max = Math.max(c, max);
            }
        }
        return max;
    }
    public static void main(String[] args)
    {
        String s = "aeiou";
        int k = 3;
        System.out.println("Maximum count of vowels : "+Vowelcount(s, k));
    }
}
