import java.util.ArrayList;
import java.util.Arrays;

public class SubSequence {
    public static void main(String[] args) {
        //subsequence("","abc");
        char ch = 'a';
        System.out.println();

        ArrayList<String> list = new ArrayList<>();
        ArrayList<String> ans = new ArrayList<>();
        ans = subsequence("","abab",list);
        System.out.println(ans);

        System.out.println(subsequence("","abc"));

    }

//    static void subsequence(String p, String up){
//        if(up.isEmpty()){
//            System.out.println(p);
//            return;
//        }
//        char ch = up.charAt(0);
//        subsequence(p+ch,up.substring(1));
//        subsequence(p,up.substring(1));
//    }

    //Using ArrayList in Argument

    static ArrayList<String> subsequence(String p, String up, ArrayList<String> list){
        if(up.isEmpty()){
            list.add(p);
            return list;
        }
        char ch = up.charAt(0);

        subsequence(p+ch,up.substring(1),list);

        subsequence(p,up.substring(1),list);

        return list;
    }

    //Using ArrayList Inside Body

    static ArrayList<String> subsequence(String p, String up){

        if(up.isEmpty()){
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }
        char ch = up.charAt(0);

        ArrayList<String> left = subsequence(p+ch,up.substring(1));

        ArrayList<String> right = subsequence(p,up.substring(1));

        left.addAll(right);

        return left;
    }
}
