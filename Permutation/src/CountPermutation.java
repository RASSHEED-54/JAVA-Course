public class CountPermutation {
    public static void main(String[] args) {
        System.out.println(permutationCount("","abc"));
    }
    static int permutationCount(String p, String up){

        if(up.isEmpty()){
            return 1;
        }
        int count = 0;
        char ch = up.charAt(0);

        for (int i = 0; i <= p.length(); i++) {
            String f = p.substring(0, i);
            String l = p.substring(i, p.length());
            count = count + (permutationCount(f + ch + l, up.substring(1)));
        }

        return count;

    }
}
