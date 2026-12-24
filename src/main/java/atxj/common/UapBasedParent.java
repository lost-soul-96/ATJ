package atxj.common;

/**
 * @brief The object that owns the UAP must be an CUAPBasedParent object The
 *        server on a call of
 *        setFRN must set the bit position 'frn' on its own UAP or reset the bit
 *        position 'frn' on
 *        resetFRN invocation
 */
public interface UapBasedParent {

    /**
     * @brief set the position frn in the UAP owned by the parent
     * @param frn position in the UAP
     */
    public void setFRN(int frn);

    /**
     * @brief clear the position frn in the UAP owned by the parent
     * @param frn position in the UAP
     */
    public void resetFRN(int frn);

    /**
     * @brief return the value of the bit frn in the UAP
     * @param frn Fied Reference Number
     * @return
     *         1: if the item corresponfing to the frn is set
     *         0: not set
     */
    public boolean isUAPSet(int frn);

}
