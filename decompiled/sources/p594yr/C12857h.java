package p594yr;

import java.util.IdentityHashMap;
import p403qr.AbstractC8618d;
import p403qr.C8606a;
import p403qr.InterfaceC8655p0;
import p430rr.C9081p3;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: yr.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C12857h extends AbstractC12849b {

    /* JADX INFO: renamed from: j */
    public final AbstractC8618d f47577j;

    /* JADX INFO: renamed from: k */
    public final InterfaceC8655p0 f47578k;

    public C12857h(AbstractC8618d abstractC8618d, InterfaceC8655p0 interfaceC8655p0) {
        AbstractC12580pf.m22112i(abstractC8618d, "delegate");
        this.f47577j = abstractC8618d;
        AbstractC12580pf.m22112i(interfaceC8655p0, "healthListener");
        this.f47578k = interfaceC8655p0;
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: L */
    public final void mo17704L(InterfaceC8655p0 interfaceC8655p0) {
        this.f47577j.mo17704L(new C9081p3(2, this, interfaceC8655p0));
    }

    @Override // p594yr.AbstractC12849b
    /* JADX INFO: renamed from: O */
    public final AbstractC8618d mo22349O() {
        return this.f47577j;
    }

    @Override // p403qr.AbstractC8618d
    public final C8606a getAttributes() {
        C8606a attributes = this.f47577j.getAttributes();
        attributes.getClass();
        Boolean bool = Boolean.TRUE;
        IdentityHashMap identityHashMap = attributes.f36291a;
        IdentityHashMap identityHashMap2 = new IdentityHashMap(identityHashMap.size() + 1);
        identityHashMap2.putAll(identityHashMap);
        identityHashMap2.put(AbstractC8618d.f36341g, bool);
        return new C8606a(identityHashMap2);
    }
}
