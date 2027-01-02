class Solution {
    public int secondHighest(String s) {
        int n = s.length();
        int first = -1;
        int second = -1;
        for(int i=0;i<n;i++){
            char ch = s.charAt(i);

            if(Character.isDigit(ch)){
                int digit = ch - '0';
                if(digit > first){
                    second = first;
                    first  = digit;
                }else if(digit < first && digit > second){
                    second = digit;
                }
           
        }
        
    }
    return second;
    }
    }
    