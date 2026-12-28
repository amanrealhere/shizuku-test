package com.samsung.samm.spenscrap.effectlibrary;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes2.dex */
public class SmartClipEffectEngineJNI {
    static {
        System.loadLibrary("SmartClipEffect");
    }

    public static native int[] getOutlinePath(Bitmap bitmap, int i11);

    public static native void makeImageShadow(Bitmap bitmap, Bitmap bitmap2, int i11, int i12, int i13, int i14, int i15, int i16);

    public static native void setCheckSupportingModel(char[] cArr, int i11);
}
