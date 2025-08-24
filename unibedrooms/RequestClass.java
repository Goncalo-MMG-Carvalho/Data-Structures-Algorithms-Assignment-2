package unibedrooms;

/**
 * Implements the <code>Request</code> interface
 * 
 * @see Request
 * @author Goncalo Carvalho 61605 gmm.carvalho@gmail.com
 * @author Augusto Mateus 	61626 aj.mateus@campus.fct.unl.pt
 */
public class RequestClass implements Request {

	/**
	 * student that made the request
	 * @see Student
	 */
	public Student student;
	
	/**
	 * ID of the room the request was made to
	 */
    public ID roomID;

    /**
	 * Serial Version UID of the Class.
	 */
	static final long serialVersionUID= 0L;

	/**
     * <code>RequestClass</code> constructor
     * @param student - student that made the request
     * @param roomID - Id of the room
     */
    public RequestClass(Student student, ID roomID) {
        this.student = student;
        this.roomID = roomID;
    }

	@Override
    public ID getStudentLogin() {
        return student.getLogin();
    }
    
	@Override
    public ID getRoomID() {
        return roomID;
    }
	
	/**
	 * @return The name of the student that made the Request
	 */
	public String getStudentName() {
		return student.getName();
	}
	
	/**
	 * @return The university of the student that made the request
	 */
	public String getUniversityName() {
		return student.getUniversityName();
	}

	public String toString() {
		return String.format("%s %s %s", getStudentLogin(), getStudentName(), getUniversityName());
	}

}
