package com.samsung.android.app.smartcapture.solution.model;

import com.samsung.android.ocr.AbstractC2834b;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p257k3.AbstractC6317a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/model/SemanticText;", "", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class SemanticText {

    /* JADX INFO: renamed from: a */
    public final List f16727a;

    /* JADX INFO: renamed from: b */
    public final String f16728b;

    /* JADX INFO: renamed from: c */
    public final float[] f16729c;

    public SemanticText(List sentenceRectList, String sentence, float[] embedding) {
        AbstractC6405j.m14278f(sentenceRectList, "sentenceRectList");
        AbstractC6405j.m14278f(sentence, "sentence");
        AbstractC6405j.m14278f(embedding, "embedding");
        this.f16727a = sentenceRectList;
        this.f16728b = sentence;
        this.f16729c = embedding;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SemanticText)) {
            return false;
        }
        SemanticText semanticText = (SemanticText) obj;
        return AbstractC6405j.m14274b(this.f16727a, semanticText.f16727a) && AbstractC6405j.m14274b(this.f16728b, semanticText.f16728b) && AbstractC6405j.m14274b(this.f16729c, semanticText.f16729c);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f16729c) + AbstractC6317a.m14159c(this.f16727a.hashCode() * 31, 31, this.f16728b);
    }

    public final String toString() {
        int size = this.f16727a.size();
        int length = this.f16728b.length();
        return AbstractC6317a.m14169m(AbstractC2834b.m8502s("SemanticText(sentenceRects=", ", sentence=", " chars, embedding=", size, length), this.f16729c.length, " dims)");
    }
}
