
package atxj.categories.C021Ver2_6;

import java.util.ArrayList;

import atxj.common.AtxjArrayInputStream;
import atxj.common.AtxjArrayOutputStream;
import atxj.common.UapBasedChild;
import atxj.common.UapBasedParent;
import atxj.common.Uap;

/**
 * @brief Class Ci021_RE_ReservedExpansionField 'Reserved Expansion Field'
 *  Reserved Expansion Field of ASTERIX Cat 021 (ADS-B Reports), Edition 1.5
 * Note:

 */

// TYPE: Compound

public class Ci021_RE_ReservedExpansionField implements UapBasedChild, UapBasedParent {

    protected UapBasedParent m_parent = null;
    protected int m_frn = 0xff;

    protected Uap m_uap = new Uap(8);

    public final Ci021_RESubfieldBPS BPS = new Ci021_RESubfieldBPS();

    public final Ci021_RESubfieldSelH SelH = new Ci021_RESubfieldSelH();

    public final Ci021_RESubfieldNAV NAV = new Ci021_RESubfieldNAV();

    public final Ci021_RESubfieldGAO GAO = new Ci021_RESubfieldGAO();

    public final Ci021_RESubfieldSGV SGV = new Ci021_RESubfieldSGV();

    public final Ci021_RESubfieldSTA STA = new Ci021_RESubfieldSTA();

    public final Ci021_RESubfieldTNH TNH = new Ci021_RESubfieldTNH();

    public final Ci021_RESubfieldMES MES = new Ci021_RESubfieldMES();

    //////////////////////////////////////////////////////////////////////////
    /**
     * @brief class constructor
     *
     */
    public Ci021_RE_ReservedExpansionField() {

        m_uap.setFixedLength(true);
        // Initialize the item to set the UAP
        BPS.setUAPFRN( this,0 );
        SelH.setUAPFRN( this,1 );
        NAV.setUAPFRN( this,2 );
        GAO.setUAPFRN( this,3 );
        SGV.setUAPFRN( this,4 );
        STA.setUAPFRN( this,5 );
        TNH.setUAPFRN( this,6 );
        MES.setUAPFRN( this,7 );
    }

    //////////////////////////////////////////////////////////////////////////

    /**
     * @brief copy constructor
     *
     */
    public Ci021_RE_ReservedExpansionField( final Ci021_RE_ReservedExpansionField other ) {

        // copy the setUAP
        m_uap.set(other.m_uap);

        setUAP();

        // Initialize the item to set the UAP
        BPS.setUAPFRN( this,0 );
        SelH.setUAPFRN( this,1 );
        NAV.setUAPFRN( this,2 );
        GAO.setUAPFRN( this,3 );
        SGV.setUAPFRN( this,4 );
        STA.setUAPFRN( this,5 );
        TNH.setUAPFRN( this,6 );
        MES.setUAPFRN( this,7 );

        // copy the items
        BPS.set(other.BPS);
        SelH.set(other.SelH);
        NAV.set(other.NAV);
        GAO.set(other.GAO);
        SGV.set(other.SGV);
        STA.set(other.STA);
        TNH.set(other.TNH);
        MES.set(other.MES);

    }

    //////////////////////////////////////////////////////////////////////////

