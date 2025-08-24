package unibedrooms;

import collections.*;
import dataStructures.*;

/**
 * Implements the <code>Location</code> interface
 * @see Location
 * @author Goncalo Carvalho 61605 gmm.carvalho@gmail.com
 * @author Augusto Mateus 	61626 aj.mateus@campus.fct.unl.pt
 *
 */
public class LocationClass implements Location {

	/**
	 * ID of the Location
	 */
	private final ID locationName;
	
	/**
	 * Collection that holds the room of the location
	 */
	private final RoomCollection rooms;
	
	/**
	 * Serial Version UID of the Class.
	 */
	static final long serialVersionUID= 0L;
	
	/**
	 * <code>LocationClass</code> constructor
	 * @param locationName - ID of the location to create
	 */
	public LocationClass(ID locationName) {
		this.locationName = locationName;
		rooms = new RoomCollectionClass();
	}

	public ID getLocationName() {
		return locationName;
	}

	public void addRoom(Room room){
		rooms.insert(room.getRoomID(), room);
	}

	@Override
	public List<Room> getRooms() {
		return rooms.roomsById();
	}

	@Override
	public List<Room> getFreeRooms() {
		return rooms.freeRoomsSortedById();
	}

	@Override
	public void removeRoom(Room room) {
		rooms.remove(room);
	}

	public boolean equals(Object o) {
		
		if(!(o instanceof Location other))
			return false;

		return getLocationName().equals(other.getLocationName());
		
	}

	@Override
	public int compareTo(Location o) {
		return getLocationName().compareTo(o.getLocationName());
	}
}
