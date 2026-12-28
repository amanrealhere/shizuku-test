package com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.model;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p257k3.AbstractC6317a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/rule/model/TextInfo;", "", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class TextInfo {

    /* JADX INFO: renamed from: a */
    public final ArrayList f17468a;

    /* JADX INFO: renamed from: b */
    public final String f17469b;

    /* JADX INFO: renamed from: c */
    public final List f17470c;

    public TextInfo(String text, ArrayList arrayList, List list) {
        AbstractC6405j.m14278f(text, "text");
        this.f17468a = arrayList;
        this.f17469b = text;
        this.f17470c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextInfo)) {
            return false;
        }
        TextInfo textInfo = (TextInfo) obj;
        return this.f17468a.equals(textInfo.f17468a) && AbstractC6405j.m14274b(this.f17469b, textInfo.f17469b) && this.f17470c.equals(textInfo.f17470c);
    }

    public final int hashCode() {
        return this.f17470c.hashCode() + AbstractC6317a.m14159c(this.f17468a.hashCode() * 31, 31, this.f17469b);
    }

    public final String toString() {
        return "TextInfo(ocrBlockList=" + this.f17468a + ", text=" + this.f17469b + ", languages=" + this.f17470c + ")";
    }
}
