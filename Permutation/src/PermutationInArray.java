import javax.management.relation.InvalidRelationTypeException;
import java.util.ArrayList;
import java.util.List;

public class PermutationInArray {
    public static void main(String[] args) {
        System.out.println(permutation(new ArrayList<Integer>(), new ArrayList<Integer>(List.of(1,2,3)), new ArrayList<>()));
    }
    static ArrayList<ArrayList<Integer>> permutation(ArrayList<Integer> p, ArrayList<Integer> up, ArrayList<ArrayList<Integer>> ans) {
        if (up.isEmpty()) {
            ans.add(new ArrayList<>(p));          // store a copy
            return ans;
        }

        int first = up.get(0);
        ArrayList<Integer> rest = new ArrayList<>(up.subList(1, up.size()));  // don't mutate up

        for (int i = 0; i <= p.size(); i++) {
            p.add(i, first);                      // choose
            permutation(p, rest, ans);            // explore
            p.remove(i);                          // un-choose (backtrack), removes by index
        }

        return ans;
    }
}
