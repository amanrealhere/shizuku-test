package com.samsung.android.aidrawing.imagen.data.param.controlnet;

import ad.InterfaceC0241b;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\r\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m14256d2 = {"Lcom/samsung/android/aidrawing/imagen/data/param/controlnet/OutputOptions;", "", "", "a", "Ljava/lang/String;", "getMimeType", "()Ljava/lang/String;", "mimeType", "", "b", "I", "getCompressionQuality", "()I", "compressionQuality", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class OutputOptions {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @InterfaceC0241b("mimeType")
    private final String mimeType;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @InterfaceC0241b("compressionQuality")
    private final int compressionQuality;

    public OutputOptions() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OutputOptions)) {
            return false;
        }
        OutputOptions outputOptions = (OutputOptions) obj;
        return AbstractC6405j.m14274b(this.mimeType, outputOptions.mimeType) && this.compressionQuality == outputOptions.compressionQuality;
    }

    public final int hashCode() {
        return Integer.hashCode(this.compressionQuality) + (this.mimeType.hashCode() * 31);
    }

    public final String toString() {
        return "OutputOptions(mimeType=" + this.mimeType + ", compressionQuality=" + this.compressionQuality + ")";
    }

    public OutputOptions(int i11) {
        this.mimeType = "image/jpeg";
        this.compressionQuality = 94;
    }
}
