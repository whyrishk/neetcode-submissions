class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Arrays.sort(nums);
      
      int [][] freq=new int [nums.length][2];
      int uniqueCount = 0;

       for(int i =0;i < nums.length; i++){
        int count =1;
      while (i + 1 < nums.length && nums[i] == nums[i + 1]) {
    count++;
    i++;
} 


freq[uniqueCount][0] = nums[i];
freq[uniqueCount][1] = count;
uniqueCount++;
           Arrays.sort(freq, 0, uniqueCount, (a, b) -> b[1] - a[1]);
       }
       int result[] = new int[k];
       for(int i =0; i<k;i++){
        result [i]=freq [i][0];
       }
            
  return result;
        }
        }
 