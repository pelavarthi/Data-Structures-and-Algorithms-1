// Aditya Sharma
// zjz9xr

import java.util.Arrays;

public class Library {
    private Book [] holdings;

    /** constructor
     *  @param books array with objects of Books
     *  objects are assumed to not be null
     */
    public Library( Book [] books ) {
        setHoldings( books );
    }

    /** accessor for holdings
     * @return array with Book objects
     */
    public Book [] getHoldings( )  {
        Book[] b = new Book[holdings.length];
        for (int i = 0; i < holdings.length; i++) {
            b[i] = holdings[i];
        }
        return b;
    }

    /** mutator for holdings
     *  @param newBooks new Book objects
     */
    public void setHoldings( Book [] newBooks )
    {
        holdings = new Book[newBooks.length];
        for (int i = 0; i < newBooks.length; i++) {
            holdings[i] = newBooks[i];
        }
    }

    /** toString
     * @return all Books, one per line
     */
    public String toString( )
    {
        String returnString = "Books:/n";
        for ( int i = 0; i < holdings.length; i++ )
        {
            returnString += holdings[i] + "/n ";
        }
        returnString += "/n/n";
        return returnString;
    }

    /** equals
     *   @return true if Books in this object are equal to those in
     *   parameter object; false otherwise.
     */
    public boolean equals( Object other )
    {
        if (other == null) { return false; }
        if (other == this) { return true; }
        if (other instanceof Library) {
            Library t = (Library) other;
            if ( holdings.length != t.holdings.length )
                return false;

            Book[] t1 = sort();
            Book[] t2 = t.sort();

            for ( int i = 0; i < holdings.length; i++ )
            {
                if ( !t1[i].equals(t2[i]) )
                    return false;
            }
            return true;
        }
        return false;
    }



    /** countByAuthor
     *  @return   count of the number of books by author
     */
    public int countByAuthor(String author )
    {
        int count = 0;
        for ( Book b : holdings )
            if (b.getAuthor().getName().equalsIgnoreCase(author))
                count ++;

        return count;
    }

    /** sort
     *  @return  array of Book objects sorted in ascending order by title
     *  holdings attribute should remain unchanged
     */
    public Book [] sort( )
    {
        Arrays.sort(holdings);

        return holdings;
    }

    /** find
     * @param name is title of the Book to find in the holdings
     * @return true if Book is in the holdings; false otherwise
     */
    public boolean find ( String name)
    {
        for (int i = 0; i < holdings.length; i++)
            if (holdings[i].getTitle().equalsIgnoreCase(name))
                return true;
        return false;
    }

}