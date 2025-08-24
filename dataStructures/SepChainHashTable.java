package dataStructures;  

/**
 * Separate Chaining Hash table implementation
 * @author AED  Team
 * @version 1.0
 * @param <K> Generic Key, must extend comparable
 * @param <V> Generic Value 
 */

public class SepChainHashTable<K extends Comparable<K>, V> 
    extends HashTable<K,V> 
{ 
	/**
	 * Serial Version UID of the Class.
	 */
    static final long serialVersionUID = 0L;

	/**
	 * The array of dictionaries.
	 */
    protected Dictionary<K,V>[] table;


    /**
     * Constructor of an empty separate chaining hash table,
     * with the specified initial capacity.
     * Each position of the array is initialized to a new ordered list
     * maxSize is initialized to the capacity.
     * @param capacity defines the table capacity.
     */
    @SuppressWarnings("unchecked")
    public SepChainHashTable( int capacity )
    {
        int arraySize = HashTable.nextPrime((int) (1.1 * capacity));
        // Compiler gives a warning.
        table = (Dictionary<K,V>[]) new Dictionary[arraySize];
        for ( int i = 0; i < arraySize; i++ )
            //TODO: Original comentado para nao dar erro de compilacao.
            table[i] = new OrderedDoubleList<K,V>();
            //table[i] = null;
        maxSize = capacity;
        currentSize = 0;
    }                                      


    public SepChainHashTable( )
    {
        this(DEFAULT_CAPACITY);
    }                                                                

    /**
     * Returns the hash value of the specified key.
     * @param key to be encoded
     * @return hash value of the specified key
     */
    protected int hash( K key )
    {
        return Math.abs( key.hashCode() ) % table.length;
    }

    @Override
    public V find( K key )
    {
        return table[ this.hash(key) ].find(key);
    }

    @Override
    public V insert( K key, V value )
    {
        if ( this.isFull() )
            //TODO: left as an exercise.
        	//Original commented, to compile.
            this.rehash();
        
        //TODO: Left as an exercise. FEITO
        V oldValue = table[this.hash(key)].insert(key, value);
		if (oldValue == null)
			currentSize++;
		return oldValue;
    }


	private void rehash() {
		Iterator<Entry<K, V>> oldTableIterator = this.iterator();
		SepChainHashTable<K, V> newSepChain = new SepChainHashTable<K, V>(2 * this.table.length);
		
		//The newSepChainHashTable rehashes when I insert the old elements in it
		while (oldTableIterator.hasNext()) {
			Entry<K, V> entry = oldTableIterator.next();
			newSepChain.insert(entry.getKey(), entry.getValue());
		}
		
		// Replace the old variables for new ones
		this.table = newSepChain.table;
		this.currentSize = newSepChain.currentSize;
		this.maxSize = newSepChain.maxSize;
		
	}


	@Override
    public V remove( K key )
    {
        //TODO: Left as an exercise. FEITO
		V removed = table[this.hash(key)].remove(key);
		if (removed != null)
			currentSize--;
		return removed;
    }

    @Override
    public Iterator<Entry<K,V>> iterator( )
    {
        //TODO: Left as an exercise. FEITO
        return new HashTableIterator<K, V>(table);
    } 
}
































