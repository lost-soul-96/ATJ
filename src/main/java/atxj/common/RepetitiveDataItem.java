package atxj.common;

import java.util.ArrayList;

public class RepetitiveDataItem<T, V> implements DataItem<T> {

    protected DataItem<T> m_parent = null;
    protected int m_frn = 0xff;

    protected ArrayList<V> m_array = null;

    protected RepetitiveDataItem() {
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
    @Override
    public int serialize(AtxjArrayOutputStream output_stream) {
        return -1;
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
    @Override
    public int unserialize(AtxjArrayInputStream input_stream) {
        return -1;
    }

    public boolean isUAPSetOrEmpty(int frn) {
        if (m_parent == null)
            return true;
        else
            return m_parent.isUAPSet(frn);
    }

    /**
     * @brief clear the data of the object
     *
     */
    @Override
    public void clear() {
        m_array.clear();
        if (m_parent != null)
            m_parent.resetFRN(m_frn);
    }

    /**
     * @brief checks if the item is empty (no data written)
     *
     * @return
     *         true empty item (never written)
     *         false data item contains data
     */
    public boolean isEmpty() {
        return (m_array.size() == 0);
    }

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

    public int getRepetitions() {
        return m_array.size();
    }

}
