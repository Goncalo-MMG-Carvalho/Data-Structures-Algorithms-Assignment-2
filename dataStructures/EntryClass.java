package dataStructures;

/**
 * Entry Implementation
 * 
 * @author Goncalo Carvalho 61605 gmm.carvalho@gmail.com
 * @author Augusto Mateus 	61626 aj.mateus@campus.fct.unl.pt
 *
 * @param <K> Generic type Key, must extend comparable
 * @param <V> Generic type Value 
 */
public class EntryClass<K, V> implements Entry<K, V> {
	
	/**
	 * Serial Version UID of the Class.
	 */
	private static final long serialVersionUID = 0L;
	
	/**
	 * Key of the Entry
	 */
	private K key;
	
	/**
	 * Value of the Entry
	 */
	private V value;
	
	/**
	 * EntryClass constructor
	 * @param key - key of the entry to create
	 * @param value - value of the entry to create
	 */
	public EntryClass(K key, V value) {
		this.key = key;
		this.value = value;
	}
	
	/**
	 * Sets the key of the Entry to <code>newKey</code> and returns the key the entry had before
	 * @param newKey - New Key
	 * @return The key the entry had before
	 */
	public K setKey(K newKey) {
		K oldKey = key;
		key = newKey;
		return oldKey;
	}
	
	/**
	 * Sets the value of the Entry to <code>newValue</code> and returns the value the entry had before
	 * @param newValue - New value
	 * @return The value the entry had before
	 */
	public V setValue(V newValue) {
		V oldValue = value;
		value = newValue;
		return oldValue;
	}

	@Override
	public K getKey() {
		return key;
	}

	@Override
	public V getValue() {
		return value;
	}
}
