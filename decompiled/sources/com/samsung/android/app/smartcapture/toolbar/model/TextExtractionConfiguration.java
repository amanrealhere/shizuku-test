package com.samsung.android.app.smartcapture.toolbar.model;

import android.net.Uri;
import com.samsung.android.app.sdk.deepsky.textextraction.result.TextData;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.ocr.AbstractC2834b;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/toolbar/model/TextExtractionConfiguration;", "", "toolbar_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class TextExtractionConfiguration {

    /* JADX INFO: renamed from: a */
    public final Uri f17716a;

    /* JADX INFO: renamed from: b */
    public final TextData f17717b;

    /* JADX INFO: renamed from: c */
    public final String f17718c;

    /* JADX INFO: renamed from: d */
    public final String f17719d;

    public TextExtractionConfiguration(Uri imageUri, TextData textData, String str, String str2) {
        AbstractC6405j.m14278f(imageUri, "imageUri");
        this.f17716a = imageUri;
        this.f17717b = textData;
        this.f17718c = str;
        this.f17719d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextExtractionConfiguration)) {
            return false;
        }
        TextExtractionConfiguration textExtractionConfiguration = (TextExtractionConfiguration) obj;
        return AbstractC6405j.m14274b(this.f17716a, textExtractionConfiguration.f17716a) && AbstractC6405j.m14274b(this.f17717b, textExtractionConfiguration.f17717b) && this.f17718c.equals(textExtractionConfiguration.f17718c) && AbstractC6405j.m14274b(this.f17719d, textExtractionConfiguration.f17719d);
    }

    public final int hashCode() {
        int iHashCode = (this.f17716a.hashCode() + AbstractC2834b.m8485b(R.id.vision_text_help_text_container, AbstractC2834b.m8485b(R.layout.vision_text_help_popup, AbstractC2834b.m8485b(R.id.capsule_language_layout, Integer.hashCode(R.id.capsule_layout) * 31, 31), 31), 31)) * 31;
        TextData textData = this.f17717b;
        int iM14159c = AbstractC6317a.m14159c((iHashCode + (textData == null ? 0 : textData.hashCode())) * 31, 31, this.f17718c);
        String str = this.f17719d;
        return iM14159c + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM8502s = AbstractC2834b.m8502s("TextExtractionConfiguration(capsuleLayoutId=", ", languageCapsuleLayoutId=", ", helpPopupLayoutId=", R.id.capsule_layout, R.id.capsule_language_layout);
        AbstractC6317a.m14178v(sbM8502s, R.layout.vision_text_help_popup, ", helpTextContainerId=", R.id.vision_text_help_text_container, ", imageUri=");
        sbM8502s.append(this.f17716a);
        sbM8502s.append(", textData=");
        sbM8502s.append(this.f17717b);
        sbM8502s.append(", source=");
        return AbstractC0073a.m168t(sbM8502s, this.f17718c, ", path=", this.f17719d, ")");
    }
}
