//414 El tercer numero maximo
class Solution {
    public int thirdMax(int[] nums) {
       Arrays.sort(nums);
int distintos = 1;

for (int i = nums.length - 2; i >= 0; i--) {
    if(nums[i] != nums[i + 1]){
        distintos++;
    }
    if (distintos == 3){
        return nums[i];
    }
    
    }

    return nums[nums.length - 1]; 
    }
}
