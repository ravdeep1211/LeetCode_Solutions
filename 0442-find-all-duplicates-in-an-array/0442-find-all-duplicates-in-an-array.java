class Solution {
    public List<Integer> findDuplicates(int[] nums) {
        List<Integer> ar= new ArrayList<>();
        int[] crr= new int[nums.length];
        for(int i=0;i<nums.length;i++){
            crr[nums[i]-1]++;
        }
        for(int i=0;i<nums.length;i++){
            if(crr[i]>=2){
                ar.add(i+1);
            }
        }
        return ar;
    }
}