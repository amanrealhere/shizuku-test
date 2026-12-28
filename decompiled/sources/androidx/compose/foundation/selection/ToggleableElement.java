package androidx.compose.foundation.selection;

import com.samsung.android.ocr.AbstractC2834b;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p042c2.AbstractC1414b1;
import p042c2.AbstractC1426f;
import p134f0.C4462i;
import p135f1.AbstractC4518k;
import p208i2.C5609f;
import p254k0.C6252e;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m14256d2 = {"Landroidx/compose/foundation/selection/ToggleableElement;", "Lc2/b1;", "Lk0/e;", "foundation_release"}, m14257k = 1, m14258mv = {1, 8, 0}, m14260xi = 48)
final class ToggleableElement extends AbstractC1414b1 {

    /* JADX INFO: renamed from: a */
    public final boolean f1320a;

    /* JADX INFO: renamed from: b */
    public final C4462i f1321b;

    /* JADX INFO: renamed from: c */
    public final boolean f1322c;

    /* JADX INFO: renamed from: d */
    public final C5609f f1323d;

    /* JADX INFO: renamed from: e */
    public final Function1 f1324e;

    public ToggleableElement(boolean z9, C4462i c4462i, boolean z11, C5609f c5609f, Function1 function1) {
        this.f1320a = z9;
        this.f1321b = c4462i;
        this.f1322c = z11;
        this.f1323d = c5609f;
        this.f1324e = function1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ToggleableElement.class != obj.getClass()) {
            return false;
        }
        ToggleableElement toggleableElement = (ToggleableElement) obj;
        return this.f1320a == toggleableElement.f1320a && AbstractC6405j.m14274b(this.f1321b, toggleableElement.f1321b) && this.f1322c == toggleableElement.f1322c && this.f1323d.equals(toggleableElement.f1323d) && this.f1324e == toggleableElement.f1324e;
    }

    @Override // p042c2.AbstractC1414b1
    /* JADX INFO: renamed from: f */
    public final AbstractC4518k mo733f() {
        return new C6252e(this.f1320a, this.f1321b, this.f1322c, this.f1323d, this.f1324e);
    }

    @Override // p042c2.AbstractC1414b1
    /* JADX INFO: renamed from: g */
    public final void mo734g(AbstractC4518k abstractC4518k) {
        C6252e c6252e = (C6252e) abstractC4518k;
        boolean z9 = c6252e.f27699y2;
        boolean z11 = this.f1320a;
        if (z9 != z11) {
            c6252e.f27699y2 = z11;
            AbstractC1426f.m3131p(c6252e);
        }
        c6252e.f27700z2 = this.f1324e;
        c6252e.m10892B0(this.f1321b, null, this.f1322c, this.f1323d, c6252e.f27698A2);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.f1320a) * 31;
        C4462i c4462i = this.f1321b;
        return this.f1324e.hashCode() + AbstractC2834b.m8485b(this.f1323d.f25586a, AbstractC0073a.m151c((iHashCode + (c4462i != null ? c4462i.hashCode() : 0)) * 961, 31, this.f1322c), 31);
    }
}
