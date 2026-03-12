public class ArrayContainer<E> {
	private final ArrayList<E> data;
	
	public ArrayContainer () {
		data = new ArrayList<>();
	}
	
	public void add (E elem) {
		data.add(elem);
	}
	
	public E get (int pos) {
		return data.get(pos);
	}
	
	public int size () {
		return data.size();
	}
}
