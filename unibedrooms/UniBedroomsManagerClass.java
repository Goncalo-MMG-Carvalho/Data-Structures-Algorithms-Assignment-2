package unibedrooms;

import collections.*;
import dataStructures.*;
import exceptions.*;

/**
 * Implements the <code>UniBedroomsManager</code> interface
 *
 * @author Goncalo Carvalho 61605 gmm.carvalho@gmail.com
 * @author Augusto Mateus 	61626 aj.mateus@campus.fct.unl.pt
 * @see UniBedroomsManager
 */
public class UniBedroomsManagerClass implements UniBedroomsManager {

    /**
     * Collection that holds the <code>User</code>s
     */
    private final UserCollection users;
    
    /**
     * Collection that holds the <code>Room</code>s
     */
    private final RoomCollection rooms;

    /**
     * Collection that holds the <code>Location</code>s
     */
    private final LocationCollection locations;

    /**
	 * Serial Version UID of the Class.
	 */
    static final long serialVersionUID = 0L;

    /**
     * <code>UniBedroomsManagerClass</code> constructor
     *
     * @see UniBedroomsManagerClass
     */
    public UniBedroomsManagerClass() {
        users = new UserCollectionClass();
        rooms = new RoomCollectionClass();
        locations = new LocationCollectionClass();
    }

    @Override
    public void createStudent(String studentLogin, String studentName, int age,
                              String locationName, String universityName) throws UserAlreadyExistsException {

        ID id = new ID(studentLogin);
        users.addStudent(id, new StudentClass(id, studentName, age, locationName, universityName));
    }

    /**
     * Searches for a location with ID <code>locationName</code> and returns it. If none is found,
     * then creates a new location and returns it
     * @param locationName - Name of the location to search for
     * @return A location named <code>locationName</code> and returns it<br> 
     * If none is found, then creates a new location and returns it
     */
    private Location getLocation(String locationName) {
        ID id = new ID(locationName);
        Location location = locations.find(id);

        if (location == null) {
            location = new LocationClass(id);
            locations.insert(id, location);
        }
        return location;
    }

    @Override
    public String getStudentInfo(String studentLogin) throws StudentDoesntExistException {
        Student user = users.findStudent(new ID(studentLogin));
        return user.toString();
    }

    @Override
    public void createManager(String managerLogin, String managerName, String universityName) throws UserAlreadyExistsException {
        ID id = new ID(managerLogin);
        users.addManager(id, new ManagerClass(id, managerName, universityName));
    }

    @Override
    public String getManagerInfo(String managerLogin) throws ManagerDoesntExistException {
        Manager user = users.findManager(new ID(managerLogin));
        return user.toString();
    }

    @Override
    public void createRoom(String roomCode, String managerLogin, String residenceName, String universityName,
                           String locationName, int floor, String roomDescription) throws RoomAlreadyExistsException,
            ManagerDoesntExistException, DifferentUniversityExeption {

        ID roomID = new ID(roomCode);
        ID managerID = new ID(managerLogin);

        Room room = rooms.find(roomID);
        if (room != null)
            throw new RoomAlreadyExistsException();

        Manager manager = users.findManager(managerID);

        if (!manager.getUniversityName().equals(universityName))
            throw new DifferentUniversityExeption();

        Location location = getLocation(locationName);
        Room newRoom = new RoomClass(roomID, residenceName, managerID, universityName, location, floor, roomDescription);
        rooms.insert(roomID, newRoom);
        location.addRoom(newRoom);
    }

    @Override
    public String getRoomInfo(String roomCode) throws RoomDoesntExistException {

        ID roomID = new ID(roomCode);
        Room room = rooms.find(roomID);

        if (room == null)
            throw new RoomDoesntExistException();

        return room.toString();
    }

    @Override
    public void changeRoomState(String roomCode, String managerLogin, String roomStatus)
            throws DifferentManagerException, RoomDoesntExistException, ActiveRequestsException {

        ID roomID = new ID(roomCode);
        Room room = rooms.find(roomID);

        if (room == null)
            throw new RoomDoesntExistException();

        if (!room.getManagerLogin().equals(new ID(managerLogin)))
            throw new DifferentManagerException();

        if (roomStatus.equals(Room.OCUPIED) && room.hasRequests())
            throw new ActiveRequestsException();

        room.changeState(roomStatus);
    }

