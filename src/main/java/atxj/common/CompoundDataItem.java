package atxj.common;

import java.util.Vector;

public class CompoundDataItem<T> implements DataItem<T> {

    protected DataItem<T> m_parent = null;

    protected int m_frn = 0xff;

    protected Uap m_uap = null;

    protected Vector<DataItemAndUapIndex> dataItems = null;

    protected boolean m_explicit = false;

    protected CompoundDataItem(boolean explicit) {
        m_explicit = explicit;
    }

    public T set(final T other) {
        return other;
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
    public int serialize(AtxjArrayOutputStream output_stream) {

        if (isEmpty())
            return 0; // no data available

        int marked_position = output_stream.count();

        if (m_explicit) {
            // Make room for the lenght octet (Explicit)
            output_stream.write(0);
        }

        if (m_uap.serialize(output_stream) < 0) {
            output_stream.rollback(marked_position);
            return -1;
        }

        // serialize all the remaining fields
        for (DataItemAndUapIndex item : dataItems) {
            if (item.dataItem.serialize(output_stream) < 0) {
                output_stream.rollback(marked_position);
                return -1;
            }
        }

        if (m_explicit) {
            // check the lenght octet (Explicit)
            if (output_stream.count() - marked_position > 0xff) {
                output_stream.rollback(marked_position);
                return -1;
            }
            output_stream.writeAt(marked_position, output_stream.count() - marked_position);
        }

        return (output_stream.count() - marked_position);
    }

    //////////////////////////////////////////////////////////////////////////

    /**
     * @brief read the class data from an input string
     *
     * @param input_stream: string containing the input data
     *
     * @return
     *         >=0 : number of bytes red from the input stream
     *         -1 Overflow: reached the end of input string
     */
    public int unserialize(AtxjArrayInputStream input_stream) {

        if (!isUAPSetOrEmpty(m_frn))
            return 0;

        int marked_position = input_stream.count();

        clear();

        int explicitLenght = 0;
        if (m_explicit) {
            // explicit field
            explicitLenght = input_stream.read();
            if (explicitLenght < 0 || explicitLenght > input_stream.available() + 1) {
                input_stream.rollback(marked_position);
                return -1;
            }
        }

        if (m_uap.unserialize(input_stream) < 0) {
            // no space left ==> rollback
            input_stream.rollback(marked_position);
            return -1;
        }

        // unserialize all the remaining fields
        for (DataItemAndUapIndex item : dataItems) {
            if (item.dataItem.unserialize(input_stream) < 0) {
                // no space left ==> rollback
                input_stream.rollback(marked_position);
                return -1;
            }
        }

        if (m_explicit) {
            // explicit check
            if (explicitLenght != (input_stream.count() - marked_position)) {
                input_stream.rollback(marked_position);
                return -1;
            }
        }

        // set the presence on the parent UAP
        setUAP();

        // return the number of consumed octets
        return (input_stream.count() - marked_position);
    }

    public void clear() {
        // clear all the field of the object
        for (DataItemAndUapIndex item : dataItems)
            item.dataItem.clear();

        m_uap.clear();

        if (m_parent != null)
            m_parent.resetFRN(m_frn);
    }

    public boolean isUAPSetOrEmpty(int frn) {
        if (m_parent == null)
            return true;
        else
            return m_parent.isUAPSet(frn);
    }

    public boolean isEmpty() {
        return m_uap.isEmpty();
    }

    //////////////////////////////////////////////////////////////

    public int setUAP() {
        if (m_parent != null) {
            if (m_uap.isEmpty())
                m_parent.resetFRN(m_frn);
            else
                m_parent.setFRN(m_frn);
        }
        return 0;
    }

    /**
     * @brief set the parent and the frn (Field Reference Number)
     *        of this data item into the UAP of the parent object
     *
     * @param parent object that has a UAP
     * @param frn    index inside the UAP of the parent
     */
    @Override
    public void setUAPFRN(DataItem<T> parent, int frn) {
        m_parent = parent;
        m_frn = frn;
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
        return (m_uap.getPosition(frn) != 0);
    }

    @Override
    public void setFRN(int frn) {
        if (m_uap.isEmpty() && m_parent != null)
            m_parent.setFRN(m_frn);

        m_uap.setPosition(frn);
    }

    @Override
    public void resetFRN(int frn) {
        m_uap.resetPosition(frn);

        if (m_uap.isEmpty() && m_parent != null)
            m_parent.resetFRN(m_frn);
    }
}
