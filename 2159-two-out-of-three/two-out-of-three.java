class Solution {
    public List<Integer> twoOutOfThree(int[] nums1, int[] nums2, int[] nums3) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int n:nums1) {
            map.put(n,map.getOrDefault(n,0)|1);
        }
        for(int n:nums2) {
            map.put(n,map.getOrDefault(n,0)|2);
        }
        for(int n:nums3) {
            map.put(n,map.getOrDefault(n,0)|4);
        }
        List<Integer> list=new ArrayList<Integer>();
        for(int key:map.keySet()) {
            int value=map.get(key);
            if(Integer.bitCount(value)>=2) {
                list.add(key);
            }
        }
        return list;
    }
}