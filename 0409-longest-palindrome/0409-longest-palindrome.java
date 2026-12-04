class Solution {
    public int longestPalindrome(String s) {
        HashMap<Character,Integer> map = new HashMap<>();
        for(int i = 0;i<s.length();i++){
            char ch = s.charAt(i);
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        int result = 0;
        boolean oddfound = false;
        for(int count: map.values()){
            if(count%2==0){
                result+=count;
            } else{
                result+=count-1;
                oddfound = true;
            }
        }
        if(oddfound){
            result++;
        }
        return result;
    }
}