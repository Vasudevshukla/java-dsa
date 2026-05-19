package trees;

import java.util.LinkedList;
import java.util.Scanner;

public class cleint {
	Scanner s=new Scanner(System.in);
TreeNode root=null;
	
	cleint()
	{
		root = bsf();
		
		}

	private TreeNode bsf() {
		LinkedList<TreeNode> q=new LinkedList();
		System.out.println("enter the root data");
		int data=s.nextInt();
		TreeNode root=new TreeNode(data);
		q.add(root);
		while(q.size()!=0)
		{
			TreeNode rm=q.remove();
			System.out.println("enter the left level");
			int leftdata=s.nextInt();
			if(leftdata!=-1)
			{
				TreeNode leftchild =new TreeNode(leftdata);
				rm.left=leftchild;
				
			}
			System.out.println("enter the next leve");
			int rightdata=s.nextInt();
			if(rightdata!=-1)
			{
				TreeNode rightchild =new TreeNode(rightdata);
				rm.right=rightchild;	
			}
			
			if(rm.left!=null)
			{
				q.add(rm.left);
				
			}
			if(rm.right!=null)
			{
				q.add(rm.right);
				
			}

		}
		
		return root;
	  // root=build();
	}
	

//	private TreeNode build() {
//		
//		int data=s.nextInt();
//		TreeNode root=new TreeNode(data);
//		if(root.val==-1)
//		{
//			return null;
//		}
//		
//		
//		root.left=build();
//		root.right=build();
//		
//		
//		return root;	
//		
//	}
	
}
