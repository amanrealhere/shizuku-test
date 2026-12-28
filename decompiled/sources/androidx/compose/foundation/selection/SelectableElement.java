package androidx.compose.foundation.selection;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p042c2.AbstractC1414b1;
import p042c2.AbstractC1426f;
import p079d0.InterfaceC3668r0;
import p134f0.C4462i;
import p135f1.AbstractC4518k;
import p208i2.C5609f;
import p254k0.C6250c;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m14256d2 = {"Landroidx/compose/foundation/selection/SelectableElement;", "Lc2/b1;", "Lk0/c;", "foundation_release"}, m14257k = 1, m14258mv = {1, 8, 0}, m14260xi = 48)
final class SelectableElement extends AbstractC1414b1 {

    /* JADX INFO: renamed from: a */
    public final boolean f1314a;

    /* JADX INFO: renamed from: b */
    public final C4462i f1315b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC3668r0 f1316c;

    /* JADX INFO: renamed from: d */
    public final boolean f1317d;

    /* JADX INFO: renamed from: e */
    public final C5609f f1318e;

    /* JADX INFO: renamed from: f */
    public final Function0 f1319f;

    public SelectableElement(boolean z9, C4462i c4462i, InterfaceC3668r0 interfaceC3668r0, boolean z11, C5609f c5609f, Function0 function0) {
        this.f1314a = z9;
        this.f1315b = c4462i;
        this.f1316c = interfaceC3668r0;
        this.f1317d = z11;
        this.f1318e = c5609f;
        this.f1319f = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || SelectableElement.class != obj.getClass()) {
            return false;
        }
        SelectableElement selectableElement = (SelectableElement) obj;
        return this.f1314a == selectableElement.f1314a && AbstractC6405j.m14274b(this.f1315b, selectableElement.f1315b) && AbstractC6405j.m14274b(this.f1316c, selectableElement.f1316c) && this.f1317d == selectableElement.f1317d && AbstractC6405j.m14274b(this.f1318e, selectableElement.f1318e) && this.f1319f == selectableElement.f1319f;
    }

    @Override // p042c2.AbstractC1414b1
    /* JADX INFO: renamed from: f */
    public final AbstractC4518k mo733f() {
        C6250c c6250c = new C6250c(this.f1315b, this.f1316c, this.f1317d, this.f1318e, this.f1319f);
        c6250c.f27695y2 = this.f1314a;
        return c6250c;
    }

    @Override // p042c2.AbstractC1414b1
    /* JADX INFO: renamed from: g */
    public final void mo734g(AbstractC4518k abstractC4518k) {
        C6250c c6250c = (C6250c) abstractC4518k;
        boolean z9 = c6250c.f27695y2;
        boolean z11 = this.f1314a;
        if (z9 != z11) {
            c6250c.f27695y2 = z11;
            AbstractC1426f.m3131p(c6250c);
        }
        c6250c.m10892B0(this.f1315b, this.f1316c, this.f1317d, this.f1318e, this.f1319f);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.f1314a) * 31;
        C4462i c4462i = this.f1315b;
        int iHashCode2 = (iHashCode + (c4462i != null ? c4462i.hashCode() : 0)) * 31;
        InterfaceC3668r0 interfaceC3668r0 = this.f1316c;
        int iM151c = AbstractC0073a.m151c((iHashCode2 + (interfaceC3668r0 != null ? interfaceC3668r0.hashCode() : 0)) * 31, 31, this.f1317d);
        C5609f c5609f = this.f1318e;
        return this.f1319f.hashCode() + ((iM151c + (c5609f != null ? Integer.hashCode(c5609f.f25586a) : 0)) * 31);
    }
}
