package collections;

import dataStructures.*;
import unibedrooms.*;

/**
 * Implements the <code>LocationCollection</code> interface
 *
 * @author Goncalo Carvalho 61605 gmm.carvalho@gmail.com
 * @author Augusto Mateus 	61626 aj.mateus@campus.fct.unl.pt
 * @see LocationCollection
 */
public class LocationCollectionClass implements LocationCollection {

	/**
     * data structure that holds the locations ordered by alphabetical order of the roomIds
     * 
     * @see dataStructures.Dictionary
     */
    private final Dictionary<ID, Location> locations;
    
    /**
     * data structure that holds the locations and providing a faster way to find
     * 
     * @see dataStructures.Dictionary
     */
    private final Dictionary<ID, Location> locationsToFind;

    /**
	 * Serial Version UID of the Class.
	 */
    static final long serialVersionUID = 0L;

    /**
     * <code>LocationCollectionClass</code> Construtor
     */
    public LocationCollectionClass() {
        locations = new AVLTree<>();
        locationsToFind = new SepChainHashTable<>();
    }

    
    @Override
    public void insert(ID name, Location location) {
        locations.insert(name, location);
        locationsToFind.insert(name, location);
    }

    @Override
    public Location find(ID locationName) {
        return locationsToFind.find(locationName);
    }

    @Override
    public Iterator<Location> sortedLocations() {
        List<Location> locationsList = new DoubleList<>();
        Iterator<Entry<ID, Location>> entryIterator = locations.iterator();

        while (entryIterator.hasNext()){
            locationsList.addLast(entryIterator.next().getValue());
        }
        return locationsList.iterator();
    }
}