    /**
     * @brief assignment
     *
     */
    public Ci021_RE_ReservedExpansionField set( final Ci021_RE_ReservedExpansionField other ) {

        if ( this == other )
            return this;

        // copy the setUAP
        m_uap.set(other.m_uap);

        setUAP();

        // copy the items
        BPS.set(other.BPS);
        SelH.set(other.SelH);
        NAV.set(other.NAV);
        GAO.set(other.GAO);
        SGV.set(other.SGV);
        STA.set(other.STA);
        TNH.set(other.TNH);
        MES.set(other.MES);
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

        // Make room for the lenght octet (Explicit)
        output_stream.write(0);

        if ( m_uap.serialize(output_stream) < 0 ) {
            output_stream.rollback(marked_position);
            return -1;
        }

        if ( isBPSSet() ) {
            if ( BPS.serialize(output_stream) < 0 ) {
                output_stream.rollback(marked_position);
                return -1;
            }
        }

        if ( isSelHSet() ) {
            if ( SelH.serialize(output_stream) < 0 ) {
                output_stream.rollback(marked_position);
                return -1;
            }
        }

        if ( isNAVSet() ) {
            if ( NAV.serialize(output_stream) < 0 ) {
                output_stream.rollback(marked_position);
                return -1;
            }
        }

        if ( isGAOSet() ) {
            if ( GAO.serialize(output_stream) < 0 ) {
                output_stream.rollback(marked_position);
                return -1;
            }
        }

        if ( isSGVSet() ) {
            if ( SGV.serialize(output_stream) < 0 ) {
                output_stream.rollback(marked_position);
                return -1;
            }
        }

        if ( isSTASet() ) {
            if ( STA.serialize(output_stream) < 0 ) {
                output_stream.rollback(marked_position);
                return -1;
            }
        }

        if ( isTNHSet() ) {
            if ( TNH.serialize(output_stream) < 0 ) {
                output_stream.rollback(marked_position);
                return -1;
            }
        }

        if ( isMESSet() ) {
            if ( MES.serialize(output_stream) < 0 ) {
                output_stream.rollback(marked_position);
                return -1;
            }
        }

        // check the lenght octet (Explicit)
        if ( output_stream.count() - marked_position > 0xff ) {
            output_stream.rollback( marked_position );
            return -1;
        }
        output_stream.writeAt(marked_position, output_stream.count() - marked_position);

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

        // explicit field
        if (marked_position + 1 > input_stream.available())
            return -1;
        int length = input_stream.read();

        if ( m_uap.unserialize(input_stream) < 0 ) {
            input_stream.rollback(marked_position);
            return -1;
        }

        // unserialize all the remaining fields

        if ( isBPSSet()) {
            if ( BPS.unserialize(input_stream) < 0 ) {
                input_stream.rollback(marked_position);
                return -1;
            }
        }

        if ( isSelHSet()) {
            if ( SelH.unserialize(input_stream) < 0 ) {
                input_stream.rollback(marked_position);
                return -1;
            }
        }

        if ( isNAVSet()) {
            if ( NAV.unserialize(input_stream) < 0 ) {
                input_stream.rollback(marked_position);
                return -1;
            }
        }

        if ( isGAOSet()) {
            if ( GAO.unserialize(input_stream) < 0 ) {
                input_stream.rollback(marked_position);
                return -1;
            }
        }

        if ( isSGVSet()) {
            if ( SGV.unserialize(input_stream) < 0 ) {
                input_stream.rollback(marked_position);
                return -1;
            }
        }

        if ( isSTASet()) {
            if ( STA.unserialize(input_stream) < 0 ) {
                input_stream.rollback(marked_position);
                return -1;
            }
        }

        if ( isTNHSet()) {
            if ( TNH.unserialize(input_stream) < 0 ) {
                input_stream.rollback(marked_position);
                return -1;
            }
        }

        if ( isMESSet()) {
            if ( MES.unserialize(input_stream) < 0 ) {
                input_stream.rollback(marked_position);
                return -1;
            }
        }

        // explicit check
        if ( length != ( input_stream.count() - marked_position ) )
            return -1;

        // set the presence on the parent UAP
        setUAP();

        // return the number of consumed octets
        return ( input_stream.count() - marked_position );
    }

    //////////////////////////////////////////////////////////////////////////

    public void clear() {
        // clear all the field of the object
        BPS.clear();
        SelH.clear();
        NAV.clear();
        GAO.clear();
        SGV.clear();
        STA.clear();
        TNH.clear();
        MES.clear();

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
     * @brief getter for Barometric Pressure Setting
     *
     * @return BPS :Barometric Pressure Setting
     *         Legal value in [0..1]
     */
    public boolean isBPSSet() {
        return (m_uap.getPosition( 0 ) != 0);
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Selected Heading
     *
     * @return SelH :Selected Heading
     *         Legal value in [0..1]
     */
    public boolean isSelHSet() {
        return (m_uap.getPosition( 1 ) != 0);
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Navigation Mode
     *
     * @return NAV :Navigation Mode
     *         Legal value in [0..1]
     */
    public boolean isNAVSet() {
        return (m_uap.getPosition( 2 ) != 0);
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for GPS Antenna Offset
     *
     * @return GAO :GPS Antenna Offset
     *         Legal value in [0..1]
     */
    public boolean isGAOSet() {
        return (m_uap.getPosition( 3 ) != 0);
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Surface Ground Vector
     *
     * @return SGV :Surface Ground Vector
     *         Legal value in [0..1]
     */
    public boolean isSGVSet() {
        return (m_uap.getPosition( 4 ) != 0);
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Aircraft Status Information
     *
     * @return STA :Aircraft Status Information
     *         Legal value in [0..1]
     */
    public boolean isSTASet() {
        return (m_uap.getPosition( 5 ) != 0);
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for True North Heading
     *
     * @return TNH :True North Heading
     *         Legal value in [0..1]
     */
    public boolean isTNHSet() {
        return (m_uap.getPosition( 6 ) != 0);
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Military Extended Squitters
     *
     * @return MES :Military Extended Squitters
     *         Legal value in [0..1]
     */
    public boolean isMESSet() {
        return (m_uap.getPosition( 7 ) != 0);
    }

}
