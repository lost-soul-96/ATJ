package atxj.common;

public enum AtxjCategories {

    AtxCat001(1),
    AtxCat002(2),
    AtxCat010(10),
    AtxCat011(11),
    AtxCat019(19),
    AtxCat020(20),
    AtxCat008(8),
    AtxCat021(21),
    AtxCat023(23),
    AtxCat034(34),
    AtxCat048(48),
    AtxCat062(62),
    AtxCat063(63),
    AtxCat065(65),
    AtxCat247(247);

    private int type;

    AtxjCategories(int type) {
        this.type = type;
    }

    public int getType() {
        return type;
    }

}
