package treeAssignment;
import java.util.*;
public class inorder {
	    public static TreeNode buildTree(List<Integer> nodes) {
	        if (nodes == null || nodes.isEmpty() || nodes.get(0) == -1) {
	            return null;
	        }

	        TreeNode root = new TreeNode(nodes.get(0));
	        Queue<TreeNode> queue = new LinkedList<>();
	        queue.offer(root);

	        int i = 1;
	        while (i < nodes.size()) {
	            TreeNode current = queue.poll();

	            if (nodes.get(i) != -1) {
	                current.left = new TreeNode(nodes.get(i));
	                queue.offer(current.left);
	            }
	            i++;

	            if (i < nodes.size() && nodes.get(i) != -1) {
	                current.right = new TreeNode(nodes.get(i));
	                queue.offer(current.right);
	            }
	            i++;
	        }

	        return root;
	    }
	    public int inorder(TreeNode root)
	    { 
	    	ArrayList<Integer> list =new ArrayList();
	    	if(root==null)
        {
            return 0;
        }
        list.add(inorder(root.left));
        list.add(root.val);
        list.add(inorder(root.right));
        return 
    }
	    	

	    public static List<Integer> inorderTraversal(TreeNode root) {
	        ArrayList<Integer> list =new ArrayList();
	        if(root==null)
	        {
	            return null;
	        }
	        list.add(inorderTraversal(root.left));
	        list.add(root.val);
	        list.add(inorderTraversal(root.right));
	        return list;
	    }

	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);
	        String input = scanner.nextLine();
	        String[] inputArr = input.split(" ");
	        List<Integer> nodes = new ArrayList<>();
	        for (String s : inputArr) {
	            nodes.add(Integer.parseInt(s));
	        }

	        TreeNode root = buildTree(nodes);
	        List<Integer> inorderResult = inorderTraversal(root);
	        for (int val : inorderResult) {
	            System.out.print(val + " ");
	        }
	    }
	}


	}


