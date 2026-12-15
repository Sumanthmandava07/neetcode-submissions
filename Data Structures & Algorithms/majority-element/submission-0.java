class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++)
        {
            int ch=nums[i];
            if(map.containsKey(ch))
            {
                map.put(ch,map.get(ch)+1);
            }
            else
            {
                map.put(ch,1);
            }
        }
        int n=nums.length;
        for(int i=0;i<n;i++)
        {
            int ch=nums[i];
            if(map.get(ch)>n/2)
            {
                return ch;
            }
        }
        return -1;
    }
}