package com.samsung.android.aidrawing.common.data;

import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/data/FileNameSet;", "", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class FileNameSet {

    /* JADX INFO: renamed from: a */
    public final String f8461a;

    /* JADX INFO: renamed from: b */
    public final String f8462b;

    /* JADX INFO: renamed from: c */
    public final String f8463c;

    public FileNameSet(String str, String prompt, String negativePrompt) {
        AbstractC6405j.m14278f(prompt, "prompt");
        AbstractC6405j.m14278f(negativePrompt, "negativePrompt");
        this.f8461a = str;
        this.f8462b = prompt;
        this.f8463c = negativePrompt;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FileNameSet)) {
            return false;
        }
        FileNameSet fileNameSet = (FileNameSet) obj;
        return AbstractC6405j.m14274b(this.f8461a, fileNameSet.f8461a) && AbstractC6405j.m14274b(this.f8462b, fileNameSet.f8462b) && AbstractC6405j.m14274b(this.f8463c, fileNameSet.f8463c);
    }

    public final int hashCode() {
        return this.f8463c.hashCode() + AbstractC6317a.m14159c(this.f8461a.hashCode() * 31, 31, this.f8462b);
    }

    public final String toString() {
        return AbstractC0073a.m167s(AbstractC8471a.m17555p("FileNameSet(style=", this.f8461a, ", prompt=", this.f8462b, ", negativePrompt="), this.f8463c, ")");
    }
}
