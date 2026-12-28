package com.samsung.android.imagetranslation.jni;

/* JADX INFO: loaded from: classes.dex */
public class LttEngineProperty {
    public static final int PROPERTY_API_VERSION_ADD_GETVER = 1;
    public static final int PROPERTY_API_VERSION_OLD_LIB = -1;
    public static final int PROPERTY_TABULAR_HINTS = 2;
    private int mKey;
    private Object mValue;

    public LttEngineProperty(int i11, Object obj) {
        this.mKey = i11;
        this.mValue = obj;
    }

    public int getIntValue(Object obj) {
        return ((Integer) obj).intValue();
    }

    public int getKey() {
        return this.mKey;
    }

    public String getStringValue(Object obj) {
        return (String) obj;
    }

    public Object getValue() {
        return this.mValue;
    }

    public boolean isValid() {
        return this.mValue != null && this.mKey == 1;
    }

    public void setKey(int i11) {
        this.mKey = i11;
    }

    public void setValue(Object obj) {
        this.mValue = obj;
    }
}
