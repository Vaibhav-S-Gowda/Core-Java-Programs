package programs;

class Main {
    static boolean contains(String s, String t)
    {
        int count = 0;
        for(int i = 0 ; i <s.length() ;i++)
        {
            if(s.charAt(i)==t.charAt(count)){
                count++;
            }else{
                count = 0 ;
            }
        }
        if(t.length() == count)
        {
            return true;
        }else{
            return false;
        }
    }

    public static void main(String[] args) {
        String s = "Tapacademy";
        String t = "acad";
        System.out.println(contains(s,t));
    }
}
