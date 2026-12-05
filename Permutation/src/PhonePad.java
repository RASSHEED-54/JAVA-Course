import java.util.ArrayList;
import java.util.List;

public class PhonePad {
    public static void main(String[] args) {
        System.out.println(letterCombinations("23"));
    }
    static List<String> letterCombinations(String digits) {
        return phonePad("",digits);
    }
    static List<String> phonePad(String p, String up){
        List<String> list = new ArrayList<>();
        int s,e;
        if(up.isEmpty()){
            list.add(p);
            return list;
        }

        if(up.charAt(0) == '7'){
            s = 15;
            e = 19;
        }
        else if(up.charAt(0) == '8'){
            s = 19;
            e = 22;
        }
        else if(up.charAt(0) == '9'){
            s = 22;
            e = 26;
        }
        else{
            int n = (int)(up.charAt(0)-'0');
            s = (n-2)*3;
            e = (n-1)*3;
        }
        for(int i = s; i < e; i++){
            list.addAll(phonePad(p+(char)('a'+i),up.substring(1)));
        }

        return list;
    }

}
