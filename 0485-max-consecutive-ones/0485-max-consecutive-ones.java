class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int maxConsecutive=0;
        int newVal=0;
         
        for(int i =0;i<nums.length;i++){
          if(nums[i]==0){
            maxConsecutive=Math.max(maxConsecutive,newVal);
            newVal=0;
          }else{newVal++;}
        }
        return Math.max(maxConsecutive,newVal);
    }
}