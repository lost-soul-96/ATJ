package atxj.common;

public interface UapBasedChild {

    /**
     * @brief
     * @param parent reference to the CUAPBasedParent object
     * @param frn    position in the UAP for this child
     */
    public void setUAPFRN(UapBasedParent parent, int frn);

    /**
     * @brief return frn (Field Reference Number) of this data item
     */
    public int getFRN();

    public int serialize(AtxjArrayOutputStream output_stream);

    public int unserialize(AtxjArrayInputStream input);

    public void clear();
}
