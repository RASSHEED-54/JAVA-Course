import java.util.ArrayList;

public class Permutations {
    public static void main(String[] args) {
        //permutation("","");
        //ArrayList<String> list = new ArrayList<>();
        //ArrayList<String> ans = permutation1("","abc",list);
        //System.out.println(ans);
        System.out.println(permutation2("","abc"));
    }

    static void permutation(String p, String up) {
        if (up.isEmpty()) {
            System.out.println(p);
            return;
        }
        char ch = up.charAt(0);
        for (int i = 0; i <= p.length(); i++) {
            String f = p.substring(0, i);
            String l = p.substring(i, p.length());
            permutation(f + ch + l, up.substring(1));
        }
    }

    // ArrayList in Arguments

    static ArrayList<String> permutation1(String p, String up, ArrayList<String> list){
        if(up.isEmpty()){
            list.add(p);
            return list;
        }

        char ch = up.charAt(0);

        for(int i = 0; i <= p.length(); i++){
            String f = p.substring(0,i);
            String l = p.substring(i,p.length());
            permutation1(f+ch+l,up.substring(1),list);
        }

        return list;

    }

    //ArrayList in Body of function
    static ArrayList<String> permutation2(String p, String up) {
        ArrayList<String> list = new ArrayList<>();

        if (up.isEmpty()) {
            list.add(p);
            return list;
        }

        char ch = up.charAt(0);

        for (int i = 0; i <= p.length(); i++) {
            String f = p.substring(0, i);
            String l = p.substring(i, p.length());
            list.addAll(permutation2(f + ch + l, up.substring(1)));
        }

        return list;
    }


}
