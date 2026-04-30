package application;

public interface StackInterface<T> {

	void push(T data);

	public T pop();

	public T peek();

	public boolean isEmpty();

	public void clear();

}
