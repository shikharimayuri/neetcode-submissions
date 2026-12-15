class Solution {
    public boolean isAnagram(String s, String t) {
    int s1 = s.length();
    int t1 = t.length();
    if(s1!=t1){
        return false;
    }
    HashMap<Character,Integer> map = new HashMap<>();
    for(int i=0;i<s1;i++){
        char c = s.charAt(i);
        if(map.containsKey(c)){
            map.put(c,map.get(c)+1);
        }
        else{
            map.put(c,1);
        }
    }
    for(int i = 0;i<t1;i++){
        char c = t.charAt(i);
        if(map.containsKey(c)){
            int count = map.get(c)-1;
            if(count == 0){
                map.remove(c);
            }
            else{
                map.put(c, count);
            }
        }
        else{
            return false;
        }
    }
    return map.isEmpty();
    }
}
