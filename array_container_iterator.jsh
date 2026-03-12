public class ArrayContainerIterator<E> implements Iterator<E> {
	private final ArrayContainer<E> container;
	private int index;
	
	public ArrayContainerIterator (ArrayContainer<E> con) {
		container = con;
		index = 0;
	}
	
	@Override
	public boolean hasNext() {
		return index < container.size();
	}
	
	@Override
	public E next() {
		E elem = container.get(index);
		index = index + 1;
		return elem;
	}
}

