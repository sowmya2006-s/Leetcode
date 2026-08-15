class Solution {
    public String countAndSay(int n) {
        String S="1";
        
        for(int in=1;in<n;in++){
            int i=0;
            StringBuilder next = new StringBuilder();
            while(i<S.length()){
                char a = S.charAt(i);
                int count=0;
                while(i<S.length() && S.charAt(i)==a){
                    count++;
                    i++;
                }
                next.append(count);
                next.append(a);
            }
            S = next.toString();

        }
        return S;

    }
}