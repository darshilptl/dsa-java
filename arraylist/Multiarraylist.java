package arraylist;

import java.util.*;

public class Multiarraylist {

    public static void main(String[] args) {

        // Defining Multi-dimensional ArrayList

        ArrayList<ArrayList<Integer>> mainlist = new ArrayList<>();

        ArrayList<Integer> list1 = new ArrayList<>();
        ArrayList<Integer> list2 = new ArrayList<>();
        ArrayList<Integer> list3 = new ArrayList<>();

        // Adding elements in lists
        for (int i = 1; i <= 5; i++) {
            list1.add(i * 1); // 1,2,3,4,5
            list2.add(i * 2); // 2,4,6,8,10
            list3.add(i * 3); // 3,6,9,12,15
        }

        // adding lists into mainlist
        mainlist.add(list1);
        mainlist.add(list2);
        mainlist.add(list3);

        System.out.println(mainlist);


        // nested loops 
        for(int i = 0; i < mainlist.size(); i++){
            ArrayList<Integer> currList = mainlist.get(i);
            for(int j = 0; j < currList.size(); j++){
                System.out.print(currList.get(j) + " ");
            }
            System.out.println();
        }
    }
}
