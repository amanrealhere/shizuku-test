package com.samsung.android.app.smartcapture.smartselect.preview.textextraction;

import android.net.Uri;
import com.samsung.android.app.sdk.deepsky.textextraction.result.TextData;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/smartselect/preview/textextraction/ShapePreviewTextExtractionData;", "", "smartselect_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class ShapePreviewTextExtractionData {

    /* JADX INFO: renamed from: a */
    public final TextData f16107a;

    /* JADX INFO: renamed from: b */
    public final Uri f16108b;

    /* JADX INFO: renamed from: c */
    public final String f16109c;

    public ShapePreviewTextExtractionData(TextData textData, Uri uri, String str) {
        this.f16107a = textData;
        this.f16108b = uri;
        this.f16109c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShapePreviewTextExtractionData)) {
            return false;
        }
        ShapePreviewTextExtractionData shapePreviewTextExtractionData = (ShapePreviewTextExtractionData) obj;
        return AbstractC6405j.m14274b(this.f16107a, shapePreviewTextExtractionData.f16107a) && AbstractC6405j.m14274b(this.f16108b, shapePreviewTextExtractionData.f16108b) && AbstractC6405j.m14274b(this.f16109c, shapePreviewTextExtractionData.f16109c);
    }

    public final int hashCode() {
        TextData textData = this.f16107a;
        int iHashCode = (textData == null ? 0 : textData.hashCode()) * 31;
        Uri uri = this.f16108b;
        int iHashCode2 = (iHashCode + (uri == null ? 0 : uri.hashCode())) * 31;
        String str = this.f16109c;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ShapePreviewTextExtractionData(textData=");
        sb2.append(this.f16107a);
        sb2.append(", imageUri=");
        sb2.append(this.f16108b);
        sb2.append(", filePath=");
        return AbstractC0073a.m167s(sb2, this.f16109c, ")");
    }
}
