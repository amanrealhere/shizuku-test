package com.samsung.android.app.smartcapture.solution.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0017\b\u0086\u0081\u0002\u0018\u0000 \u00022\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017¨\u0006\u0018"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/model/ObjectCategory;", "", "Companion", "ANIMAL", "BUILDING", "HOME_GOOD", "HOME_GOOD_BOTTLE", "HOME_GOOD_WINE_BOTTLE", "FASHION_GOOD", "FOOD", "PEOPLE", "PLANT", "PLACE", "TRANSPORT", "VEGETABLE", "FLOWER", "DRINK", "PERSON", "PET_FACE", "MOON", "PET", "WINE", "WINE_LABEL", "OTHER", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ObjectCategory {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ObjectCategory[] $VALUES;
    public static final ObjectCategory ANIMAL;
    public static final ObjectCategory BUILDING;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    public static final ObjectCategory DRINK;
    public static final ObjectCategory FASHION_GOOD;
    public static final ObjectCategory FLOWER;
    public static final ObjectCategory FOOD;
    public static final ObjectCategory HOME_GOOD;
    public static final ObjectCategory HOME_GOOD_BOTTLE;
    public static final ObjectCategory HOME_GOOD_WINE_BOTTLE;
    public static final ObjectCategory MOON;
    public static final ObjectCategory OTHER;
    public static final ObjectCategory PEOPLE;
    public static final ObjectCategory PERSON;
    public static final ObjectCategory PET;
    public static final ObjectCategory PET_FACE;
    public static final ObjectCategory PLACE;
    public static final ObjectCategory PLANT;
    public static final ObjectCategory TRANSPORT;
    public static final ObjectCategory VEGETABLE;
    public static final ObjectCategory WINE;
    public static final ObjectCategory WINE_LABEL;

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/model/ObjectCategory$Companion;", "", "<init>", "()V", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {

        @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
        public static final /* synthetic */ class WhenMappings {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f16699a;

            static {
                int[] iArr = new int[ObjectCategory.values().length];
                try {
                    iArr[ObjectCategory.FASHION_GOOD.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ObjectCategory.HOME_GOOD.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ObjectCategory.FOOD.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[ObjectCategory.PLACE.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f16699a = iArr;
            }
        }

        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        ObjectCategory objectCategory = new ObjectCategory("ANIMAL", 0);
        ANIMAL = objectCategory;
        ObjectCategory objectCategory2 = new ObjectCategory("BUILDING", 1);
        BUILDING = objectCategory2;
        ObjectCategory objectCategory3 = new ObjectCategory("HOME_GOOD", 2);
        HOME_GOOD = objectCategory3;
        ObjectCategory objectCategory4 = new ObjectCategory("HOME_GOOD_BOTTLE", 3);
        HOME_GOOD_BOTTLE = objectCategory4;
        ObjectCategory objectCategory5 = new ObjectCategory("HOME_GOOD_WINE_BOTTLE", 4);
        HOME_GOOD_WINE_BOTTLE = objectCategory5;
        ObjectCategory objectCategory6 = new ObjectCategory("FASHION_GOOD", 5);
        FASHION_GOOD = objectCategory6;
        ObjectCategory objectCategory7 = new ObjectCategory("FOOD", 6);
        FOOD = objectCategory7;
        ObjectCategory objectCategory8 = new ObjectCategory("PEOPLE", 7);
        PEOPLE = objectCategory8;
        ObjectCategory objectCategory9 = new ObjectCategory("PLANT", 8);
        PLANT = objectCategory9;
        ObjectCategory objectCategory10 = new ObjectCategory("PLACE", 9);
        PLACE = objectCategory10;
        ObjectCategory objectCategory11 = new ObjectCategory("TRANSPORT", 10);
        TRANSPORT = objectCategory11;
        ObjectCategory objectCategory12 = new ObjectCategory("VEGETABLE", 11);
        VEGETABLE = objectCategory12;
        ObjectCategory objectCategory13 = new ObjectCategory("FLOWER", 12);
        FLOWER = objectCategory13;
        ObjectCategory objectCategory14 = new ObjectCategory("DRINK", 13);
        DRINK = objectCategory14;
        ObjectCategory objectCategory15 = new ObjectCategory("PERSON", 14);
        PERSON = objectCategory15;
        ObjectCategory objectCategory16 = new ObjectCategory("PET_FACE", 15);
        PET_FACE = objectCategory16;
        ObjectCategory objectCategory17 = new ObjectCategory("MOON", 16);
        MOON = objectCategory17;
        ObjectCategory objectCategory18 = new ObjectCategory("PET", 17);
        PET = objectCategory18;
        ObjectCategory objectCategory19 = new ObjectCategory("WINE", 18);
        WINE = objectCategory19;
        ObjectCategory objectCategory20 = new ObjectCategory("WINE_LABEL", 19);
        WINE_LABEL = objectCategory20;
        ObjectCategory objectCategory21 = new ObjectCategory("OTHER", 20);
        OTHER = objectCategory21;
        ObjectCategory[] objectCategoryArr = {objectCategory, objectCategory2, objectCategory3, objectCategory4, objectCategory5, objectCategory6, objectCategory7, objectCategory8, objectCategory9, objectCategory10, objectCategory11, objectCategory12, objectCategory13, objectCategory14, objectCategory15, objectCategory16, objectCategory17, objectCategory18, objectCategory19, objectCategory20, objectCategory21};
        $VALUES = objectCategoryArr;
        $ENTRIES = AbstractC11664aa.m20951a(objectCategoryArr);
        INSTANCE = new Companion(0);
    }

    public static ObjectCategory valueOf(String str) {
        return (ObjectCategory) Enum.valueOf(ObjectCategory.class, str);
    }

    public static ObjectCategory[] values() {
        return (ObjectCategory[]) $VALUES.clone();
    }
}
