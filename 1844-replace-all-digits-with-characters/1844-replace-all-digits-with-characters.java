class Solution {
    public String replaceDigits(String s) {

        String result = "";

        for(int i = 0 ; i < s.length() ; i++)
        {
            if((i&1) != 0)
            {
                int num = s.charAt(i);
                System.out.println(num);
                result += (char)(s.charAt(i-1) + (num-'0'));
            }
            else result += s.charAt(i);
        }

        return result;
    }
}