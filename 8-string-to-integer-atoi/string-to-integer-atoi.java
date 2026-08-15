class Solution {
    public int myAtoi(String s) {
        int i =0;
        int n =s.length();

        while(i < n && s.charAt(i)==' '){
            i++;
        }
        int sing =1;
        if(i<n && s.charAt(i)=='-'){
            sing = -1;
            i++;

        }
        else if(i<n && s.charAt(i)=='+'){
            i++;
        }
        int result=0;
        while (i < n && Character.isDigit(s.charAt(i))) {
            int digit = s.charAt(i) - '0';
            if (result > (Integer.MAX_VALUE - digit) / 10) {
                return sing == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
                }
                result = result * 10 + digit;
                
                i++;
        }
        return result*sing;
       
            

    }
}