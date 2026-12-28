package p434ry;

import java.util.Iterator;
import p330ny.InterfaceC7696a;
import p409qy.InterfaceC8731a;
import p409qy.InterfaceC8733c;

/* JADX INFO: renamed from: ry.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC9273a implements InterfaceC7696a {
    /* JADX INFO: renamed from: a */
    public abstract Object mo18498a();

    /* JADX INFO: renamed from: b */
    public abstract int mo18499b(Object obj);

    /* JADX INFO: renamed from: c */
    public abstract Iterator mo18500c(Object obj);

    /* JADX INFO: renamed from: d */
    public abstract int mo18501d(Object obj);

    @Override // p330ny.InterfaceC7696a
    public Object deserialize(InterfaceC8733c interfaceC8733c) {
        return m18502e(interfaceC8733c);
    }

    /* JADX INFO: renamed from: e */
    public final Object m18502e(InterfaceC8733c interfaceC8733c) {
        Object objMo18498a = mo18498a();
        int iMo18499b = mo18499b(objMo18498a);
        InterfaceC8731a interfaceC8731aMo17909b = interfaceC8733c.mo17909b(getDescriptor());
        while (true) {
            int iMo17878B = interfaceC8731aMo17909b.mo17878B(getDescriptor());
            if (iMo17878B == -1) {
                interfaceC8731aMo17909b.mo17881c(getDescriptor());
                return mo18505h(objMo18498a);
            }
            mo18503f(interfaceC8731aMo17909b, iMo17878B + iMo18499b, objMo18498a);
        }
    }

    /* JADX INFO: renamed from: f */
    public abstract void mo18503f(InterfaceC8731a interfaceC8731a, int i11, Object obj);

    /* JADX INFO: renamed from: g */
    public abstract Object mo18504g(Object obj);

    /* JADX INFO: renamed from: h */
    public abstract Object mo18505h(Object obj);
}
