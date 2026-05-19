package graphs;

import java.util.LinkedList;

public class client {

	
	public int maxDepth(treenode root) {
        if(root==null)
        {
            return 0;
        }

        int leftcount=maxDepth(root.left)+1;
        int rightcount=maxDepth(root.right)+1;
        if(rightcount>leftcount)
        {
            return rightcount;
        }
        else
        {
            return leftcount;
        }
    }
public int countNodes(treenode root) {
        
        if(root==null)
        {
            return 0;
        }
        int leftnode=countNodes(root.left);
        int rightnode=countNodes(root.right);
        int meranode=leftnode+rightnode+1;
        return meranode;
    }	
	public static void preorder(treenode head)
	{
		if(head==null)
		{
			return ;
		}
		System.out.print(head.data+" ");
		preorder(head.left);
		preorder(head.right);
	}
	
   public static int sum(treenode head)
   {
	   if(head==null)
	   {
		   return 0;
	   }
	   
	   int leftsum=sum(head.left);
	   int rightsum=sum(head.right);
	   int mersum=rightsum+leftsum+head.data;
	   return mersum;
   }
	
	public static void inorder(treenode head)
	{
		if(head==null)
		{
			return ;
		}
		preorder(head.left);
		System.out.print(head.data+" ");
		preorder(head.right);
	}
	public static void postorder(treenode head)
	{
		//neg base case
		if(head==null)
		{
			return ;
		}
		preorder(head.left);
		preorder(head.right);
	
		System.out.print(head.data+" ");
	}	
	public static void print(treenode root,String str)
	{
		//neg base case
		if(root==null)
		{
			return ;
		}
		//pos base case
		if(root.left==null && root.right==null)
		{
			System.out.println(str+root.data);
			return;
		}
		print(root.left,str+root.data);
		print(root.right ,str+root.data);
		
	}
	public static void bfs(treenode root)
	{
		LinkedList<treenode> q=new LinkedList();
		q.add(root);
		while(q.size()>0)
			{
			  treenode rm=q.remove();
			  
			  System.out.print(rm.data+" ");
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
	

	// 1 2 4 -1 -1 5 -1 -1 3 -1 -1
	public static void main(String[] args) {
		// TODO Auto-generated method stub
mytree t=new mytree();
preorder(t.root);
System.out.println();
inorder(t.root);
System.out.println();
postorder(t.root);
String str="";
System.out.println();
print(t.root,str);
System.out.println();
bfs(t.root);
	}

}
