package p180h0;

import ac.C0222h;
import com.samsung.android.app.settings.developermenu.C2232xe9c2cbff;
import kotlin.jvm.internal.AbstractC6405j;
import p024b1.AbstractC0977g;
import p206i0.C5554f;
import p206i0.C5558h;
import p450t0.C9641g1;
import p450t0.C9663o;
import p522w9.AbstractC11047f2;

/* JADX INFO: renamed from: h0.i */
/* JADX INFO: loaded from: classes.dex */
public final class C5209i {

    /* JADX INFO: renamed from: a */
    public final C5222v f24306a;

    /* JADX INFO: renamed from: b */
    public final C5206f f24307b;

    /* JADX INFO: renamed from: c */
    public final C5203c f24308c;

    /* JADX INFO: renamed from: d */
    public final C0222h f24309d;

    public C5209i(C5222v c5222v, C5206f c5206f, C5203c c5203c, C0222h c0222h) {
        this.f24306a = c5222v;
        this.f24307b = c5206f;
        this.f24308c = c5203c;
        this.f24309d = c0222h;
    }

    /* JADX INFO: renamed from: a */
    public final void m12672a(int i11, Object obj, C9663o c9663o, int i12) throws Throwable {
        int i13;
        Object obj2;
        C9663o c9663o2;
        c9663o.m18844R(-462424778);
        int i14 = (c9663o.m18859d(i11) ? 4 : 2) | i12 | (c9663o.m18863h(obj) ? 32 : 16) | (c9663o.m18861f(this) ? 256 : 128);
        if ((i14 & 147) == 146 && c9663o.m18879x()) {
            c9663o.m18838L();
            i13 = i11;
            obj2 = obj;
            c9663o2 = c9663o;
        } else {
            i13 = i11;
            obj2 = obj;
            c9663o2 = c9663o;
            AbstractC11047f2.m20379a(obj2, i13, this.f24306a.f24403i2, AbstractC0977g.m2520b(-824725566, new C5207g(this, i11), c9663o), c9663o2, ((i14 >> 3) & 14) | 3072 | ((i14 << 3) & 112));
        }
        C9641g1 c9641g1M18873r = c9663o2.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new C5208h(this, i13, obj2, i12);
        }
    }

    /* JADX INFO: renamed from: b */
    public final Object m12673b(int i11) {
        C5206f c5206f = this.f24307b;
        c5206f.getClass();
        C5558h c5558hM540m = c5206f.f24299a.m540m(i11);
        return ((C2232xe9c2cbff) c5558hM540m.f25462c.f22897b).invoke(Integer.valueOf(i11 - c5558hM540m.f25460a));
    }

    /* JADX INFO: renamed from: c */
    public final int m12674c() {
        C5206f c5206f = this.f24307b;
        c5206f.getClass();
        return c5206f.f24299a.f676b;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX INFO: renamed from: d */
    public final Object m12675d(int i11) {
        Object obj;
        C0222h c0222h = this.f24309d;
        Object[] objArr = (Object[]) c0222h.f677c;
        int i12 = i11 - c0222h.f676b;
        if (i12 >= 0) {
            AbstractC6405j.m14278f(objArr, "<this>");
            if (i12 <= objArr.length - 1) {
                obj = objArr[i12];
            } else {
                obj = null;
            }
        } else {
            obj = null;
        }
        if (obj != null) {
            return obj;
        }
        C5206f c5206f = this.f24307b;
        c5206f.getClass();
        int i13 = c5206f.f24299a.m540m(i11).f25460a;
        return new C5554f(i11);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5209i)) {
            return false;
        }
        return AbstractC6405j.m14274b(this.f24307b, ((C5209i) obj).f24307b);
    }

    public final int hashCode() {
        return this.f24307b.hashCode();
    }
}
