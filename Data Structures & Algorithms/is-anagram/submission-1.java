class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!= t.length()){
            return false;
        }
        HashMap<Character,Integer> maps = new HashMap<>();
        HashMap<Character,Integer> mapt = new HashMap<>();
        for(int i = 0;i<s.length();i++){
            char a = s.charAt(i);
            char b = t.charAt(i);

            maps.put(a,maps.getOrDefault(a,0) + 1);
            mapt.put(b,mapt.getOrDefault(b,0) + 1);
        }
        return maps.equals(mapt);


    }
}