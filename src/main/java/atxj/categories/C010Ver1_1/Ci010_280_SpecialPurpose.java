
// TYPE: Repetitive

package atxj.categories.C010Ver1_1;

import java.util.ArrayList;

import atxj.common.AtxjArrayInputStream;
import atxj.common.AtxjArrayOutputStream;
import atxj.common.UapBasedChild;
import atxj.common.UapBasedParent;

/**
 * @brief Class Ci010_280_SpecialPurpose 'Special Purpose'
 *  Special information
 * Note:

 */

public class Ci010_280_SpecialPurpose implements UapBasedChild<Ci010_280_SpecialPurpose> {

    protected UapBasedParent m_parent = null;
    protected int m_frn = 0xff;

    protected ArrayList<Ci010_280_SpecialPurposeRepetition> m_array = new ArrayList<Ci010_280_SpecialPurposeRepetition>();

    //////////////////////////////////////////////////////////////////////////
    /**
     * @brief class constructor
     *
     */
    public Ci010_280_SpecialPurpose() {
    }

    //////////////////////////////////////////////////////////////////////////

    /**
     * @brief copy constructor
     *
     */
    public Ci010_280_SpecialPurpose( final Ci010_280_SpecialPurpose other ) {

        for ( Ci010_280_SpecialPurposeRepetition inx : other.m_array )
            m_array.add( new Ci010_280_SpecialPurposeRepetition(inx) );
    }

    //////////////////////////////////////////////////////////////////////////

    /**
     * @brief assignment
     *
     */
    public Ci010_280_SpecialPurpose set( final Ci010_280_SpecialPurpose other ) {
        if ( this == other )
            return this;

        clear();

        for ( Ci010_280_SpecialPurposeRepetition inx : other.m_array )
            m_array.add( new Ci010_280_SpecialPurposeRepetition(inx) );

        if (m_parent != null) {
            if (isEmpty())
                m_parent.resetFRN(m_frn);
            else
                m_parent.setFRN(m_frn);
        }

        return this;
    }

    //////////////////////////////////////////////////////////////

    public void clear() {
        m_array.clear();
        if ( m_parent != null )
            m_parent.resetFRN( m_frn );
    }

    //////////////////////////////////////////////////////////////////////////

    /**
     * @brief write the class data into an output string
     *
     * @param output_stream: string where the object shall written to
     *
     * @return
     *         0 ok
     *         -1 max_length reached writing the output string
     */
    public int serialize( AtxjArrayOutputStream output_stream ) {

        int marked_position = output_stream.count();

        if ( output_stream.available() < 1 )
            return -1;

        if (isEmpty())
            return 0;

        output_stream.write(m_array.size());

        for ( int inx = 0; inx < m_array.size(); ++inx ) {
            if ( m_array.get(inx).serialize( output_stream ) < 0 ) {
                // no space left ==> rollback
                output_stream.rollback( marked_position );
                return -1;
            }
        }

        return ( output_stream.count() - marked_position );
    }

    public boolean isUAPSetOrEmpty(int frn) {
        if (m_parent == null)
            return true;
        else
            return m_parent.isUAPSet(frn);
    }

    //////////////////////////////////////////////////////////////////////////

    /**
     * @brief read the class data from an input string
     *
     * @param input_stream:     string containing the input data
     *
     * @return
     *          >=0        : number of bytes red from the input stream
     *         -1 Overflow: reached the end of input string
     */
    public int unserialize( AtxjArrayInputStream input_stream ) {

        if (!isUAPSetOrEmpty(m_frn))
            return 0;

        int marked_position = input_stream.count();

        clear();

        int repetitions = input_stream.read();

        if (repetitions < 0) {
            // no space left ==> rollback
            input_stream.rollback(marked_position);
            return -1; // error: read overflow
        }

        for ( int inx = 0; inx < repetitions; inx++ ) {
            Ci010_280_SpecialPurposeRepetition tmp = new Ci010_280_SpecialPurposeRepetition();
            if ( tmp.unserialize( input_stream ) < 0 ) {
                // no space left ==> rollback
                input_stream.rollback(marked_position);
                return -1; // overflow: no more data
            }
            m_array.add( tmp );
        }

        if (!isEmpty()) {
            if (m_parent != null)
                m_parent.setFRN(m_frn);
        }

        return ( input_stream.count() - marked_position );
    }

    //////////////////////////////////////////////////////////////////////////

    public boolean isEmpty() {
        return (m_array.size() == 0);
    }

    //////////////////////////////////////////////////////////////

    /**
     * @brief set the parent and the frn (Field Reference Number)
     *        of this data item into the UAP of the parent object
     *
     * @param parent object that has a UAP
     * @param frn    index inside the UAP of the parent
     */
    @Override
    public void setUAPFRN(UapBasedParent parent, int frn) {
        m_parent = parent;
        m_frn = frn;
    }

    //////////////////////////////////////////////////////////////

    // std::string to_string( int ident_chars )
    // {
    //	std::string to_be_written;
    //	std::string identation( ident_chars * 3, ' ' );
    //
    //	// to_be_written += identation + "280, Special Purpose\n";
// identation += "   ";

    //
    //	to_be_written += identation + "Repetitions: " + std::to_string( m_array.size() ) + "\n";
    //
    //	int counter = 1;
    //	for ( Ci010_280_SpecialPurposeRepetition inx : m_array )
    //	{
    //	to_be_written += identation + "   #" + std::to_string( counter++ ) + "\n";
    //	to_be_written += inx.to_string( ident_chars + 1 );
    //	}
    //
    //	return to_be_written;
    // }

    //////////////////////////////////////////////////////////////////////////

    public int add(final Ci010_280_SpecialPurposeRepetition data) {

        if (m_array.size() < 255) {
            m_array.add( new Ci010_280_SpecialPurposeRepetition(data) );

            if (m_array.size() == 1 && m_parent != null)
                m_parent.setFRN(m_frn);
            return 0;
        } else
            return -2;
    }

    //////////////////////////////////////////////////////////////////////////

    public int getRepetitions() {
        return m_array.size();
    }

    //////////////////////////////////////////////////////////////////////////

    public Ci010_280_SpecialPurposeRepetition get( int inx ) {
        if ( inx < m_array.size() )
            return new Ci010_280_SpecialPurposeRepetition(m_array.get(inx));
        else
            return null;
    }

    //////////////////////////////////////////////////////////////

    public static boolean mandatory() {
        return false;
    }
}
