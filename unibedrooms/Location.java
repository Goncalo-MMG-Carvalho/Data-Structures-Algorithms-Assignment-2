package unibedrooms;

import dataStructures.*;

import java.io.*;

/**
 * An interface representing a location<br>
 * Extends Serializable
 * @see Serializable
 * @author Goncalo Carvalho 61605 gmm.carvalho@gmail.com
 * @author Augusto Mateus 	61626 aj.mateus@campus.fct.unl.pt
 *
 */
public interface Location extends Serializable, Comparable<Location> {
	
	/**
	 * @return The name of the Location
	 */
	ID getLocationName();

	/**
	 * Adds a room to the Location
	 * @param room - room to add
	 */
	void addRoom(Room room);

	/**
	 * @return An Iterator of all the Rooms in the location ordered aphabetically by roomId
	 */
	List<Room> getRooms();

	/**
	 * @return An Iterator of all the Free Rooms in the location ordered aphabetically by roomId
	 */
	List<Room> getFreeRooms();

	/**
	 * Removes a room from the Location
	 * @param room - room to remove
	 */
	void removeRoom(Room room);
}
