//1480 Running Sum of 1d Array

class Solution {
    public int[] runningSum(int[] nums) {
       
        int i = 0;
        int salida[] = new int[nums.length];
        int suma = 0;
        while(i< nums.length){
            suma = suma + nums[i];
            salida[i] = suma;
            i ++;
        }
        return salida;

    }
}
