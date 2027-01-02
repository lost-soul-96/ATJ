package atxj.common;

import atxj.utils.variableFixedItem;
import atxj.utils.bit;

public class VariableDataItem<T> implements DataItem<T> {

    protected int m_last_m_asterix_data_set = 0;

    protected DataItem<T> m_parent = null;

    protected int m_frn = 0xff;

    protected variableFixedItem[] m_setter = null;

    protected VariableDataItem() {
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

        // Write into the output_stream, if there is enough space
        for (int inx = 0; inx < m_last_m_asterix_data_set; inx++) {
            int result = m_setter[inx].serialize(output_stream);
            if (result < 0) {
                // no enough space to copy this item
                output_stream.rollback(marked_position);
                return -1;
            }
        }

        // Compute the size of moved octets
        return (output_stream.count() - marked_position);
    }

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

        for (int inx = 0; inx < m_setter.length; inx++) {

            // get the item at index inx
            variableFixedItem item = m_setter[inx];
            int result = item.unserialize(input_stream);

            if (result < 0) {
                // no space left ==> rollback
                input_stream.rollback(marked_position);
                return -1;
            }

            m_last_m_asterix_data_set = inx + 1;

            if (!item.isFXSet())
                break;

        }

        setFull();

        // return the number of octets used
        return (input_stream.count() - marked_position);
    }

    public boolean isUAPSetOrEmpty(int frn) {
        if (m_parent == null)
            return true;
        else
            return m_parent.isUAPSet(frn);
    }

    protected void setFX(int fx_index) {

        if (m_last_m_asterix_data_set < fx_index + 1)
            m_last_m_asterix_data_set = fx_index + 1;

        if (fx_index == 0) {
            setFull();
            return;
        }

        if (m_setter[fx_index - 1].isFXSet() == false) {
            bit.setUnsigned(m_setter[fx_index - 1].m_asterix_data, 1, 1, 1);
            setFX(fx_index - 1);
        }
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

    @Override
    public boolean isUAPSet(int frn) {
        return false;
    }

    @Override
    public void setFRN(int frn) {
        ;
    }

    @Override
    public void resetFRN(int frn) {
        ;
    }

    // public V newInstance() {
    // return null;
    // }

    public void clear() {
        m_last_m_asterix_data_set = 0;

        for (int inx = 0; inx < m_setter.length; inx++)
            m_setter[inx].clear();

        setEmpty();
    }

    /**
     * @brief checks if the item is empty (no data written)
     *
     * @return
     *         true empty item (never written)
     *         false data item contains data
     */
    public boolean isEmpty() {
        // is empty if nobody made a setXXX
        return (m_last_m_asterix_data_set == 0);
    }

    protected void setEmpty() {
        if (m_parent != null)
            m_parent.resetFRN(m_frn);
    }

    protected void setFull() {
        if (m_parent != null)
            m_parent.setFRN(m_frn);
    }

}
