package atxj.common;

public interface AtxjBaseCategory {

        /**
         * @brief Get the Category object
         *
         * @return: in Cat 21 Version 1.18 returns 21
         */
        abstract short getCategory();

        /**
         * @brief return the release number of category
         *
         * @return: in Cat 21 Version 1.18 returns 1
         */
        abstract short getVersion();

        /**
         * @brief return the release number of category
         *
         * @return: in Cat 21 Version 1.18 returns 18
         */
        abstract short getRelease();

        /**
         * @brief return the release number of category
         *
         * @return: in Cat 21 Version 1.18 returns "Cat 21 Ver 1.18"
         */
        abstract String getCategoryAndVersion();

        /**
         * @brief write the class data into an output string
         *
         * @param output:     string where the object shall written to
         * @param max_length: maximum number of octets that can be written inside the
         *                    output string
         * @return
         *         0 ok
         *         -1 max_length reached writing the output string
         */
        abstract int serialize(AtxjArrayOutputStream output_stream);

        /**
         * @brief read the class data from an input string
         *
         * @param input:            string containing the input data
         * @param current_position: initial index of the input string where the
         *                          unserialization will start
         * @return
         *         0 ok
         *         -1 Overflow: reached the end of input string
         */
        abstract int unserialize(AtxjArrayInputStream input_stream);

        /**
         * @brief convert the object to a string
         *
         * @param ident_chars indentation characters
         */
        abstract String to_string(int ident_chars);
};