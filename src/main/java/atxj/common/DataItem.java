package atxj.common;

public interface DataItem<T> {

    void resetFRN(int frn);

    void setFRN(int frn);

    boolean isUAPSet(int frn);

    public T set(final T other);

    void setUAPFRN(DataItem<T> parent, int frn);

    /**
     * @brief write the class data into an output string
     *
     * @param output_stream: string where the object shall written to
     *
     * @return
     *         0 ok
     *         -1 max_length reached writing the output string
     */
    int serialize(AtxjArrayOutputStream output_stream);

    /**
     * @brief read the class data from an input string
     *
     * @param input_stream: string containing the input data
     *
     * @return
     *         >=0 : number of bytes red from the input stream
     *         -1 Overflow: reached the end of input string
     */
    int unserialize(AtxjArrayInputStream input_stream);

    /**
     * @brief clear the data of the object
     *
     */
    void clear();

}
