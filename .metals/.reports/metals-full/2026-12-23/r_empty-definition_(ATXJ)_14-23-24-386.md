error id: file:///C:/Users/srosat/documents2/java/ATXJ/src/main/java/atxj/categories/C021Ver2_6/Ci021_RESubfieldMES.java:
file:///C:/Users/srosat/documents2/java/ATXJ/src/main/java/atxj/categories/C021Ver2_6/Ci021_RESubfieldMES.java
empty definition using pc, found symbol in pc: 
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 8562
uri: file:///C:/Users/srosat/documents2/java/ATXJ/src/main/java/atxj/categories/C021Ver2_6/Ci021_RESubfieldMES.java
text:
```scala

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

public class Ci021_RESubfieldMES implements UapBasedChild, UapBasedParent {

    protected UapBasedParent m_parent = null;
    protected int m_frn = 0xff;

    protected Uap m_uap = new Uap(8);

    public final Ci021_RESubfieldSUM SUM = new Ci021_RESubfieldSUM();

    public final Ci021_RESubfieldPNO PNO = new Ci021_RESubfieldPNO();

    public final Ci021_RESubfieldEM1 EM1 = new Ci021_RESubfieldEM1();

    public final Ci021_RESubfieldXP XP = new Ci021_RESubfieldXP();

    public final Ci021_RESubfieldFOM FOM = new Ci021_RESubfieldFOM();

    public final Ci021_RESubfieldM2 M2 = new Ci021_RESubfieldM2();

    //////////////////////////////////////////////////////////////////////////
    /**
     * @brief class constructor
     *
     */
    public Ci021_RESubfieldMES() {

        // Initialize the item to set the UAP
        SUM.setUAPFRN( this,0 );
        PNO.setUAPFRN( this,1 );
        EM1.setUAPFRN( this,2 );
        XP.setUAPFRN( this,3 );
        FOM.setUAPFRN( this,4 );
        M2.setUAPFRN( this,5 );
        // 7 --> Fx
    }

    //////////////////////////////////////////////////////////////////////////

    /**
     * @brief copy constructor
     *
     */
    public Ci021_RESubfieldMES( final Ci021_RESubfieldMES other ) {

        // copy the setUAP
        m_uap.set(other.m_uap);

        setUAP();

        // Initialize the item to set the UAP
        SUM.setUAPFRN( this,0 );
        PNO.setUAPFRN( this,1 );
        EM1.setUAPFRN( this,2 );
        XP.setUAPFRN( this,3 );
        FOM.setUAPFRN( this,4 );
        M2.setUAPFRN( this,5 );
        // 7 --> Fx

        // copy the items
        SUM.set(other.SUM);
        PNO.set(other.PNO);
        EM1.set(other.EM1);
        XP.set(other.XP);
        FOM.set(other.FOM);
        M2.set(other.M2);

    }

    //////////////////////////////////////////////////////////////////////////

    /**
     * @brief assignment
     *
     */
    public Ci021_RESubfieldMES set( final Ci021_RESubfieldMES other ) {

        if ( this == other )
            return this;

        // copy the setUAP
        m_uap.set(other.m_uap);

        setUAP();

        // copy the items
        SUM.set(other.SUM);
        PNO.set(other.PNO);
        EM1.set(other.EM1);
        XP.set(other.XP);
        FOM.set(other.FOM);
        M2.set(other.M2);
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

        if ( isSUMSet() ) {
            if ( SUM.serialize(output_stream) < 0 ) {
                output_stream.rollback(marked_position);
                return -1;
            }
        }

        if ( isPNOSet() ) {
            if ( PNO.serialize(output_stream) < 0 ) {
                output_stream.rollback(marked_position);
                return -1;
            }
        }

        if ( isEM1Set() ) {
            if ( EM1.serialize(output_stream) < 0 ) {
                output_stream.rollback(marked_position);
                return -1;
            }
        }

        if ( isXPSet() ) {
            if ( XP.serialize(output_stream) < 0 ) {
                output_stream.rollback(marked_position);
                return -1;
            }
        }

        if ( isFOMSet() ) {
            if ( FOM.serialize(output_stream) < 0 ) {
                output_stream.rollback(marked_position);
                return -1;
            }
        }

        if ( isM2Set() ) {
            if ( M2.serialize(output_stream) < 0 ) {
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

        if ( isSUMSet()) {
            if ( SUM.unserialize(input_stream) < 0 ) {
                input_stream.rollback(marked_position);
                return -1;
            }
        }

        if ( isPNOSet()) {
            if ( PNO.unserialize(input_stream) < 0 ) {
                input_stream.rollback(marked_position);
                return -1;
            }
        }

        if ( isEM1Set()) {
            if ( EM1.unserialize(input_stream) < 0 ) {
                input_stream.rollback(marked_position);
                return -1;
            }
        }

        if ( isXPSet()) {
            if ( XP.unserialize(input_stream) < 0 ) {
                input_stream.rollback(marked_position);
                return -1;
            }
        }

        if ( isFOMSet()) {
            if ( FOM.unserialize(input_stream) < 0 ) {
                input_stream.rollback(marked_position);
                return -1;
            }
        }

        if ( isM2Set()) {
            if ( M2.unserialize(input_stream) < 0 ) {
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
        SUM.clear();
        PNO.clear();
        EM1.clear();
        XP.clear();
        FOM.clear();
        M2.clear();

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
    public void setUAPFRN(UapBasedParent parent, int frn) {
        m_parent = parent;
        m_frn = frn;
    }

    //////////////////////////////////////////////////////////////

    public void setFRN( int frn ) {
        if ( m_uap.isEmpty() && m_parent != null )
            m_parent.setFRN( m_frn );

        m_uap.setPosition( frn );
    }

    //////////////////////////////////////////////////////////////
    public@@ void resetFRN( int frn ) {
        m_uap.resetPosition( frn );

        if ( m_uap.isEmpty() && m_parent != null )
            m_parent.resetFRN( m_frn );
    }

//////////////////////////////////////////////////////////////
//////////////////////////////////////////////////////////////
// END PIMPL CLASS
//////////////////////////////////////////////////////////////
//////////////////////////////////////////////////////////////

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Mode 5 Summary
     *
     * @return SUM :Mode 5 Summary
     *         Legal value in [0..1]
     */
    public boolean isSUMSet() {
        return (m_uap.getPosition( 0 ) != 0);
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Mode 5 PIN/National Origin
     *
     * @return PNO :Mode 5 PIN/National Origin
     *         Legal value in [0..1]
     */
    public boolean isPNOSet() {
        return (m_uap.getPosition( 1 ) != 0);
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Extended Mode 1 Code in Octal Representation
     *
     * @return EM1 :Extended Mode 1 Code in Octal Representation
     *         Legal value in [0..1]
     */
    public boolean isEM1Set() {
        return (m_uap.getPosition( 2 ) != 0);
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for X Pulse Presence
     *
     * @return XP :X Pulse Presence
     *         Legal value in [0..1]
     */
    public boolean isXPSet() {
        return (m_uap.getPosition( 3 ) != 0);
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Figure of Merit
     *
     * @return FOM :Figure of Merit
     *         Legal value in [0..1]
     */
    public boolean isFOMSet() {
        return (m_uap.getPosition( 4 ) != 0);
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Mode 2 Code in Octal Representation
     *
     * @return M2 :Mode 2 Code in Octal Representation
     *         Legal value in [0..1]
     */
    public boolean isM2Set() {
        return (m_uap.getPosition( 5 ) != 0);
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

```


#### Short summary: 

empty definition using pc, found symbol in pc: 