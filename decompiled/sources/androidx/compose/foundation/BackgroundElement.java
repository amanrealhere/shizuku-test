package androidx.compose.foundation;

import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p042c2.AbstractC1414b1;
import p079d0.C3649i;
import p135f1.AbstractC4518k;
import p299m1.C7064p;
import p299m1.InterfaceC7052h0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m14256d2 = {"Landroidx/compose/foundation/BackgroundElement;", "Lc2/b1;", "Ld0/i;", "foundation_release"}, m14257k = 1, m14258mv = {1, 8, 0}, m14260xi = 48)
final class BackgroundElement extends AbstractC1414b1 {

    /* JADX INFO: renamed from: a */
    public final long f1228a;

    /* JADX INFO: renamed from: b */
    public final float f1229b = 1.0f;

    /* JADX INFO: renamed from: c */
    public final InterfaceC7052h0 f1230c;

    public BackgroundElement(long j11, InterfaceC7052h0 interfaceC7052h0) {
        this.f1228a = j11;
        this.f1230c = interfaceC7052h0;
    }

    public final boolean equals(Object obj) {
        BackgroundElement backgroundElement = obj instanceof BackgroundElement ? (BackgroundElement) obj : null;
        return backgroundElement != null && C7064p.m15307c(this.f1228a, backgroundElement.f1228a) && this.f1229b == backgroundElement.f1229b && AbstractC6405j.m14274b(this.f1230c, backgroundElement.f1230c);
    }

    @Override // p042c2.AbstractC1414b1
    /* JADX INFO: renamed from: f */
    public final AbstractC4518k mo733f() {
        C3649i c3649i = new C3649i();
        c3649i.f19659Z = this.f1228a;
        c3649i.f19658V1 = this.f1230c;
        c3649i.f19660h2 = 9205357640488583168L;
        return c3649i;
    }

    @Override // p042c2.AbstractC1414b1
    /* JADX INFO: renamed from: g */
    public final void mo734g(AbstractC4518k abstractC4518k) {
        C3649i c3649i = (C3649i) abstractC4518k;
        c3649i.f19659Z = this.f1228a;
        c3649i.f19658V1 = this.f1230c;
    }

    public final int hashCode() {
        int i11 = C7064p.f30211h;
        return this.f1230c.hashCode() + AbstractC0073a.m149a(this.f1229b, Long.hashCode(this.f1228a) * 961, 31);
    }
}
