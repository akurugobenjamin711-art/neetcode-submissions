class Solution {
    public static boolean hasDuplicate(int[] nums) {
        HashSet<Integer> numbers = new HashSet<>();

        for(int num : nums){
            if(numbers.contains(num)){
                return true;
            }
            numbers.add(num);
        
        }
        return false;
    }
    public static void main(String[]args){
        int[] nums = {1,2,3,1};

        System.out.println(hasDuplicate(nums));
    }
}