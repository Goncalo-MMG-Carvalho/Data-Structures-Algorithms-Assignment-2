package collections;

import dataStructures.*;
import unibedrooms.*;


/**
 * Implements the <code>RoomCollection</code> interface
 *
 * @author Goncalo Carvalho 61605 gmm.carvalho@gmail.com
 * @author Augusto Mateus 	61626 aj.mateus@campus.fct.unl.pt
 * @see RoomCollection
 */
public class RoomCollectionClass implements RoomCollection {

	/**
     * data structure that holds the rooms ordered aphabetically by roomId
     *
     * @see dataStructures.Dictionary
     */
    private final Dictionary<ID, Room> rooms;

    /**
     * data structor that holds the rooms and provides a faster way to find them
     */
    private final Dictionary<ID, Room> roomsToFind;
    
    /**
	 * Serial Version UID of the Class.
	 */
    static final long serialVersionUID = 0L;

    /**
     * <code>RoomCollectionClass</code> constructor
     */
    public RoomCollectionClass() {
        rooms = new AVLTree<>();
		roomsToFind = new SepChainHashTable<>();
    }

    @Override
    public void insert(ID roomID, Room room) {
        rooms.insert(roomID, room);
        roomsToFind.insert(roomID, room);
    }

    @Override
    public Room find(ID roomID) {
        return roomsToFind.find(roomID);
    }

    @Override
    public void remove(Room room) {
        rooms.remove(room.getRoomID());
        roomsToFind.remove(room.getRoomID());
    }

    @Override
    public List<Room> roomsById() {
        List<Room> roomList = new DoubleList<>();
        Iterator<Entry<ID, Room>> entryIterator = rooms.iterator();

        while (entryIterator.hasNext()) {
            roomList.addLast(entryIterator.next().getValue());
        }
        return roomList;
    }

    @Override
    public List<Room> freeRoomsSortedById() {
        List<Room> roomList = new DoubleList<>();
        Iterator<Entry<ID, Room>> entryIterator = rooms.iterator();

        while (entryIterator.hasNext()) {
            Room room = entryIterator.next().getValue();
            if (room.isFree())
                roomList.addLast(room);
        }
        return roomList;
    }

}
