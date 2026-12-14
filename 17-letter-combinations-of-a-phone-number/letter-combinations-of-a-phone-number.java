class Solution {
    static String [] s={"","","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};
    public List<String> letterCombinations(String digits) {
        List<String> l=new ArrayList<>();
        comb(digits,"",l);
        return l;
    }
    public static void comb(String ques,String ans,List<String> l){
        if(ques.length()==0){
            l.add(ans);
            return;
        }
        char ch=ques.charAt(0);
        String str=s[ch-'0'];

        for(int i=0;i<str.length();i++){
            comb(ques.substring(1),ans+str.charAt(i),l);
        }
    }
}