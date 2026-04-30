package application;

// This class used for Link Stack && Link Queue
public class SNode<T extends Comparable<T>> implements Comparable<T> {

	private SNode<T> next;
	private T data;

	public SNode<T> getNext() {
		return next;
	}

	public void setNext(SNode<T> next) {
		this.next = next;
	}

	public T getData() {
		return data;
	}

	public void setData(T data) {
		this.data = data;
	}

	@Override
	public int compareTo(T o) {
		return this.data.compareTo(o);
	}

}
