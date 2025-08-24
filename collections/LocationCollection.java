package collections;

import dataStructures.*;
import unibedrooms.*;

import java.io.*;

/**
 * <p>
 *  A collection of <code>Location</code> with the necessary methods<br>
 * 	Extends Serializable 
 * </p>
 * A substitute to using the data structures directly as it facilitates change
 * 
 * @author Goncalo Carvalho 61605 gmm.carvalho@gmail.com
 * @author Augusto Mateus 	61626 aj.mateus@campus.fct.unl.pt
 *
 */
public interface LocationCollection extends Serializable {

	/**
	 * Adds a <code>Location</code> to the Collection
	 * @param name - ID of the Location
	 * @param location - Location to add
	 */
    void insert(ID name, Location location);

    /**
     * @param locationName - ID of the Location to find
     * @return The location with the ID <code>locationName</code><br>
     * 		   Or <code>null</code> if such a location isn t found
     */
    Location find(ID locationName);

    /**
     * @return An iterator with all the registered Locations sorted alphabetically
     */
    Iterator<Location> sortedLocations();
}
