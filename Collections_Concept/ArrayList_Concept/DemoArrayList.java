package Collections_Concept.ArrayList_Concept;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class DemoArrayList {
    
    public static void main(String[] args) {
        
        ArrayList<String> batch1 = new ArrayList<>();
        batch1.add("mahesh");
        batch1.add("maneesh");
        batch1.add("dinesh");
        batch1.add("ramesh");


        ArrayList<String> batch2 = new ArrayList<>();
        batch2.add("mahesh");
        batch2.add("dhoni");
        batch2.add("kohli");
        batch2.add("dinesh");

        System.out.println(getCommonNames(batch1, batch2));

        System.out.println(getCommonNamesFast(batch1, batch2));
    
        System.out.println(getCommonNamesFastV2(batch1, batch2));
    
        System.err.println(getCommonNamesSuperFast(batch1, batch2));

    }

    public static ArrayList<String> getCommonNames(ArrayList<String> list1, ArrayList<String> list2)
    {
        ArrayList<String> commonStudents = new ArrayList<>();
        for(String nameList1 : list1)
        {
            if(list2.contains(nameList1))
            {
                commonStudents.add(nameList1);
            }
        }
        return commonStudents;
    }

    public static HashSet<String> getCommonNamesFast(ArrayList<String> list1, ArrayList<String> list2)
    {
        HashSet<String> list1NamesSet = new HashSet<>();

        for(String nameList1 : list1)
        {
            list1NamesSet.add(nameList1.toLowerCase());
        }
        return list1NamesSet;
    }

    public static ArrayList<String> getCommonNamesFastV2(ArrayList<String> list1, ArrayList<String> list2)
    {
        HashSet<String> list1NamesSet = new HashSet<>();
        ArrayList<String> commonStudents = new ArrayList<>();

        for(String nameList1 : list1)
        {
            list1NamesSet.add(nameList1.toLowerCase());
        }

        for(String nameList2 : list2)
        {
            if(list1NamesSet.contains(nameList2.toLowerCase()))
                commonStudents.add(nameList2);
        }
        return commonStudents;
    }

    public static ArrayList<String> getCommonNamesSuperFast(ArrayList<String> list1, ArrayList<String> list2)
    {
        ArrayList<String> commonStudents = new ArrayList<>();

        HashMap<String, Integer> list1HashMap = new HashMap<>();

        for(String list1Name : list1)
        {
            list1HashMap.put(list1Name.toLowerCase(), 1);
        }

        for(String list2Name : list2)
        {
            if(list1HashMap.containsKey(list2Name.toLowerCase()))
            {
                commonStudents.add(list2Name);
            }
        }
        return commonStudents;
    }
}
