package mu;

import bv.InterfaceC1205a;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import p083d4.C3905q0;
import p434ry.C9347x;
import p534wx.InterfaceC11562j;

/* JADX INFO: renamed from: mu.n */
/* JADX INFO: loaded from: classes2.dex */
public final class C7331n implements Iterable, InterfaceC1205a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f30918a;

    /* JADX INFO: renamed from: b */
    public final Object f30919b;

    public /* synthetic */ C7331n(int i11, Object obj) {
        this.f30918a = i11;
        this.f30919b = obj;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f30918a) {
            case 0:
                return AbstractC6405j.m14280h((Object[]) this.f30919b);
            case 1:
                return new C7311a0((Iterator) ((Function0) this.f30919b).invoke());
            case 2:
                return new C3905q0((C9347x) this.f30919b);
            default:
                return ((InterfaceC11562j) this.f30919b).iterator();
        }
    }
}
