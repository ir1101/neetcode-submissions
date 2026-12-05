class Solution {
    public boolean isAnagram(String s, String t) {

        int countS[] = new int[26];
        int countT[] = new int[26];
        
        for(int i=0;i<26;i++)
        countS[i]=0;
        for(int i=0;i<26;i++)
        countT[i]=0;

        if(s.length()!=t.length()) return false;
        
        for(int i=0;i<s.length();i++)
        {
            countS[(int)s.charAt(i)-(int)'a']++;
        }

        for(int i=0;i<t.length();i++)
        {
            countT[(int)t.charAt(i)-(int)'a']++;
        }

        if(Arrays.equals(countS,countT)) return true;

        return false;
    }
}
