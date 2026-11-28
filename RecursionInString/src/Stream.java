public class Stream {
    public static void main(String[] args) {
        skipAs("","bacdag");
        System.out.println(skipAs1("baaad"));
        System.out.println(skipApple("bcdapple"));
    }

    //Remove all a's
    static void skipAs(String p, String up){
        if(up.isEmpty()){
            System.out.println(p);
            return;
        }

        char ch = up.charAt(0);

        if(ch == 'a'){
            skipAs(p,up.substring(1));
        }
        else{
            skipAs(p+ch, up.substring(1));
        }
    }

    static String skipAs1(String up){
        if(up.isEmpty()){
            return "";
        }
        char ch = up.charAt(0);

        if(ch == 'a'){
            return skipAs1(up.substring(1));
        }
        else{
            return ch + skipAs1(up.substring(1));
        }
    }

    //Skip apple in Stream of String
    static String skipApple(String up){
        if(up.isEmpty()){
            return "";
        }

        char ch = up.charAt(0);

        if(up.startsWith("apple")){
            return skipApple(up.substring(5));
        }
        return ch + skipApple(up.substring(1));
    }
}
