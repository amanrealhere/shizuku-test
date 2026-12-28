package com.samsung.android.motionphoto.utils.p066ex;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0003H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m14256d2 = {"Lcom/samsung/android/motionphoto/utils/ex/MimeType;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "toString", "JPEG", "HEIC", "MP4", "motionphoto_utils_ex_v1.3.20_release"}, m14257k = 1, m14258mv = {1, 8, 0}, m14260xi = 48)
public enum MimeType {
    JPEG("image/jpeg"),
    HEIC("image/heic"),
    MP4("video/mp4");

    private final String value;

    MimeType(String str) {
        this.value = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }
}
