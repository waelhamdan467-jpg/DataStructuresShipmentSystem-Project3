package application;

public interface QueueInterface<T> {

	void enqueue(T data);

	public T dequeue();

	public T getfront();

	public void clear();

	public boolean isEmpty();
}
