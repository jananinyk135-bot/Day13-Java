class Node{
int data;
Node left;
Node right;
Node(int data){
this.data = data;
}}
class choco{
public static void main(String[] args){
Node root = new Node(10);
root.left = new Node(5);
root.right = new Node(15);
root.left.left = new Node(3);
root.right.right= new Node(7);
System.out.println("Root:"+root.data);
System.out.println("Left child of Root:"+root.left.data);
System.out.println("Right child of Root:"+root.right.data);
