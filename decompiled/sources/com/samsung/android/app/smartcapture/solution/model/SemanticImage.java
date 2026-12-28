package com.samsung.android.app.smartcapture.solution.model;

import android.graphics.Rect;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/model/SemanticImage;", "", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class SemanticImage {

    /* JADX INFO: renamed from: a */
    public final Rect f16725a;

    /* JADX INFO: renamed from: b */
    public final float[] f16726b;

    public SemanticImage(Rect rect, float[] fArr) {
        AbstractC6405j.m14278f(rect, "rect");
        this.f16725a = rect;
        this.f16726b = fArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SemanticImage)) {
            return false;
        }
        SemanticImage semanticImage = (SemanticImage) obj;
        return AbstractC6405j.m14274b(this.f16725a, semanticImage.f16725a) && AbstractC6405j.m14274b(this.f16726b, semanticImage.f16726b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f16726b) + (this.f16725a.hashCode() * 31);
    }

    public final String toString() {
        return "SemanticImage(rect=" + this.f16725a + ", embedding=" + this.f16726b.length + " dims)";
    }
}
