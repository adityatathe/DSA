

public class Linkedlist {

	Node head = null;

	public  void insertAtBeginning(int item) {

		Node newNode = new Node(item);

		if (head == null) {
			head = newNode;
			System.out.println("returned from null head");
			return;
		}

		newNode.next = head;
		head = newNode;
		System.out.println("returned after adding at beginning");
		return;

	}
	
	public  void insertAtEnd(int item) {
		//Call the constructor of Node
		Node newNode=new Node(item);
		//-->Check if head is not empty
		if(head==null) {
			head=newNode;
		}
		//make the last node as headnode
		
		Node temp=head;
		while(temp.next!=null) {
			temp=temp.next;
		}
		//Make the next node of head as new node so the node will be added at last
		temp.next=newNode;
		return;
		}
	
		public  void insertAtPosition(int item,int position) {
			Node newNode=new Node(item);
			if(position<0) {
				System.out.println("Invalid Position");
				return;
			}
			if(position==0) {
				newNode.next=head;
				head=newNode;
				return;
			}
			Node temp=head;
			
			for(int i=1;i<position;i++) {
				temp=temp.next;
			}
			//10==>20==>30==>40
			//we have to insert zero at first position/index
			//temp.next==head.next==20
			newNode.next=temp.next;//0==>20//here the temp.next goes after newNode..//newNode==>temp.next..//
			
			temp.next=newNode;//head.next==newNode..//10==>0
			
//			
		return;
				
		}
		
		public void print() {
			Node temp=head;
			while(temp!=null) {
				System.out.print(temp.data+" ==> ");
				temp=temp.next;
			}
		}
		
		public static void main(String[] args) {
			
			Linkedlist list=new Linkedlist();
			list.insertAtBeginning(10);
			list.insertAtEnd(20);
			list.insertAtEnd(30);
			list.insertAtEnd(40);
			list.insertAtPosition(0, 1);
			list.print();
			
			
		}
	
}
