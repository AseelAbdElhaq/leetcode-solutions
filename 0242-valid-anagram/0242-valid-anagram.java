class Solution {
    public boolean isAnagram(String s, String t) {
    int [] counterS = new int [26];
    for (int i = 0; i<counterS.length ; ++i){
        counterS[i]=0;
    }
    for (int i =0 ; i<s.length();++i){
     int x = s.charAt(i) - 'a';
        ++counterS[x];
    }

    int [] counterT = new int [26];
    for (int i = 0; i<counterT.length ; ++i){
        counterT[i]=0;
    }
    for (int i =0 ; i<t.length();++i){
        int x = t.charAt(i) - 'a';
        ++counterT[x];
    }

    if (Arrays.equals(counterT,counterS)){
        return true;
    }
    else{
        return false;
    }
}
}