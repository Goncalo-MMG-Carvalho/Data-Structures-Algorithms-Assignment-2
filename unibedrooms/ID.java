package unibedrooms;

import java.io.*;

/**
 * A class representing an ID and its necessary methods
 * Extends Serializable and Comparable
 * @see Serializable
 * @see Comparable
 * @author Goncalo Carvalho 61605 gmm.carvalho@gmail.com
 * @author Augusto Mateus 	61626 aj.mateus@campus.fct.unl.pt
 */
public final class ID implements Serializable, Comparable<ID>{

	/**
	 * Serial Version UID of the Class.
	 */
    static final long serialVersionUID = 0L;

    /**
     * Original represents the string that waas inputed when using the constructor<br>
     * Canonical represents original in lowerCase to facilitate compareTo and equals
     */
    private final String original, canonical;

    /**
     * <code>ID</code> constructor
     * @param original
     */
    public ID(String original) {
        this.original = original;
        this.canonical = original.toLowerCase();
    }

    public boolean equals(Object other) {
        return other instanceof ID && ((ID) other).canonical.equals(canonical);
    }

    public int hashCode() {
        return canonical.hashCode();
    }

    public String toString() {
        return original;
    }

    public int compareTo(ID other) {
        return canonical.compareTo(other.canonical);
    }
}