//485 Max Consecutive Ones

class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int max = 0;
        int contador = 0;
        for(int i = 0; i< nums.length; i ++){
            if(nums[i] == 1){
                contador++;
                 if(contador > max){
                    max = contador;
                }
            }else{
               
                contador = 0;
            }
        }
        return max;
    }
}
