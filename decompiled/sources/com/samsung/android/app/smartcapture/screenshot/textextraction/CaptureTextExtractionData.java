package com.samsung.android.app.smartcapture.screenshot.textextraction;

import android.net.Uri;
import com.samsung.android.app.sdk.deepsky.textextraction.result.TextData;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/screenshot/textextraction/CaptureTextExtractionData;", "", "screenshot_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class CaptureTextExtractionData {

    /* JADX INFO: renamed from: a */
    public final TextData f15097a;

    /* JADX INFO: renamed from: b */
    public final List f15098b;

    /* JADX INFO: renamed from: c */
    public final Uri f15099c;

    /* JADX INFO: renamed from: d */
    public final String f15100d;

    public CaptureTextExtractionData(TextData textData, List list, Uri uri, String str) {
        this.f15097a = textData;
        this.f15098b = list;
        this.f15099c = uri;
        this.f15100d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CaptureTextExtractionData)) {
            return false;
        }
        CaptureTextExtractionData captureTextExtractionData = (CaptureTextExtractionData) obj;
        return AbstractC6405j.m14274b(this.f15097a, captureTextExtractionData.f15097a) && AbstractC6405j.m14274b(this.f15098b, captureTextExtractionData.f15098b) && AbstractC6405j.m14274b(this.f15099c, captureTextExtractionData.f15099c) && AbstractC6405j.m14274b(this.f15100d, captureTextExtractionData.f15100d);
    }

    public final int hashCode() {
        TextData textData = this.f15097a;
        int iHashCode = (textData == null ? 0 : textData.hashCode()) * 31;
        List list = this.f15098b;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Uri uri = this.f15099c;
        int iHashCode3 = (iHashCode2 + (uri == null ? 0 : uri.hashCode())) * 31;
        String str = this.f15100d;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "CaptureTextExtractionData(textData=" + this.f15097a + ", languages=" + this.f15098b + ", imageUri=" + this.f15099c + ", filePath=" + this.f15100d + ")";
    }
}
