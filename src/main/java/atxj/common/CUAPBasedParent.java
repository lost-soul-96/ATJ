package atxj.common;

/**
 * @brief The object that owns the UAP must be an CUAPBasedParent object
 *        The server on a call of setFRN must set the bit position 'frn' on its
 *        own UAP
 *        or reset the bit position 'frn' on resetFRN invocation
 *
 */
public abstract class CUAPBasedParent {

    /**
     * @brief set the position frn in the UAP owned by the parent
     *
     * @param frn position in the UAP
     */

    abstract public void setFRN(int frn);

    /**
     * @brief clear the position frn in the UAP owned by the parent
     *
     * @param frn position in the UAP
     */

    abstract public void resetFRN(int frn);
}
