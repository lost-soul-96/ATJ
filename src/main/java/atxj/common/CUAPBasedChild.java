package atxj.common;

import atxj.common.CUAPBasedParent;

public interface CUAPBasedChild {

    /**
     * @brief
     *
     * @param parent reference to the CUAPBasedParent object
     * @param frn    position in the UAP for this child
     */

    public void setUAPFRN(CUAPBasedParent parent, int frn);
}
