
package atxj.categories.C021Ver2_6;

import java.util.ArrayList;

import atxj.common.AtxjArrayInputStream;
import atxj.common.AtxjArrayOutputStream;
import atxj.common.UapBasedChild;
import atxj.common.UapBasedParent;
import atxj.common.Uap;

/**
 * @brief Class Ci021_220_MetInformation 'Met Information'
 *  Meteorological information.
 * Note:

 */

// TYPE: Compound

public class Ci021_220_MetInformation implements UapBasedChild, UapBasedParent {

    protected UapBasedParent m_parent = null;
    protected int m_frn = 0xff;

    protected Uap m_uap = new Uap(8);

    public final Ci021_220SubfieldWS WS = new Ci021_220SubfieldWS();

    public final Ci021_220SubfieldWD WD = new Ci021_220SubfieldWD();

    public final Ci021_220SubfieldTMP TMP = new Ci021_220SubfieldTMP();

    public final Ci021_220SubfieldTRB TRB = new Ci021_220SubfieldTRB();

    //////////////////////////////////////////////////////////////////////////
    /**
     * @brief class constructor
     *
     */
    public Ci021_220_MetInformation() {

        // Initialize the item to set the UAP
        WS.setUAPFRN( this,0 );
        WD.setUAPFRN( this,1 );
        TMP.setUAPFRN( this,2 );
        TRB.setUAPFRN( this,3 );
        // 7 --> Fx
    }

    //////////////////////////////////////////////////////////////////////////

    /**
     * @brief copy constructor
     *
     */
    public Ci021_220_MetInformation( final Ci021_220_MetInformation other ) {

        // copy the setUAP
        m_uap.set(other.m_uap);

        setUAP();

        // Initialize the item to set the UAP
        WS.setUAPFRN( this,0 );
        WD.setUAPFRN( this,1 );
        TMP.setUAPFRN( this,2 );
        TRB.setUAPFRN( this,3 );
        // 7 --> Fx

        // copy the items
        WS.set(other.WS);
        WD.set(other.WD);
        TMP.set(other.TMP);
        TRB.set(other.TRB);

    }

    //////////////////////////////////////////////////////////////////////////

    /**
     * @brief assignment
     *
     */
    public Ci021_220_MetInformation set( final Ci021_220_MetInformation other ) {

        if ( this == other )
            return this;

        // copy the setUAP
        m_uap.set(other.m_uap);

        setUAP();

        // copy the items
        WS.set(other.WS);
        WD.set(other.WD);
        TMP.set(other.TMP);
        TRB.set(other.TRB);
// COPY_ITEM

        return this;

    }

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

        if ( isEmpty() )
            return 0; // no data available

        int marked_position = output_stream.count();

        if ( m_uap.serialize(output_stream) < 0 ) {
            output_stream.rollback(marked_position);
            return -1;
        }

        if ( isWSSet() ) {
            if ( WS.serialize(output_stream) < 0 ) {
                output_stream.rollback(marked_position);
                return -1;
            }
        }

        if ( isWDSet() ) {
            if ( WD.serialize(output_stream) < 0 ) {
                output_stream.rollback(marked_position);
                return -1;
            }
        }

        if ( isTMPSet() ) {
            if ( TMP.serialize(output_stream) < 0 ) {
                output_stream.rollback(marked_position);
                return -1;
            }
        }

        if ( isTRBSet() ) {
            if ( TRB.serialize(output_stream) < 0 ) {
                output_stream.rollback(marked_position);
                return -1;
            }
        }

        return ( output_stream.count() - marked_position );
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

        int marked_position = input_stream.count();

        clear();

        if ( m_uap.unserialize(input_stream) < 0 ) {
            input_stream.rollback(marked_position);
            return -1;
        }

        // unserialize all the remaining fields

        if ( isWSSet()) {
            if ( WS.unserialize(input_stream) < 0 ) {
                input_stream.rollback(marked_position);
                return -1;
            }
        }

        if ( isWDSet()) {
            if ( WD.unserialize(input_stream) < 0 ) {
                input_stream.rollback(marked_position);
                return -1;
            }
        }

        if ( isTMPSet()) {
            if ( TMP.unserialize(input_stream) < 0 ) {
                input_stream.rollback(marked_position);
                return -1;
            }
        }

        if ( isTRBSet()) {
            if ( TRB.unserialize(input_stream) < 0 ) {
                input_stream.rollback(marked_position);
                return -1;
            }
        }

        // set the presence on the parent UAP
        setUAP();

        // return the number of consumed octets
        return ( input_stream.count() - marked_position );
    }

    //////////////////////////////////////////////////////////////////////////

    public void clear() {
        // clear all the field of the object
        WS.clear();
        WD.clear();
        TMP.clear();
        TRB.clear();

        m_uap.clear();

        if ( m_parent != null )
            m_parent.resetFRN( m_frn );
    }

    //////////////////////////////////////////////////////////////

    public boolean isEmpty() {
        return m_uap.isEmpty();
    }

    //////////////////////////////////////////////////////////////

    public int setUAP() {
        if ( m_parent != null ) {
            if (m_uap.isEmpty())
                m_parent.resetFRN( m_frn );
            else
                m_parent.setFRN( m_frn );
        }
        return 0;
    }

    //////////////////////////////////////////////////////////////

    public static boolean mandatory() {
        return false;
    }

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

    /**
     * @brief return frn (Field Reference Number) of this data item
     */
    @Override
    public int getFRN() {
        return m_frn;
    }

    //////////////////////////////////////////////////////////////
    @Override
    public void setFRN( int frn ) {
        if ( m_uap.isEmpty() && m_parent != null )
            m_parent.setFRN( m_frn );

        m_uap.setPosition( frn );
    }

    //////////////////////////////////////////////////////////////
    @Override
    public void resetFRN( int frn ) {
        m_uap.resetPosition( frn );

        if ( m_uap.isEmpty() && m_parent != null )
            m_parent.resetFRN( m_frn );
    }

    /**
     * @brief return the value of the bit frn in the UAP
     * @param frn Fied Reference Number
     * @return
     *         1: if the item corresponfing to the frn is set
     *         0: not set
     */
    @Override
    public boolean isUAPSet(int frn) {
        return (m_uap.getPosition( frn ) != 0);
    }

//////////////////////////////////////////////////////////////
//////////////////////////////////////////////////////////////
// END PIMPL CLASS
//////////////////////////////////////////////////////////////
//////////////////////////////////////////////////////////////

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Wind Speed
     *
     * @return WS :Wind Speed
     *         Legal value in [0..1]
     */
    public boolean isWSSet() {
        return (m_uap.getPosition( 0 ) != 0);
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Wind Direction
     *
     * @return WD :Wind Direction
     *         Legal value in [0..1]
     */
    public boolean isWDSet() {
        return (m_uap.getPosition( 1 ) != 0);
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Temperature
     *
     * @return TMP :Temperature
     *         Legal value in [0..1]
     */
    public boolean isTMPSet() {
        return (m_uap.getPosition( 2 ) != 0);
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Turbulence
     *
     * @return TRB :Turbulence
     *         Legal value in [0..1]
     */
    public boolean isTRBSet() {
        return (m_uap.getPosition( 3 ) != 0);
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Extension indicator
     *
     * @return FX1 :Extension indicator
     *     0   no extension
     *     1   extension
     *         Legal value in [0..1]
     */
    public boolean isFX1Set() {
        return (m_uap.getPosition( 7 ) != 0);
    }

}
