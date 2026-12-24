error id: file:///C:/Users/srosat/documents2/java/ATXJ/src/main/java/atxj/common/UapBasedChild.java:
file:///C:/Users/srosat/documents2/java/ATXJ/src/main/java/atxj/common/UapBasedChild.java
empty definition using pc, found symbol in pc: 
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 399
uri: file:///C:/Users/srosat/documents2/java/ATXJ/src/main/java/atxj/common/UapBasedChild.java
text:
```scala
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

    public@@ int serialize(AtxjArrayOutputStream output_stream);

    public int serialize(AtxjArrayOutputStream output_stream);
}

```


#### Short summary: 

empty definition using pc, found symbol in pc: 