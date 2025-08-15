/**
 * Simple Student class. Contains first name, last name, and id.
 *
 * @author Briana Morrison
 *
 */public class Student implements Comparable<Student> {

    private String firstName;   // student first name
    private String lastName;    // student last name
    private long ID;            // student identification number, should be unique

    /** default constructor
     */
    public Student() {
        firstName = "";
        lastName = "";
        ID = 0;
    }

    /** specific constructor
     @param fname - first name of student
     @param lname - last name of student
     @param id - identification number of student
     */
    public Student(String fname, String lname, long id) {
        setFirstName(fname);
        setLastName(lname);
        setID(id);
    }

    /** toString method for printing students
     *
     * @return string containing the full name of the student followed by the ID
     */
    @Override
    public String toString() {
        return fullName() + " ID=" + ID;
    }

    /** equals method
     * Two students are equal if their IDs are equal
     * @param o - student to be compared to
     * @return true if current student and parameter student have the same ID, false otherwise
     */
    @Override
    public boolean equals(Object o) {
        if (o == null) return false;
        if (this == o) return true;
        if (o instanceof Student) {
            Student s = (Student) o;
            return (ID == s.ID);
        }
        else
            return false;
    }

    /** hashCode - not used in this assignment
     *
     * @return integer hash value
     */
    @Override
    public int hashCode() {
        int result = firstName.hashCode();
        result = 31 * result + lastName.hashCode();
        result = 31 * result + (int) (ID ^ (ID >>> 32));
        return result;
    }

    /** method to construct full name of student
     *
     * @return student last name followed by a comma followed by student first name
     */
    private String fullName() {
        return lastName + ", " + firstName;
    }

    /** implements natural sorting of students
     * does a case insensitive comparison based on last name followed by first name
     * @param other the object to be compared.
     * @return negative value if current student full name comes before other student full name,
     * 0 if current student full name and other student full name are identical
     * positive value if current student full name comes after other student full name
     */
    public int compareTo (Student other) {
        String full = fullName().toLowerCase();
        String parmFull = other.fullName().toLowerCase();
        return full.compareTo(parmFull);
    }

    /** first Name getter
     *
     * @return first name of student
     */
    public String getFirstName() {
        return firstName;
    }

    /** set first Name
     * if parameter is not null, then assigns it to the student first name attribute
     * @param firstName - first name of student
     */
    public void setFirstName(String firstName) {
        if (firstName != null)
            this.firstName = firstName;
    }

    /** get last Name
     *
     * @return last name of student
     */
    public String getLastName() {
        return lastName;
    }

    /** set last Name
     * if parameter is not null, then assigns it to the student last name attribute
     * @param lastName - last name of student
     */
    public void setLastName(String lastName) {
        if (lastName != null)
            this.lastName = lastName;
    }

    /** get student ID
     *
     * @return student ID
     */
    public long getID() {
        return ID;
    }

    /** set student ID
     * if parameter is greater than 0, set student ID to parameter
     * @param ID - ID number of student
     */
    public void setID(long ID) {
        if (ID > 0)
            this.ID = ID;
    }
}