    @Override
    public void removeRoom(String roomCode, String managerLogin)
            throws RoomDoesntExistException, DifferentManagerException, ActiveRequestsException {

        ID roomID = new ID(roomCode);
        Room room = rooms.find(roomID);

        if (room == null)
            throw new RoomDoesntExistException();

        if (!room.getManagerLogin().equals(new ID(managerLogin)))
            throw new DifferentManagerException();

        if (room.hasRequests())
            throw new ActiveRequestsException();

        rooms.remove(room);
        locations.find(room.getLocationName()).removeRoom(room);
    }

    @Override
    public void createRequest(String studentLogin, String roomCode)
            throws StudentDoesntExistException, ExceededNumberOfRequestsException,
            RoomDoesntExistException, RoomIsOcupiedException, RequestAlreadyExistsException {

        ID roomID = new ID(roomCode);

        Student student = users.findStudent(new ID(studentLogin));

        if (student.numberOfRequests() >= Student.MAXNUMREQ) //check if student has too many requests
            throw new ExceededNumberOfRequestsException();

        Request req = new RequestClass(student, roomID); //Create a request

        Room room = rooms.find(roomID);

        if (room == null)
            throw new RoomDoesntExistException();

        if (!room.isFree()) // if the room is free to use
            throw new RoomIsOcupiedException();

        if (student.hasRequestToRoom(roomID)) // if the student already made a request to room roomCode
            throw new RequestAlreadyExistsException();

        student.addRequest(req);    // add the request to the student
        room.addRequest(req);    // add the request to the room
    }

    @Override
    public void acceptRequest(String roomCode, String managerLogin, String studentLogin)
            throws RoomDoesntExistException, StudentDoesntExistException, DifferentManagerException, RequestDoesntExistException {

        ID roomID = new ID(roomCode);
        Room room = rooms.find(roomID);

        if (room == null)
            throw new RoomDoesntExistException();

        if (!room.getManagerLogin().equals(new ID(managerLogin)))
            throw new DifferentManagerException();

        Student student = users.findStudent(new ID(studentLogin));

        if (!student.hasRequestToRoom(roomID))
            throw new RequestDoesntExistException();

        room.occupyRoom();
        Iterator<Request> requestIt = student.removeAllRequests(); // remover as candidaturas deste estudante aos varios quartos
        while (requestIt.hasNext()) {    // remover as candidatura tb dos quartos

            Request req = requestIt.next();
            Room tmpRoom = rooms.find(req.getRoomID());
            tmpRoom.removeRequest(req);
        }

        requestIt = room.removeAllRequests();    // remover todas as candidatura a este quarto
        while (requestIt.hasNext()) {            // remover as candidatura tb dos estudantes

            Request req = requestIt.next();
            student = users.findStudent(req.getStudentLogin());
            student.removeRequest(req);
        }
    }

    @Override
    public Iterator<Request> listRoomRequests(String roomCode, String managerLogin)
            throws RoomDoesntExistException, DifferentManagerException, NoRequestsException {

        ID roomID = new ID(roomCode);

        Room room = rooms.find(roomID);
        if (room == null)
            throw new RoomDoesntExistException();

        if (!room.getManagerLogin().equals(new ID(managerLogin)))
            throw new DifferentManagerException();

        Iterator<Request> it = room.listRoomRequests();
        if (!it.hasNext())
            throw new NoRequestsException();

        return it;
    }

    @Override
    public Iterator<Room> listAllRooms() {

        Iterator<Location> it = locations.sortedLocations();
        DoubleList<Room> finalList = new DoubleList<>();

        while (it.hasNext()) {
            finalList.append((DoubleList<Room>) it.next().getRooms());
        }
        return finalList.iterator();
    }

    @Override
    public Iterator<Room> listAllFreeRoomsInLocation(String locationName) {
        Location location = locations.find(new ID(locationName));
        if (location == null) {
            List<Room> list = new DoubleList<>();
            return list.iterator();
        }
        return location.getFreeRooms().iterator();
    }

}
