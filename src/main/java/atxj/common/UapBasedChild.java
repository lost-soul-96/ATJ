package atxj.common;

import atxj.categories.C010Ver1_1.C010Ver1_1;

public interface UapBasedChild<ClassName> {

    /**
     * @brief
     * @param parent reference to the CUAPBasedParent object
     * @param frn    position in the UAP for this child
     */
    public void setUAPFRN(UapBasedParent parent, int frn);

    /**
     * @brief write the class data into an output string
     *
     * @param output_stream: string where the object shall written to
     *
     * @return
     *         0 ok
     *         -1 max_length reached writing the output string
     */
    public int serialize(AtxjArrayOutputStream output_stream);

    /**
     * @brief read the class data from an input string
     *
     * @param input_stream: string containing the input data
     *
     * @return
     *         >=0 : number of bytes read from the input stream
     *         -1 Overflow: reached the end of input string
     */
    public int unserialize(AtxjArrayInputStream input);

    /**
     * @brief clear the data of the object
     *
     */
    public void clear();

    public ClassName set(final ClassName other);
}
