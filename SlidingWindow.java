public class SlidingWindow 
{
static int Sliding(int a[],int k)//Sliding window approach 
{
    int left = 0;//to decrease the size of the windows when conditin meets (purpose)
    // int right = left + 1;//used to adding a  new elements to teh windows 
    int sum = 0;
    int maxsum = 0;
    for(int right=0;right<a.length;right++)
    {
        sum += a[right];
        if ((right - left + 1) == k) {
            maxsum = Math.max(sum, maxsum);//strore windows element when condition is reach
            sum -= a[left];//to remove left from the sum 
            left++;
        }
    }//output is 700
    return maxsum;
}

    public static void main(String[] args) 
{             //________//________
    int a[] = { 100, 200, 300, 400 }; //this called sliding windows 
    int k = 2;     //---------
    System.out.println("The Maximum sum in subarray:"+Sliding(a, k));
}    
}
