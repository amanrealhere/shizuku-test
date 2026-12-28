package com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.extractor.model;

import com.samsung.android.app.smartcapture.solution.model.Classification;
import kotlin.Metadata;
import p257k3.AbstractC6317a;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/extractor/model/Prompt;", "", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class Prompt {

    /* JADX INFO: renamed from: a */
    public final String f17486a;

    /* JADX INFO: renamed from: b */
    public final String f17487b;

    /* JADX INFO: renamed from: c */
    public final Classification f17488c;

    public Prompt(String str, String str2, Classification classification) {
        this.f17486a = str;
        this.f17487b = str2;
        this.f17488c = classification;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Prompt)) {
            return false;
        }
        Prompt prompt = (Prompt) obj;
        return this.f17486a.equals(prompt.f17486a) && this.f17487b.equals(prompt.f17487b) && this.f17488c == prompt.f17488c;
    }

    public final int hashCode() {
        int iM14159c = AbstractC6317a.m14159c(this.f17486a.hashCode() * 31, 31, this.f17487b);
        Classification classification = this.f17488c;
        return iM14159c + (classification == null ? 0 : classification.hashCode());
    }

    public final String toString() {
        StringBuilder sbM17555p = AbstractC8471a.m17555p("Prompt(systemPrompt=, userPrompt=", this.f17486a, ", language=", this.f17487b, ", classification=");
        sbM17555p.append(this.f17488c);
        sbM17555p.append(")");
        return sbM17555p.toString();
    }
}
