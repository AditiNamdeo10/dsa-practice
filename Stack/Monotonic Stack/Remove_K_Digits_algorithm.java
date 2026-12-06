import java.util.Stack;
class Remove_K_Digits_algorithm{

    public static String removeKDigits(String s, int k){
        Stack<Character> st= new Stack<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            while(!st.isEmpty() && k>0 && ((st.peek()-'0')> (ch-'0'))){
                st.pop();
                k--;
            }
            st.push(ch);

            
        }
        // Remove remaining digits from the top of the stack if k > 0
        while(!st.isEmpty() && k>0){
            st.pop();
            k--;
        }

        if(st.isEmpty()){
            return "0";
        }


        StringBuilder res= new StringBuilder();
        while(!st.isEmpty()){
            res.append(st.pop());
        }


        // Remove trailing zeros(will become leading zeroes)

        while(res.length()>0 && res.charAt(res.length()-1)=='0'){
            res.deleteCharAt(res.length()-1);
        }

        res.reverse();
        
        if(res.length()==0){
            return "0";
        }

        return res.toString();

    }

    public static void main(String [] args){
        String s="1432219";
        String result=removeKDigits(s,3);
        System.out.println(result);
    }
}

//Output = 1219