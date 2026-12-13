class Solution {
    public int characterReplacement(String s, int k) {
        Set<Character> arr=new HashSet<>();
        for(char c:s.toCharArray()){
            arr.add(c);
        }
        int max=0;
        for(char c :arr){
            int l=k, j=0;
            for(int i=0; i<s.length() ;i++){
                if(s.charAt(i) != c ){
                    l--;
                }
                while(l<0){
                    if(s.charAt(j) != c){
                        l++;
                    }
                    j++;
                }
                max=Math.max(max, i-j+1);
            }
        }
        return max;
    }
}
