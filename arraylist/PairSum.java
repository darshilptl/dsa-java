package arraylist;
import java.util.ArrayList;


public class PairSum {

    // 2 pointer approach
    // find if any pair in a sorted arraylist has a target sum
    public static boolean pariSum1(ArrayList<Integer> list, int target) {

        int lp = 0;
        int rp = list.size() - 1;

        while (lp != rp) {
            if (list.get(lp) + list.get(rp) == target) {
                return true;
            }
            if (list.get(lp) + list.get(rp) < target) {
                lp++;
            } else {
                rp--;
            }
        }
        return false;
    }

    // find if any pair in a sorted and rotated arraylist has a target sum
    public static boolean pairsum2(ArrayList<Integer> list2, int target2) {
        // breaking point
        int bp = -1;
        for (int i = 0; i < list2.size(); i++) {
            if (list2.get(i) > list2.get(i + 1)) {
                bp = i;
                break;
            }
        }

        int lp = bp + 1;
        int rp = bp;
        int n = list2.size();

        while (lp != rp) {
            if (list2.get(lp) + list2.get(rp) == target2) {
                return true;
            }
            if (list2.get(lp) + list2.get(rp) < target2) {
                lp = (lp + 1) % n;
            } else {
                rp = (n + rp - 1) % n;
            }
        }
        return false;
    }

    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>();
        // adding elements in Arraylist = 1,2,3,4,5,6
        for (int i = 1; i <= 6; i++) {
            list.add(i);
        }

        int target = 5;
        System.out.println(pariSum1(list, target));

        ArrayList<Integer> list2 = new ArrayList<>();
        list2.add(11);
        list2.add(15);
        list2.add(6);
        list2.add(8);
        list2.add(9);
        list2.add(10);

        int target2 = 10;
        System.out.println(pairsum2(list2, target2));
    }
}
