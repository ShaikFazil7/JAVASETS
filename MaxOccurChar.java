public class MaxOccurChar {
    public static void main(String[] args) {
        String str = "success";

        char maxchar = ' ';
        int max = 0;
        

        for (int i = 0; i < str.length(); i++) {
            int count = 0;

            for (int j = 0; j < str.length(); j++) {
                
                if(str.charAt(i)==str.charAt(j))
                {
                    count++;
                }
            }
            if(count>max)
            {
                max = count;
                maxchar = str.charAt(i);
            }
        }
        System.out.println(maxchar);
        System.out.println(max);
    }
}
