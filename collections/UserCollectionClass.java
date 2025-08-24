package collections;

import dataStructures.*;
import exceptions.*;
import unibedrooms.*;

/**
 * Implements the <code>UserCollection</code> interface
 *
 * @author Goncalo Carvalho 61605 gmm.carvalho@gmail.com
 * @author Augusto Mateus 	61626 aj.mateus@campus.fct.unl.pt
 * @see UserCollection
 */
public class UserCollectionClass implements UserCollection {

	/**
     * data structure that holds the students in the Collection by order of insertion
     *
     * @see dataStructures.List
     */
    private final List<Student> students;
    
    /**
     * data structure that holds the managers in the Collection by order of insertion
     *
     * @see dataStructures.List
     */
    private final List<Manager> managers;

    /**
     * data structure that holds all the users in the Collection by alphabetical order of login
     * @see dataStructures.Dictionary
     */
    private Dictionary<ID, User> users;

    /**
	 * Serial Version UID of the Class.
	 */
    static final long serialVersionUID = 0L;

    /**
     * <code>UserCollectionClass</code> constructor
     */
    public UserCollectionClass() {
        students = new DoubleList<>();
        managers = new DoubleList<>();
        users = new SepChainHashTable<>();
    }

    @Override
    public void addStudent(ID login, Student student) throws UserAlreadyExistsException {

        if (findUser(login) == null) {
            students.addLast(student);
            users.insert(login, student);
        } else
            throw new UserAlreadyExistsException();
    }

    @Override
    public Student findStudent(ID studentLogin) throws StudentDoesntExistException {

        User student = findUser(studentLogin);

        if (student == null || !(student instanceof Student))
            throw new StudentDoesntExistException();

        return (Student) student;
    }

    @Override
    public void addManager(ID login, Manager manager) throws UserAlreadyExistsException {

        if (findUser(login) == null) {
            managers.addLast(manager);
            users.insert(login, manager);
        }
        else
            throw new UserAlreadyExistsException();
    }

    @Override
    public Manager findManager(ID managerLogin) throws ManagerDoesntExistException {

        User manager = findUser(managerLogin);

        if (manager == null || !(manager instanceof Manager))
            throw new ManagerDoesntExistException();

        return (Manager) manager;

    }

    /**
     * Finds a User with the ID <code>login</code>
     * @param login - login of the user to find
     * @return Returns the User with the said login<br>
     * Or<br>
     * Returns <code>null</code> if that user wasnt found
     * @see User
     */
    private User findUser(ID login) {
        return users.find(login);
    }
}
