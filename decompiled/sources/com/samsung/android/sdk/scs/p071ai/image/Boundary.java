package com.samsung.android.sdk.scs.p071ai.image;

import android.graphics.Rect;

/* JADX INFO: loaded from: classes2.dex */
public class Boundary {
    private Rect mRect;
    private BoundaryType mType = BoundaryType.UNKNOWN;

    private Boundary() {
    }

    public static Boundary create() {
        return new Boundary();
    }

    public Rect getRect() {
        return this.mRect;
    }

    public BoundaryType getType() {
        return this.mType;
    }

    public Boundary setRect(Rect rect) {
        this.mRect = rect;
        return this;
    }

    public Boundary setType(BoundaryType boundaryType) {
        this.mType = boundaryType;
        return this;
    }
}
