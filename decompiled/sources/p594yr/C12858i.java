package p594yr;

import p306m8.C7238b;
import p403qr.AbstractC8618d;
import p403qr.AbstractC8652o0;
import p403qr.C8606a;
import p403qr.EnumC8645m;
import p403qr.InterfaceC8655p0;

/* JADX INFO: renamed from: yr.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C12858i extends AbstractC12847a {

    /* JADX INFO: renamed from: j */
    public final AbstractC8618d f47579j;

    public C12858i(AbstractC8618d abstractC8618d) {
        this.f47579j = abstractC8618d;
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: N */
    public final void mo17706N(EnumC8645m enumC8645m, AbstractC8652o0 abstractC8652o0) {
        this.f47579j.mo17706N(enumC8645m, new C12856g(abstractC8652o0, 0));
    }

    @Override // p594yr.AbstractC12847a
    /* JADX INFO: renamed from: O */
    public final AbstractC8618d mo22348O() {
        return this.f47579j;
    }

    @Override // p594yr.AbstractC12847a, p403qr.AbstractC8618d
    /* JADX INFO: renamed from: i */
    public final AbstractC8618d mo17708i(C7238b c7238b) {
        InterfaceC8655p0 interfaceC8655p0 = (InterfaceC8655p0) c7238b.m15569v(AbstractC8618d.f36339e);
        AbstractC8618d abstractC8618dMo17708i = super.mo17708i(c7238b);
        if (interfaceC8655p0 != null) {
            C8606a attributes = abstractC8618dMo17708i.getAttributes();
            if (attributes.f36291a.get(AbstractC8618d.f36341g) == null) {
                return new C12857h(abstractC8618dMo17708i, interfaceC8655p0);
            }
        }
        return abstractC8618dMo17708i;
    }
}
