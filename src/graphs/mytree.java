package graphs;

import java.util.LinkedList;
import java.util.Scanner;

public class mytree {

	treenode root=null;
	
	Scanner s= new Scanner(System.in);
	
	mytree()
	{
		//root=build();
		root=buildusingBfs();
	}

	
	private treenode buildusingBfs() {

		LinkedList<treenode> q=new LinkedList();
		int data=s.nextInt();
		treenode root=new treenode(data);
		q.add(root);
		while(q.size()!=0)
		{
			//remove
			treenode rm=q.remove();
			//work
			int leftchild=s.nextInt();
			if(leftchild!=-1)
			{
				treenode left=new treenode(leftchild);
				rm.left=left;
			}
			int rightchild=s.nextInt();
			if(rightchild!=-1)
			{
				treenode right=new treenode(rightchild);
				rm.right=right;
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
		
	}


	private treenode build() {
		int data=s.nextInt();

		if(data==-1)
		{
			return null;
		}
		
		treenode head =new treenode(data);
		head.left=build();
		head.right=build();
		
		
		return head;
		
				

	}
}



	

