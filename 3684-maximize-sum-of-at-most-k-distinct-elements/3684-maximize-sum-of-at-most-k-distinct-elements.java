class Solution {
    public int[] maxKDistinct(int[] nums, int k) {
        Arrays.sort(nums);
        ArrayList<Integer> ans = new ArrayList<>();
        int count = 0;
        int num = 0;
        int index = 0;
        for(int i=nums.length-1; i>=0; i--){
            if(count==k){
                break;
            }else{
                if(nums[i]!=num){
                    ans.add(nums[i]);
                    count++;
                    num = nums[i];
                }
            }
        }
        int [] anss = new int[ans.size()];
        for(int j: ans){
            anss[index] = j;
            index++;
        }
        return anss;
    }
}