package p202hx;

import c20.AbstractC1500l;
import kotlin.jvm.internal.AbstractC6405j;
import p010a9.C0178c;
import p432rv.InterfaceC9216o0;
import p489uw.C10470c;
import rw.InterfaceC9244f;

/* JADX INFO: renamed from: hx.x */
/* JADX INFO: loaded from: classes2.dex */
public final class C5513x extends AbstractC1500l {

    /* JADX INFO: renamed from: e */
    public final C10470c f25348e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5513x(C10470c fqName, InterfaceC9244f nameResolver, C0178c c0178c, InterfaceC9216o0 interfaceC9216o0) {
        super(nameResolver, c0178c, interfaceC9216o0, 1);
        AbstractC6405j.m14278f(fqName, "fqName");
        AbstractC6405j.m14278f(nameResolver, "nameResolver");
        this.f25348e = fqName;
    }

    @Override // c20.AbstractC1500l
    /* JADX INFO: renamed from: b */
    public final C10470c mo3342b() {
        return this.f25348e;
    }
}
