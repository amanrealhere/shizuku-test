package com.samsung.android.aidrawing.imagen.prompt;

import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/imagen/prompt/PromptSet;", "", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class PromptSet {

    /* JADX INFO: renamed from: a */
    public final String f9307a;

    /* JADX INFO: renamed from: b */
    public final String f9308b;

    /* JADX INFO: renamed from: c */
    public final String f9309c;

    public PromptSet(String str, String str2, String str3) {
        this.f9307a = str;
        this.f9308b = str2;
        this.f9309c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PromptSet)) {
            return false;
        }
        PromptSet promptSet = (PromptSet) obj;
        return AbstractC6405j.m14274b(this.f9307a, promptSet.f9307a) && AbstractC6405j.m14274b(this.f9308b, promptSet.f9308b) && AbstractC6405j.m14274b(this.f9309c, promptSet.f9309c);
    }

    public final int hashCode() {
        return this.f9309c.hashCode() + AbstractC6317a.m14159c(this.f9307a.hashCode() * 31, 31, this.f9308b);
    }

    public final String toString() {
        return AbstractC0073a.m167s(AbstractC8471a.m17555p("PromptSet(prompt=", this.f9307a, ", negativePrompt=", this.f9308b, ", defaultNegativePrompt="), this.f9309c, ")");
    }
}
