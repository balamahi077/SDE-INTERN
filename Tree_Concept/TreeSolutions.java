package Tree_Concept;

import java.util.*;

public class TreeSolutions {
    
    public static void main(String[] args) {
        
        TreeNode root = createABinaryNode();

        // treeTraversal(root);

        // System.out.println();
        // System.out.println();
        // int noOfNodes = getCountOfNodes(root);
        // System.out.println("Number of Nodes = " + noOfNodes);

        // System.out.println("No of nodes writting Bad Code = " + getCountBadCode(root));

        // boolean getIsKeyPresent = isKeyPresentInTree(root,90);
        // System.out.println("Key is Present in Tree = " + getIsKeyPresent);






    }

    public static void treeTraversal(TreeNode root)
    {
        System.out.println("----------InOrder---------");
        inOrderPrintTree(root);
        System.out.println();
        
        
        System.out.println();
        System.out.println("----------PreOrder---------");
        preOrderPrintTree(root);
        System.out.println();
        

        System.out.println();
        System.out.println("----------PostOrder---------");
        postOrderPrintTree(root);

    }

    public static TreeNode createABinaryNode()
    {
        TreeNode root = new TreeNode(10);

        //Chilern of Root
        root.left = new TreeNode(20);
        root.right = new TreeNode(30);

        // Second Generation or 2nd level
        // childern of first left child root
        root.left.left = new TreeNode(40);
        root.left.right = new TreeNode(50);

        // childern of first right child root
        root.right.left = new TreeNode(35);
        root.right.right = new TreeNode(45);

        return root;
    }

    public static void printTreeBadCode(TreeNode root)
    {
        System.out.println(root.data);

        System.out.println(root.left.data);
        System.out.println(root.right.data);

        System.out.println(root.left.left.data);
        System.out.println(root.left.right.data);

        System.out.println(root.right.left.data);
        System.out.println(root.right.right.data);
    }

    public static void preOrderPrintTree(TreeNode root)
    {

        if(root == null)
            return;

        System.out.print(" " + root.data);
        preOrderPrintTree(root.left);
        preOrderPrintTree(root.right);
    }

    public static void inOrderPrintTree(TreeNode root)
    {

        if(root == null)
            return;
  
        preOrderPrintTree(root.left);
        System.out.print(" " + root.data); 
        preOrderPrintTree(root.right);
    }

    public static void postOrderPrintTree(TreeNode root)
    {

        if(root == null)
            return;
        
        preOrderPrintTree(root.left);
        preOrderPrintTree(root.right);
        System.out.print(" " + root.data);
    }


    public static int getCountOfNodes(TreeNode root)
    {

        if(root == null)
            return 0;

        int leftSubTreeCount = getCountOfNodes(root.left);
        int rightSubTreeCount = getCountOfNodes(root.right);

        int myOwnCount = 1;
        int TotalNumberOfNodes = myOwnCount + leftSubTreeCount + rightSubTreeCount;

        return TotalNumberOfNodes;
    }

    public static int getCountBadCode(TreeNode root)
    {
        if(root == null) return 0;
        return getCountBadCode(root.left) + getCountBadCode(root.right) + 1;
    }


    public static boolean isKeyPresentInTree(TreeNode root, int key)
    {
        if(root == null)
            return false;

            
        boolean isKeyPresentInLeftSubTree = isKeyPresentInTree(root.left, key);
        boolean isKeyPresentInRightSubTree = isKeyPresentInTree(root.right, key);

        boolean myOwnData = false;
        if(root.data == key)
            myOwnData = true;

        boolean FinalResult = myOwnData || isKeyPresentInLeftSubTree || isKeyPresentInRightSubTree;

        return FinalResult;

    }

    public static int getSumOfAllNodes(TreeNode root)
    {
        if(root == null)
            return 0;

        int sumOfNodes = 0;
        int sumOfLeftSubTree = getSumOfAllNodes(root);
        int sumOfRightSubTree = getSumOfAllNodes(root);

        sumOfNodes = root.data;

        return sumOfNodes;
    }
}
