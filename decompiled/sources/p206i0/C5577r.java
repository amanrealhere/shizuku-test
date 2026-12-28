package p206i0;

import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import p003a2.C0020d0;
import p024b1.C0972b;
import p041c1.InterfaceC1318c;
import p180h0.C5209i;
import p180h0.C5211k;

/* JADX INFO: renamed from: i0.r */
/* JADX INFO: loaded from: classes.dex */
public final class C5577r {

    /* JADX INFO: renamed from: a */
    public final InterfaceC1318c f25508a;

    /* JADX INFO: renamed from: b */
    public final C5211k f25509b;

    /* JADX INFO: renamed from: c */
    public final LinkedHashMap f25510c = new LinkedHashMap();

    public C5577r(InterfaceC1318c interfaceC1318c, C5211k c5211k) {
        this.f25508a = interfaceC1318c;
        this.f25509b = c5211k;
    }

    /* JADX INFO: renamed from: a */
    public final Function2 m13100a(int i11, Object obj, Object obj2) {
        LinkedHashMap linkedHashMap = this.f25510c;
        C5576q c5576q = (C5576q) linkedHashMap.get(obj);
        if (c5576q != null && c5576q.f25505c == i11 && AbstractC6405j.m14274b(c5576q.f25504b, obj2)) {
            C0972b c0972b = c5576q.f25506d;
            if (c0972b != null) {
                return c0972b;
            }
            C0972b c0972b2 = new C0972b(new C0020d0(5, c5576q.f25507e, c5576q), 1403994769, true);
            c5576q.f25506d = c0972b2;
            return c0972b2;
        }
        C5576q c5576q2 = new C5576q(this, i11, obj, obj2);
        linkedHashMap.put(obj, c5576q2);
        C0972b c0972b3 = c5576q2.f25506d;
        if (c0972b3 != null) {
            return c0972b3;
        }
        C0972b c0972b4 = new C0972b(new C0020d0(5, this, c5576q2), 1403994769, true);
        c5576q2.f25506d = c0972b4;
        return c0972b4;
    }

    /* JADX INFO: renamed from: b */
    public final Object m13101b(Object obj) {
        if (obj == null) {
            return null;
        }
        C5576q c5576q = (C5576q) this.f25510c.get(obj);
        if (c5576q != null) {
            return c5576q.f25504b;
        }
        C5209i c5209i = (C5209i) this.f25509b.invoke();
        int iMo533d = c5209i.f24309d.mo533d(obj);
        if (iMo533d != -1) {
            return c5209i.m12673b(iMo533d);
        }
        return null;
    }
}
