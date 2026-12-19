class Solution {
    public List<Integer> findDuplicates(int[] nums) {
        List<Integer> ans = new ArrayList<>() ;
        boolean[] freq = new boolean[nums.length+1];
        for(int i = 0 ; i<nums.length ; i++){
            int temp = nums[i];
            if(freq[temp]) ans.add(temp);
            else freq[temp] = true;
        }
        return ans;
    }
}