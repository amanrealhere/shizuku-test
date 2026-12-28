package lc;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import p004a3.C0079g;
import p392qc.C8561b;
import p392qc.C8563d;

/* JADX INFO: renamed from: lc.y */
/* JADX INFO: loaded from: classes.dex */
public final class C6726y extends AbstractC6698c0 {

    /* JADX INFO: renamed from: j */
    public static final C0079g f29307j = new C0079g(17);

    /* JADX INFO: renamed from: f */
    public final ArrayList f29308f;

    /* JADX INFO: renamed from: g */
    public final HashMap f29309g;

    /* JADX INFO: renamed from: h */
    public final EnumC6725x f29310h;

    /* JADX INFO: renamed from: i */
    public int f29311i;

    public C6726y(String str, C6703f c6703f, int i11, EnumC6725x enumC6725x) {
        super(str, c6703f, i11);
        this.f29308f = new ArrayList(100);
        this.f29309g = new HashMap(100);
        this.f29310h = enumC6725x;
        this.f29311i = -1;
    }

    @Override // lc.AbstractC6698c0
    /* JADX INFO: renamed from: a */
    public final int mo14839a(AbstractC6717p abstractC6717p) {
        return ((AbstractC6727z) abstractC6717p).m14868f();
    }

    @Override // lc.AbstractC6698c0
    /* JADX INFO: renamed from: c */
    public final Collection mo14831c() {
        return this.f29308f;
    }

    @Override // lc.AbstractC6698c0
    /* JADX INFO: renamed from: e */
    public final void mo14842e() {
        int i11 = 0;
        while (true) {
            ArrayList arrayList = this.f29308f;
            int size = arrayList.size();
            if (i11 >= size) {
                return;
            }
            while (i11 < size) {
                ((AbstractC6727z) arrayList.get(i11)).mo14818a(this.f29259b);
                i11++;
            }
        }
    }

    @Override // lc.AbstractC6698c0
    /* JADX INFO: renamed from: h */
    public final int mo14845h() {
        m14843f();
        return this.f29311i;
    }

    @Override // lc.AbstractC6698c0
    /* JADX INFO: renamed from: j */
    public final void mo14847j(C8561b c8561b) {
        boolean zM17661d = c8561b.m17661d();
        boolean z9 = true;
        int iMo14823c = 0;
        for (AbstractC6727z abstractC6727z : this.f29308f) {
            if (zM17661d) {
                if (z9) {
                    z9 = false;
                } else {
                    c8561b.m17659b(0, "\n");
                }
            }
            int i11 = abstractC6727z.f29312a - 1;
            int i12 = (~i11) & (iMo14823c + i11);
            if (iMo14823c != i12) {
                c8561b.m17670n(i12 - iMo14823c);
                iMo14823c = i12;
            }
            abstractC6727z.mo14824d(this.f29259b, c8561b);
            iMo14823c += abstractC6727z.mo14823c();
        }
        if (iMo14823c != this.f29311i) {
            throw new RuntimeException("output size mismatch");
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m14865k(AbstractC6727z abstractC6727z) {
        m14844g();
        try {
            if (abstractC6727z.f29312a > this.f29260c) {
                throw new IllegalArgumentException("incompatible item alignment");
            }
            this.f29308f.add(abstractC6727z);
        } catch (NullPointerException unused) {
            throw new NullPointerException("item == null");
        }
    }

    /* JADX INFO: renamed from: l */
    public final AbstractC6727z m14866l(AbstractC6727z abstractC6727z) {
        m14844g();
        HashMap map = this.f29309g;
        AbstractC6727z abstractC6727z2 = (AbstractC6727z) map.get(abstractC6727z);
        if (abstractC6727z2 != null) {
            return abstractC6727z2;
        }
        m14865k(abstractC6727z);
        map.put(abstractC6727z, abstractC6727z);
        return abstractC6727z;
    }

    /* JADX INFO: renamed from: m */
    public final void m14867m() {
        m14843f();
        int i11 = AbstractC6724w.f29306a[this.f29310h.ordinal()];
        ArrayList arrayList = this.f29308f;
        if (i11 == 1) {
            Collections.sort(arrayList);
        } else if (i11 == 2) {
            Collections.sort(arrayList, f29307j);
        }
        int size = arrayList.size();
        int iMo14823c = 0;
        for (int i12 = 0; i12 < size; i12++) {
            AbstractC6727z abstractC6727z = (AbstractC6727z) arrayList.get(i12);
            try {
                int iM14870h = abstractC6727z.m14870h(this, iMo14823c);
                if (iM14870h < iMo14823c) {
                    throw new RuntimeException("bogus place() result for " + abstractC6727z);
                }
                iMo14823c = abstractC6727z.mo14823c() + iM14870h;
            } catch (RuntimeException e2) {
                throw C8563d.m17671a(e2, "...while placing " + abstractC6727z);
            }
        }
        this.f29311i = iMo14823c;
    }
}
