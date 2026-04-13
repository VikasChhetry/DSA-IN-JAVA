package Tree;
import java.util.*;
import java.util.LinkedList;
import java.util.Queue;
public class implimentation {
    public static class Node{
        int data;
        Node left;
        Node right;
        public Node(int data){
            this.data= data;
        }
    }
    public static void display(Node root){
        if(root==null) return;
        System.out.print(root.data+" > ");
        if(root.left!=null){
            System.out.print(root.left.data+" , ");
        }
        else{
            System.out.print("null"+" , ");
        }
        if(root.right!=null){
            System.out.print(root.right.data);
        }
        else{
            System.out.print("null");
        }
        System.out.println();

        display(root.left);
        display(root.right);

    }
    //p[r,l,ri]
    public static void pre(Node root){
        if(root==null) return;
        System.out.println(root.data);
        pre(root.left);
        pre(root.right);
    }
    //inorder[l,r,ri]
    public List<Integer> inorder(Node root){
        List<Integer> list  = new ArrayList<>();
        list.addAll(inorder(root.left));
        list.add(root.data);
        list.addAll(inorder(root.right));


        return list;
    }
    //preorder[r,l,ri]
    public List<Integer> preorder(Node root){
        List<Integer> list  = new ArrayList<>();
        list.add(root.data);
        list.addAll(preorder(root.left));
        list.addAll(preorder(root.right));


        return list;
    }
    //postorder[l,ri,r]
    public List<Integer> postorder(Node root){
        List<Integer> list  = new ArrayList<>();
        list.addAll(postorder(root.left));
        list.addAll(postorder(root.right));
        list.add(root.data);


        return list;
    }
    //level order
    public List<List<Integer>> Levelorder(Node root){
        List<List<Integer>> list = new ArrayList<>();
        if(root==null) return list;
        Queue<Node> q  = new LinkedList<>();
        q.add(root);
        while(!q.isEmpty()){
            int size  = q.size();
            List<Integer> level = new ArrayList<>();
            for(int i =0 ;i <size; i++){
                Node node  = q.poll();
                level.add(node.data);

            }


        }
        return list;




    }

    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        int val  = sc.nextInt();
        Node root = new Node(2);
        Node a = new Node(4);
        Node b = new Node(10);
        root.left=a;
        root.right=b;
        Node c = new Node(5);
        Node d = new Node(6);
        a.left=c;
        a.right=d;
        Node f = new Node(11);
        Node e = new Node(8);
        b.right=f;
        b.left=e;
        display(root);
        System.out.println("preorder");
        pre(root);

    }
}
