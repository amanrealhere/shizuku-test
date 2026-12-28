package p434ry;

import java.util.Iterator;
import p330ny.InterfaceC7696a;
import p409qy.InterfaceC8731a;
import p409qy.InterfaceC8732b;
import p409qy.InterfaceC8734d;
import py.InterfaceC8354g;

/* JADX INFO: renamed from: ry.r */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC9329r extends AbstractC9273a {

    /* JADX INFO: renamed from: a */
    public final InterfaceC7696a f38332a;

    public AbstractC9329r(InterfaceC7696a interfaceC7696a) {
        this.f38332a = interfaceC7696a;
    }

    @Override // p434ry.AbstractC9273a
    /* JADX INFO: renamed from: f */
    public void mo18503f(InterfaceC8731a interfaceC8731a, int i11, Object obj) {
        mo18512i(i11, obj, interfaceC8731a.mo17887l(getDescriptor(), i11, this.f38332a, null));
    }

    /* JADX INFO: renamed from: i */
    public abstract void mo18512i(int i11, Object obj, Object obj2);

    @Override // p330ny.InterfaceC7696a
    public void serialize(InterfaceC8734d interfaceC8734d, Object obj) {
        int iMo18501d = mo18501d(obj);
        InterfaceC8354g descriptor = getDescriptor();
        InterfaceC8732b interfaceC8732bMo17930j = interfaceC8734d.mo17930j(descriptor, iMo18501d);
        Iterator itMo18500c = mo18500c(obj);
        for (int i11 = 0; i11 < iMo18501d; i11++) {
            interfaceC8732bMo17930j.mo17899r(getDescriptor(), i11, this.f38332a, itMo18500c.next());
        }
        interfaceC8732bMo17930j.mo17895c(descriptor);
    }
}
