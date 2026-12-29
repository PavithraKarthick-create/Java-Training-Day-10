public class WB {
public static void main(String[] args) {
    String s = "WBWBWBWBWw";
    int k = 7;
    int white = 0;
    int mincolor = k;
    int l = 0;
    for(int r=0;r<s.length();r++) //lefft is uswed to remve the elelment and right is ussed to add the element
    {
        if ('W' == s.charAt(r)) {
            white = white + 1;//white++
        } 
        if((r-l+1)==k)
        {
            mincolor = Math.min(white, mincolor);
            if(s.charAt(l)=='W')
            {
                white--;
                l++;
            }
        }
    }
    System.out.println(mincolor);
}
}