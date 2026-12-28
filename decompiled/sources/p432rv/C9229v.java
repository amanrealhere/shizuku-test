package p432rv;

import kotlin.jvm.internal.AbstractC6405j;
import p360ox.InterfaceC8063e;
import p489uw.C10473f;

/* JADX INFO: renamed from: rv.v */
/* JADX INFO: loaded from: classes2.dex */
public final class C9229v extends AbstractC9226t0 {

    /* JADX INFO: renamed from: a */
    public final C10473f f38105a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC8063e f38106b;

    public C9229v(C10473f c10473f, InterfaceC8063e underlyingType) {
        AbstractC6405j.m14278f(underlyingType, "underlyingType");
        this.f38105a = c10473f;
        this.f38106b = underlyingType;
    }

    @Override // p432rv.AbstractC9226t0
    /* JADX INFO: renamed from: a */
    public final boolean mo18455a(C10473f c10473f) {
        return this.f38105a.equals(c10473f);
    }

    public final String toString() {
        return "InlineClassRepresentation(underlyingPropertyName=" + this.f38105a + ", underlyingType=" + this.f38106b + ')';
    }
}
