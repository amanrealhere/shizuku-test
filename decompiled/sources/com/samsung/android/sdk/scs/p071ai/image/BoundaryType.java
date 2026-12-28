package com.samsung.android.sdk.scs.p071ai.image;

import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public enum BoundaryType {
    UNKNOWN(0),
    IMAGE(1),
    TEXT(2),
    OUTER_BLOCK(3);

    private static final Map<Integer, BoundaryType> mEnumMap;
    private int mType;

    static {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        for (BoundaryType boundaryType : values()) {
            concurrentHashMap.put(Integer.valueOf(boundaryType.getType()), boundaryType);
        }
        mEnumMap = Collections.unmodifiableMap(concurrentHashMap);
    }

    BoundaryType(int i11) {
        this.mType = i11;
    }

    public static BoundaryType get(int i11) {
        return mEnumMap.get(Integer.valueOf(i11));
    }

    public int getType() {
        return this.mType;
    }
}
