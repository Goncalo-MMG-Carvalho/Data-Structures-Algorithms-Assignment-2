package dataStructures;

/**
 * HashTable Iterator, implements Iterator
 * 
 * @author Goncalo Carvalho 61605 gmm.carvalho@gmail.com
 * @author Augusto Mateus 	61626 aj.mateus@campus.fct.unl.pt
 *
 * @param <K> Generic type Key
 * @param <V> Generic type Value 
 * 
 * @see Iterator
 */
public class HashTableIterator<K, V> implements Iterator<Entry<K, V>> {

	/**
	 * Serial Version UID of the Class 
	 */
	private static final long serialVersionUID = 0L;

	/**
	 * array of dictionaries to iterate through 
	 */
	private Dictionary<K, V> table[];

	/**
	 * Iterator being used at the moment
	 */
	private Iterator<Entry<K, V>> it;

	/**
	 * index of the next array to iterate.
	 */
	private int nextIndex;

	/**
	 * HashTableIterator constructor
	 * 
	 * @param table, table to be iterated.
	 */
	public HashTableIterator(Dictionary<K, V> table[]) {
		this.table = table;
		this.rewind();
	}
	
	@Override
	public boolean hasNext() {
		if(!it.hasNext()) {
			while(!it.hasNext() && nextIndex < table.length) {
				it = table[nextIndex++].iterator();
			}
		}
		return it.hasNext();
	}

	@Override
	public Entry<K, V> next() throws NoSuchElementException {
		return it.next();
	}

	@Override
	public void rewind() {
		nextIndex = 0;
		it = table[nextIndex++].iterator();
	}

}
