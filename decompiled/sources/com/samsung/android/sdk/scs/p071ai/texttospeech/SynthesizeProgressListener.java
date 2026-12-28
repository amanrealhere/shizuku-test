package com.samsung.android.sdk.scs.p071ai.texttospeech;

/* JADX INFO: loaded from: classes2.dex */
public abstract class SynthesizeProgressListener {
    public abstract void onDone(String str);

    public abstract void onError(String str, int i11);

    public abstract void onProgress(String str, byte[] bArr, int i11, int i12);

    public abstract void onRangeStart(String str, int i11, int i12, int i13);

    public abstract void onStart(String str, int i11, int i12, int i13);
}
