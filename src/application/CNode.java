package application;

public class CNode<T extends Comparable<T>> {
	private T data;
	private int next;

	public CNode(T data, int next) {
		this.data = data;
		this.next = next;
	}

	public void setData(T data) {
		this.data = data;
	}

	public T getData() {
		return data;
	}

	public int getNext() {
		return next;
	}

	public void setNext(int next) {
		this.next = next;
	}

	public String toString() {
		return "[ " + data + " , " + next + " ]";
	}

	public int compareTo(T o) {
		return data.compareTo(data);
	}

	@Override
	public boolean equals(Object obj) {
		if (obj instanceof CNode) {
			return data.equals(((CNode) obj).data);
		}
		return false;
	}

}
