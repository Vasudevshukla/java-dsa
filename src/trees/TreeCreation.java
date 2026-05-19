package trees;

import java.util.LinkedList;

public class TreeCreation {

	public  static void preoder(TreeNode root)
	{
		
		if(root==null)
		{
			return ;
		}
		System.out.print(root.val +" ");
		preoder(root.left);
		preoder(root.right);
		return ;
		
	}
	public  static void inoder(TreeNode root)
	{
		
		if(root==null)
		{
			return ;
		}
		inoder(root.left);
		System.out.print(root.val +" ");
		inoder(root.right);
		return ;
		
	}
	public  static void postoder(TreeNode root)
	{
		
		if(root==null)
		{
			return ;
		}
		postoder(root.left);
		postoder(root.right);
		System.out.print(root.val +" ");
		
		return ;
		
	}
	public static void printleadnode(TreeNode root)
	{
		if(root==null)
		{
			return ;
		}
		if(root.left== null && root.right==null)
		{
			System.out.print(root.val+" ");
			return ;
		}
		printleadnode(root.left);
		printleadnode(root.right);
		return ;
		
		
	}
	public static int count(TreeNode root)
	{
		if(root==null)
		{
			return 0;
		}
		else if(root.left==null && root.right==null)
		{
			return 1;
		}
		
		
		int left=count(root.left);
		int right=count(root.right);
		int total=left+right+1;
		return total;
		
	}
	public static int totalsum(TreeNode root)
	{
		if(root==null)
		{
			return 0;
		}
		int leftsum=totalsum(root.left);
		int rightsum=totalsum(root.right);
		int totalsum=leftsum+rightsum+root.val;
		return totalsum;
	}
	public static int  height(TreeNode root)
	{
		if(root==null)
		{
			return 0;
		}
		else if(root.left==null && root.right==null)//this is our neg  base case
		{
			return 1;
		}
		int leftheight=height(root.left);
		int rightheight=height(root.right);
		return Math.max(leftheight, rightheight)+1;
	}
	public static void print(TreeNode root,String str)
	{
		if(root==null)
		{
			
			return ;
		}
		if(root.left==null && root.right==null)	//this is our neg base case	
		{	
			str=str+root.val;
			System.out.println(str);
	    }
		print(root.left,str+root.val);
		print(root.right,str+root.val);
		return;
		
	}
	public static void bsf(TreeNode root)
	{
		LinkedList<TreeNode> q= new LinkedList();
		q.add(root);
		while(q.size()!=0)
		{
			TreeNode rm=q.remove();
			System.out.print(rm.val+" ");
			if(rm.left!=null)
			{
				q.add(rm.left);
			}
			if(rm.right!=null)
			{
				q.add(rm.right);
			}
		}
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		cleint t1=new cleint();
		//1 2 4 -1 -1 5 -1 -1 3 -1 -1
		preoder(t1.root);
		System.out.println();
		inoder(t1.root);
		System.out.println();
		postoder(t1.root);
		System.out.println();
		printleadnode(t1.root);
		System.out.println();
		System.out.println(count(t1.root));
		System.out.println();
		System.out.println(totalsum(t1.root));
		System.out.println();
		System.out.println(height(t1.root));
		System.out.println();
		String str="";
		print(t1.root,str);
		bsf(t1.root);
		
		
		
	}

}
