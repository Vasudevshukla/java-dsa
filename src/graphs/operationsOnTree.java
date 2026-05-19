package graphs;

public class operationsOnTree {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	treenode n1=new treenode(1);
	treenode n2=new treenode(2);
	treenode n3=new treenode(3);
	treenode n4=new treenode(4);
	treenode n5=new treenode(4);
	n1.left=n2;
	n1.right=n3;
	
	n2.left=n4;
	n3.right=n5;
	
	
}
}
