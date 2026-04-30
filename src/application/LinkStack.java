package application;

public class LinkStack<T extends Comparable<T>> implements StackInterface<T> {

	private SNode<T> head;

	public LinkStack() {

		head = new SNode<T>();
		head.setNext(head);
	}

	@Override
	public void push(T data) {
		SNode<T> newnode = new SNode<T>();
		newnode.setData(data);
		newnode.setNext(head.getNext());
		head.setNext(newnode);
	}

	@Override
	public T pop() {
		if (isEmpty()) {
			return null;
		}

		T data = head.getNext().getData();
		head.setNext(head.getNext().getNext());
		return data;
	}

	@Override
	public T peek() {
		if (head.getNext() == null) {
			return null;
		}
		return head.getNext().getData();
	}

	@Override
	public boolean isEmpty() {

		return head.getNext() == head;
	}

	@Override
	public void clear() {
		head.setNext(head);

	}

	public int size() {
		int count = 0;
		SNode<T> curr = head.getNext();
		while (curr != head) {
			count++;
			curr = curr.getNext();
		}
		return count;
	}

}
