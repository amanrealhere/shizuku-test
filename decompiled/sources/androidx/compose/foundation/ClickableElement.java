package androidx.compose.foundation;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p042c2.AbstractC1414b1;
import p079d0.C3669s;
import p079d0.InterfaceC3668r0;
import p134f0.C4462i;
import p135f1.AbstractC4518k;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m14256d2 = {"Landroidx/compose/foundation/ClickableElement;", "Lc2/b1;", "Ld0/s;", "foundation_release"}, m14257k = 1, m14258mv = {1, 8, 0}, m14260xi = 48)
final class ClickableElement extends AbstractC1414b1 {

    /* JADX INFO: renamed from: a */
    public final C4462i f1234a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC3668r0 f1235b;

    /* JADX INFO: renamed from: c */
    public final boolean f1236c;

    /* JADX INFO: renamed from: d */
    public final Function0 f1237d;

    public ClickableElement(C4462i c4462i, InterfaceC3668r0 interfaceC3668r0, boolean z9, Function0 function0) {
        this.f1234a = c4462i;
        this.f1235b = interfaceC3668r0;
        this.f1236c = z9;
        this.f1237d = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ClickableElement.class != obj.getClass()) {
            return false;
        }
        ClickableElement clickableElement = (ClickableElement) obj;
        return AbstractC6405j.m14274b(this.f1234a, clickableElement.f1234a) && AbstractC6405j.m14274b(this.f1235b, clickableElement.f1235b) && this.f1236c == clickableElement.f1236c && this.f1237d == clickableElement.f1237d;
    }

    @Override // p042c2.AbstractC1414b1
    /* JADX INFO: renamed from: f */
    public final AbstractC4518k mo733f() {
        return new C3669s(this.f1234a, this.f1235b, this.f1236c, null, this.f1237d);
    }

    @Override // p042c2.AbstractC1414b1
    /* JADX INFO: renamed from: g */
    public final void mo734g(AbstractC4518k abstractC4518k) {
        ((C3669s) abstractC4518k).m10892B0(this.f1234a, this.f1235b, this.f1236c, null, this.f1237d);
    }

    public final int hashCode() {
        C4462i c4462i = this.f1234a;
        int iHashCode = (c4462i != null ? c4462i.hashCode() : 0) * 31;
        InterfaceC3668r0 interfaceC3668r0 = this.f1235b;
        return this.f1237d.hashCode() + AbstractC0073a.m151c((iHashCode + (interfaceC3668r0 != null ? interfaceC3668r0.hashCode() : 0)) * 31, 29791, this.f1236c);
    }
}
