package com.samsung.android.aidrawing.common.utils.chnwatermark;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/utils/chnwatermark/ImageContentExtractorUtil;", "", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ImageContentExtractorUtil {

    /* JADX INFO: renamed from: a */
    public static final ImageContentExtractorUtil f8748a = new ImageContentExtractorUtil();

    private ImageContentExtractorUtil() {
    }

    /* JADX INFO: renamed from: a */
    public static int m4905a(int i11, int i12, byte[] bArr) {
        byte[] bArr2 = {-1, (byte) i11};
        int length = bArr.length - 1;
        while (i12 < length) {
            if (bArr[i12] == bArr2[0] && bArr[i12 + 1] == bArr2[1]) {
                return i12;
            }
            i12++;
        }
        return -1;
    }
}
