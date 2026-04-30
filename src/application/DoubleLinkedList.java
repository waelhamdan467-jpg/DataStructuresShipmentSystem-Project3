package application;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class DoubleLinkedList<T extends Comparable<T>> {

	DNode<T> head;
	DNode<T> dummy = new DNode<>(null);

	public DoubleLinkedList() {
		dummy.setNext(dummy);
		dummy.setPrev(dummy);
		head = dummy;
	}

	public DNode<T> getHead() {
		return head;
	}

	public void setHead(DNode<T> head) {
		this.head = head;
	}

	public DNode<T> getDummy() {
		return dummy;
	}

	public void setDummy(DNode<T> dummy) {
		this.dummy = dummy;
	}

	// method add user not sorted (Add the first)
	public void addFirst(T data) {
		DNode<T> newnode = new DNode<>(data);
		newnode.setNext(dummy.getNext());
		newnode.setPrev(dummy);
		dummy.getNext().setPrev(newnode);
		dummy.setNext(newnode);
	}

	// method to add the last
	public void addLast(T data) {
		DNode<T> newnode = new DNode<>(data);
		newnode.setPrev(dummy.getPrev());
		newnode.setNext(dummy);
		dummy.getPrev().setNext(newnode);
		dummy.setPrev(newnode);
	}

	// method to add item ( sorted )
	public void addSorted(T data) {
		DNode<T> curr = dummy.getNext();
		DNode<T> newnode = new DNode<>(data);

		if (curr == dummy) { // the list is Empty
			newnode.setNext(dummy);
			newnode.setPrev(dummy);
			dummy.setNext(newnode);
			dummy.setPrev(newnode);
			return;
		}

		while (curr != dummy && curr.getData().compareTo(data) < 0) { // Search
			curr = curr.getNext();
		}

		newnode.setNext(curr);
		newnode.setPrev(curr.getPrev());
		curr.getPrev().setNext(newnode);
		curr.setPrev(newnode);
	}

	// method to delete an item
	public boolean delete(T data) {
		DNode<T> curr = dummy.getNext();

		if (data == null)
			return false;

		if (curr == dummy) {
			return false;
		}
		while (curr != dummy) {
			if (curr.getData().compareTo(data) == 0) {
				curr.getPrev().setNext(curr.getNext());
				curr.getNext().setPrev(curr.getPrev());
				return true;
			}
			curr = curr.getNext();
		}
		return false;
	}

	// method to search an item
	public boolean search(T data) {

		DNode<T> curr = dummy.getNext();
		if (data == null) {
			return false;
		}
		if (curr == dummy) { // no node
			return false;
		}
		while (curr != dummy) {
			if (curr.getData().compareTo(data) == 0) {
				return true;
			}
			curr = curr.getNext();
		}
		return false;
	}

	public int length() {
		int size = 0;
		DNode<T> curr = dummy.getNext(); // استخدام dummy بدلاً من head
		while (curr != dummy) {
			size++;
			curr = curr.getNext();
		}
		return size;
	}

	// method to delete all item in the list
	public void clear() {
		dummy.setNext(dummy);
		dummy.setPrev(dummy);
	}

	// method to ( تحويل )move the linked list to Observable List
	public ObservableList<T> tolist() {
		ObservableList<T> userlist = FXCollections.observableArrayList();
		DNode<T> curr = dummy.getNext();
		while (curr != dummy) {
			userlist.add(curr.getData());
			curr = curr.getNext();
		}
		return userlist;
	}

}
