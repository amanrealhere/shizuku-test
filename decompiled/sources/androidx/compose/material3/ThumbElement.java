package androidx.compose.material3;

import com.samsung.android.ocr.AbstractC2834b;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p040c0.AbstractC1273e;
import p042c2.AbstractC1414b1;
import p042c2.AbstractC1426f;
import p134f0.C4462i;
import p135f1.AbstractC4518k;
import p382q0.C8462x2;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m14256d2 = {"Landroidx/compose/material3/ThumbElement;", "Lc2/b1;", "Lq0/x2;", "material3_release"}, m14257k = 1, m14258mv = {1, 8, 0}, m14260xi = 48)
final /* data */ class ThumbElement extends AbstractC1414b1 {

    /* JADX INFO: renamed from: a */
    public final C4462i f1382a;

    /* JADX INFO: renamed from: b */
    public final boolean f1383b;

    public ThumbElement(C4462i c4462i, boolean z9) {
        this.f1382a = c4462i;
        this.f1383b = z9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ThumbElement)) {
            return false;
        }
        ThumbElement thumbElement = (ThumbElement) obj;
        return AbstractC6405j.m14274b(this.f1382a, thumbElement.f1382a) && this.f1383b == thumbElement.f1383b;
    }

    @Override // p042c2.AbstractC1414b1
    /* JADX INFO: renamed from: f */
    public final AbstractC4518k mo733f() {
        C8462x2 c8462x2 = new C8462x2();
        c8462x2.f35898Z = this.f1382a;
        c8462x2.f35897V1 = this.f1383b;
        c8462x2.f35902k2 = Float.NaN;
        c8462x2.f35903l2 = Float.NaN;
        return c8462x2;
    }

    @Override // p042c2.AbstractC1414b1
    /* JADX INFO: renamed from: g */
    public final void mo734g(AbstractC4518k abstractC4518k) {
        C8462x2 c8462x2 = (C8462x2) abstractC4518k;
        c8462x2.f35898Z = this.f1382a;
        boolean z9 = c8462x2.f35897V1;
        boolean z11 = this.f1383b;
        if (z9 != z11) {
            AbstractC1426f.m3130o(c8462x2);
        }
        c8462x2.f35897V1 = z11;
        if (c8462x2.f35901j2 == null && !Float.isNaN(c8462x2.f35903l2)) {
            c8462x2.f35901j2 = AbstractC1273e.m3003a(c8462x2.f35903l2);
        }
        if (c8462x2.f35900i2 != null || Float.isNaN(c8462x2.f35902k2)) {
            return;
        }
        c8462x2.f35900i2 = AbstractC1273e.m3003a(c8462x2.f35902k2);
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f1383b) + (this.f1382a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ThumbElement(interactionSource=");
        sb2.append(this.f1382a);
        sb2.append(", checked=");
        return AbstractC2834b.m8497n(sb2, this.f1383b, ')');
    }
}
