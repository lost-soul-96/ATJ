
// TYPE: Variable

package atxj.categories.C010Ver1_1;

import atxj.utils.bit;
import atxj.utils.variableFixedItem;
import atxj.common.VariableDataItem;

/**
 * @brief Class Ci010_270_TargetSizeAndOrientation 'Target Size and Orientation'
 *  Target size defined as length and with of the detected target, and orientation.
 * Note:

 */

public class Ci010_270_TargetSizeAndOrientation extends VariableDataItem<Ci010_270_TargetSizeAndOrientation> {

    /**
     * @brief class constructor
     *
     */
    public Ci010_270_TargetSizeAndOrientation() {
        m_setter = new variableFixedItem[] {
            /**
            * Data structure Fixed #0
            * Length: Length
            *      Bits 8-2
            * FX1: Extension Indicator
            *      Bits 1-1
            */
            new variableFixedItem(1),
            /**
             * Data structure Fixed #1
             * Ori: Orientation
             *      Bits 8-2
             * FX2: Extension Indicator
             *      Bits 1-1
             */
            new variableFixedItem(1),
            /**
             * Data structure Fixed #2
             * Width: Width
             *      Bits 8-2
             * FX3: Extension Indicator
             *      Bits 1-1
             */
            new variableFixedItem(1)
        };
    }

    /**
     * @brief copy constructor
     *
     */
    public Ci010_270_TargetSizeAndOrientation(final Ci010_270_TargetSizeAndOrientation other) {

        m_setter = new variableFixedItem[] {
            /**
            * Data structure Fixed #0
            * Length: Length
            *      Bits 8-2
            * FX1: Extension Indicator
            *      Bits 1-1
            */
            new variableFixedItem(1),
            /**
             * Data structure Fixed #1
             * Ori: Orientation
             *      Bits 8-2
             * FX2: Extension Indicator
             *      Bits 1-1
             */
            new variableFixedItem(1),
            /**
             * Data structure Fixed #2
             * Width: Width
             *      Bits 8-2
             * FX3: Extension Indicator
             *      Bits 1-1
             */
            new variableFixedItem(1)
        };

        m_last_m_asterix_data_set = other.m_last_m_asterix_data_set;

        for (int inx = 0; inx < m_setter.length; inx++) {
            m_setter[inx].set(other.m_setter[inx]);
        }

        if (!other.isEmpty())
            setFull();
    }

    /**
     * @brief assignment
     *
     */
    public Ci010_270_TargetSizeAndOrientation set(final Ci010_270_TargetSizeAndOrientation other) {

        if ( this == other )
            return this;

        m_last_m_asterix_data_set = other.m_last_m_asterix_data_set;

        for ( int inx = 0; inx < m_setter.length; inx++ )
            m_setter[inx].set(other.m_setter[inx]);

        if ( other.isEmpty() )
            setEmpty();
        else
            setFull();

        return this;
    }

    /**
     * @brief checks if this data items is mandatory
     *
     * @return
     *         true mandatory
     *
     */
    public static boolean mandatory() {
        return false;
    }

    //////////////////////////////////////////////////////////////

    // String Ci010_270_TargetSizeAndOrientation::to_string( int ident_chars )
    // {
    // String to_be_written;
    // String identation(ident_chars * 3, ' ');
    //
    // // CLASS_PRINTER
    // return to_be_written;
    // }

//////////////////////////////////////////////////////////////
//////////////////////////////////////////////////////////////
// END PIMPL CLASS
//////////////////////////////////////////////////////////////
//////////////////////////////////////////////////////////////

    //////////////////////////////////////////////////////////////

    /**
     * @brief setter for Length
     *
     * @param Length :Length
     *         LSB: 1 m
     *         Legal value in [0..127]
     */
    public void setLength( int Length ) {
        bit.checkUnsignedBitValue( Length, 7 );
        bit.setUnsigned( m_setter[0].m_asterix_data, Length, 8, 2 );
        setFX( 0 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Orientation
     *
     * @param Ori :Orientation
     *         LSB: 2.81 deg.
     *         Legal value in [0..127]
     */
    public void setOri( int Ori ) {
        bit.checkUnsignedBitValue( Ori, 7 );
        bit.setUnsigned( m_setter[1].m_asterix_data, Ori, 8, 2 );
        setFX( 1 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Width
     *
     * @param Width :Width
     *         LSB: 1 m
     *         Legal value in [0..127]
     */
    public void setWidth( int Width ) {
        bit.checkUnsignedBitValue( Width, 7 );
        bit.setUnsigned( m_setter[2].m_asterix_data, Width, 8, 2 );
        setFX( 2 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Length
     *
     * @return Length :Length
     *         LSB: 1 m
     *         Legal value in [0..127]
     */
    public int getLength() {
        return ( int )bit.getUnsigned( m_setter[0].m_asterix_data, 8, 2 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Extension Indicator
     *
     * @return FX1 :Extension Indicator
     *     0   End of Data Item
     *     1   Extension into next extent
     *         Legal value in [0..1]
     */
    public boolean isFX1Set() {
        return (bit.getUnsigned( m_setter[0].m_asterix_data, 1, 1 ) != 0);
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Orientation
     *
     * @return Ori :Orientation
     *         LSB: 2.81 deg.
     *         Legal value in [0..127]
     */
    public int getOri() {
        return ( int )bit.getUnsigned( m_setter[1].m_asterix_data, 8, 2 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Extension Indicator
     *
     * @return FX2 :Extension Indicator
     *     0   End of Data Item
     *     1   Extension into next extent
     *         Legal value in [0..1]
     */
    public boolean isFX2Set() {
        return (bit.getUnsigned( m_setter[1].m_asterix_data, 1, 1 ) != 0);
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Width
     *
     * @return Width :Width
     *         LSB: 1 m
     *         Legal value in [0..127]
     */
    public int getWidth() {
        return ( int )bit.getUnsigned( m_setter[2].m_asterix_data, 8, 2 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Extension Indicator
     *
     * @return FX3 :Extension Indicator
     *     0   End of Data Item
     *     1   Extension into next extent
     *         Legal value in [0..1]
     */
    public boolean isFX3Set() {
        return (bit.getUnsigned( m_setter[2].m_asterix_data, 1, 1 ) != 0);
    }

}
