package com.samsung.android.aidrawing.imagen.prompt;

import com.samsung.android.ocr.AbstractC2834b;
import kotlin.Metadata;
import p004a3.AbstractC0073a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/imagen/prompt/StyleSet;", "", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class StyleSet {

    /* JADX INFO: renamed from: a */
    public final String f9313a;

    public StyleSet(String str) {
        this.f9313a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof StyleSet) && this.f9313a.equals(((StyleSet) obj).f9313a) && Float.compare(0.8f, 0.8f) == 0;
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + AbstractC0073a.m149a(0.8f, this.f9313a.hashCode() * 31, 31);
    }

    public final String toString() {
        return AbstractC2834b.m8493j("StyleSet(styleName=", this.f9313a, ", scale=0.8, needSimpleDescription=false)");
    }
}
