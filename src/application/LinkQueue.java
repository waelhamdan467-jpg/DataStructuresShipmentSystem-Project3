package application;

public class LinkQueue<T extends Comparable<T>> implements QueueInterface<T> {

	LinkStack<T> pushStack = new LinkStack<T>();
	LinkStack<T> popStack = new LinkStack<T>();

	@Override
	public void enqueue(T data) {
		pushStack.push(data);
	}

	@Override
	public T dequeue() {
		if (popStack.isEmpty()) {
			while (!pushStack.isEmpty()) {
				popStack.push(pushStack.pop());
			}
		}
		return popStack.pop();

	}

	@Override
	public T getfront() {
		if (popStack.isEmpty()) {
			while (!pushStack.isEmpty()) {
				popStack.push(pushStack.pop());
			}
		}
		return popStack.peek();
	}

	@Override
	public void clear() {
		popStack.clear();
		pushStack.clear();

	}

	@Override
	public boolean isEmpty() {
		return popStack.isEmpty() && pushStack.isEmpty();
	}

	public int size() {
		return pushStack.size() + popStack.size();
	}

}
