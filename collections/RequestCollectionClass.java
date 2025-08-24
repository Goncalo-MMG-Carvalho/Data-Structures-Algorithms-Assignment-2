package collections;

import dataStructures.*;
import unibedrooms.*;

/**
 * Implements the <code>RequestCollection</code> interface
 *
 * @author Goncalo Carvalho 61605 gmm.carvalho@gmail.com
 * @author Augusto Mateus 	61626 aj.mateus@campus.fct.unl.pt
 * @see RequestCollection
 */
public class RequestCollectionClass implements RequestCollection {

	/**
	 * Serial Version UID of the Class.
	 */
    private static final long serialVersionUID = 0L;
    
    /**
     * data structure that holds the requests ordered by insertion
     *
     * @see dataStructures.List
     */
    private List<Request> requests;

    /**
     * data structure that holds the requests and provides a faster way to find them
     * 
     * @see dataStructures.Dictionary
     */
    private Dictionary<ID, Request> requestsToFind;

    /**
     * <code>RequestCollectionClass</code> constructor
     */
    public RequestCollectionClass() {
        requests = new DoubleList<>();
        requestsToFind = new SepChainHashTable<>();
    }

    @Override
    public void addRequest(Request req) {

        requests.addLast(req);
        requestsToFind.insert(req.getRoomID(), req);
    }

    @Override
    public Request findRequest(ID roomID) {
        return requestsToFind.find(roomID);
    }

    @Override
    public int numberOfRequests() {
        return requests.size();
    }

    @Override
    public Iterator<Request> removeAllRequests() {
        Iterator<Request> tmp = iterator();
        requests = new DoubleList<>();
        requestsToFind = new SepChainHashTable<>();
        return tmp;
    }

    @Override
    public Iterator<Request> iterator() {
        return requests.iterator();
    }

    @Override
    public void removeRequest(Request req) {
        requests.remove(req);
        requestsToFind.remove(req.getRoomID());
    }
}
