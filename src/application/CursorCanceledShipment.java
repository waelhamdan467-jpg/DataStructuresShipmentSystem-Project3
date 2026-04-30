package application;

public class CursorCanceledShipment<T extends Comparable<T>> {
	CNode<T>[] cursorArray;
	private static final int numberShipment = 99999;

	// Constructor
	public CursorCanceledShipment() {
		cursorArray = new CNode[numberShipment];
		initialization();
	}

	private void initialization() {
		for (int i = 0; i < cursorArray.length - 1; i++)
			cursorArray[i] = new CNode<>(null, i + 1);
		cursorArray[cursorArray.length - 1] = new CNode<>(null, 0);
	}

	public int malloc() {
		int p = cursorArray[0].getNext();
		cursorArray[0].setNext(cursorArray[p].getNext());
		return p;
	}

	public void free(int p) {
		cursorArray[p].setNext(cursorArray[0].getNext());
		cursorArray[0].setNext(p);
	}

	public boolean isNull(int l) {
		return cursorArray[l] == null;
	}

	public boolean isEmpty(int l) {
		return cursorArray[l].getNext() == 0;
	}

	public boolean isLast(int p) {
		return cursorArray[p].getNext() == 0;
	}

	public int createList() {
		int l = malloc();
		if (l == 0)
			System.out.println("Error: Out of space!!!");
		else
			cursorArray[l] = new CNode<>(null, 0);
		return l;
	}

	// method add the first
	public void insertAtHead(T data, int l) {
		if (isNull(l))
			return;
		int p = malloc();
		if (p != 0) {
			cursorArray[p] = new CNode<>(data, cursorArray[l].getNext());
			cursorArray[l].setNext(p);
		} else {
			System.out.println("Error: Out of space!!!");
		}
	}

	public int findPrevious(T data, int l) {
		while (!isNull(l) && !isEmpty(l)) {
			if (cursorArray[cursorArray[l].getNext()].getData().equals(data))
				return l;
			l = cursorArray[l].getNext();
		}
		return -1;
	}

	public void delete(T data, int l) {
		int p = findPrevious(data, l);
		if (p != -1) {
			int c = cursorArray[p].getNext();
			cursorArray[p].setNext(cursorArray[c].getNext());
			free(c);
		}
	}

	// method add the first
	public void addFirst(T data, int l) {
		if (isNull(l))
			return;
		int p = malloc();
		if (p != 0) {
			cursorArray[p] = new CNode<>(data, cursorArray[l].getNext());
			cursorArray[l].setNext(p);
		} else {
			System.out.println("Error: Out of space!!!");
		}
	}

	public void deleteitem(String data, int l) {
		int prev = l;
		int curr = cursorArray[prev].getNext();

		while (curr != 0) {
			Shipment s = (Shipment) cursorArray[curr].getData();
			if (s.getShipmentID().equalsIgnoreCase(data)) {
				cursorArray[prev].setNext(cursorArray[curr].getNext());
				free(curr);
				return;
			}
			prev = curr;
			curr = cursorArray[curr].getNext();
		}
	}

}
