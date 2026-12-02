package LinkedList_Concept;

public class MergeTwoList {
    
    public static void main(String[] args) {

        Node list1 = null;

        list1 = add(list1, 1);
        list1 = add(list1, 2);
        list1 = add(list1, 4);

        Node list2 = null;

        list2 = add(list2, 1);
        list2 = add(list2, 3);
        list2 = add(list2, 5);
        
        Node getResult = mergeTwoLists(list1, list2);
        

        
        
    }

    public static Node add(Node currentHead, int value)
    {
        Node newNode = new Node();
        newNode.data = value;
        newNode.next = null;

        if(currentHead == null)
        {
            currentHead = newNode;
        }
        else
        {
            Node currentLastNode = currentHead;
            while(currentLastNode.next != null)
            {
                currentLastNode = currentLastNode.next;
            }
            currentLastNode.next = newNode;
        }
        return currentHead;
    }

    public static Node mergeTwoLists(Node list1, Node list2) {

        if(list1 == null)
            return list2;

        if(list2 == null)
            return list1;

        Node result = list1;
        Node current = list2;

        while(list1.next != null && list2.next != null)
        {
            if(list1.data < list2.data)
            {
                result.next = list1;
                list1 = list1.next;
            }
            else if(list1.data > list2.data)
            {
                result.next = current;
                current = current.next;
            }
            else
            {
                result.next = list1;
                list1.next = list1;
            }
        }
        return result;
    }
}
