class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
         List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(nums);
        int n = nums.length;
        for ( int i =0; i<=n-2;i++){
            // to skip duplicate pairs
            if(i>0 && nums[i]== nums[i-1]){
                continue;
            }
            int j = i+1;
            int k = n-1;
            int sum = -1* nums[i];
             while(j<k){
                 int s = nums[j] + nums[k];
                if ( s== sum){
                    res.add(Arrays.asList( nums[i], nums[j], nums[k]));
                    j++;
                    k--;
                    while(j<k && nums[j]== nums[j-1]){
                        j ++;
                    }
                    while( j<k && nums[k]== nums[k+1]){
                        k--;
                    }
                }
                else if ( s< sum){
                    j++;
                }
                else{ 
                    k--;
                }
            }    
        }     
        return res;
    }
}
