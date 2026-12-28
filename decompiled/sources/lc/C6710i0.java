package lc;

import java.util.ArrayList;
import java.util.Iterator;
import p392qc.C8561b;
import p545x9.AbstractC11828o6;

/* JADX INFO: renamed from: lc.i0 */
/* JADX INFO: loaded from: classes.dex */
public final class C6710i0 extends AbstractC6727z {

    /* JADX INFO: renamed from: e */
    public final EnumC6718q f29293e;

    /* JADX INFO: renamed from: f */
    public final ArrayList f29294f;

    /* JADX WARN: Illegal instructions before constructor call */
    public C6710i0(EnumC6718q enumC6718q, ArrayList arrayList) {
        int iM14852l = m14852l(arrayList);
        AbstractC6727z abstractC6727z = (AbstractC6727z) arrayList.get(0);
        super(iM14852l, m14852l(arrayList) + (abstractC6727z.mo14823c() * arrayList.size()));
        if (enumC6718q == null) {
            throw new NullPointerException("itemType == null");
        }
        this.f29294f = arrayList;
        this.f29293e = enumC6718q;
    }

    /* JADX INFO: renamed from: l */
    public static int m14852l(ArrayList arrayList) {
        try {
            return Math.max(4, ((AbstractC6727z) arrayList.get(0)).f29312a);
        } catch (IndexOutOfBoundsException unused) {
            throw new IllegalArgumentException("items.size() == 0");
        } catch (NullPointerException unused2) {
            throw new NullPointerException("items == null");
        }
    }

    @Override // lc.AbstractC6717p
    /* JADX INFO: renamed from: a */
    public final void mo14818a(C6703f c6703f) {
        Iterator it = this.f29294f.iterator();
        while (it.hasNext()) {
            ((AbstractC6727z) it.next()).mo14818a(c6703f);
        }
    }

    @Override // lc.AbstractC6717p
    /* JADX INFO: renamed from: b */
    public final EnumC6718q mo14819b() {
        return this.f29293e;
    }

    @Override // lc.AbstractC6727z
    /* JADX INFO: renamed from: i */
    public final void mo14821i(C6726y c6726y, int i11) {
        int iM14870h = i11 + this.f29312a;
        boolean z9 = true;
        int i12 = -1;
        int i13 = -1;
        for (AbstractC6727z abstractC6727z : this.f29294f) {
            int iMo14823c = abstractC6727z.mo14823c();
            int i14 = abstractC6727z.f29312a;
            if (z9) {
                z9 = false;
                i12 = iMo14823c;
                i13 = i14;
            } else {
                if (iMo14823c != i12) {
                    throw new UnsupportedOperationException("item size mismatch");
                }
                if (i14 != i13) {
                    throw new UnsupportedOperationException("item alignment mismatch");
                }
            }
            iM14870h = abstractC6727z.m14870h(c6726y, iM14870h) + iMo14823c;
        }
    }

    @Override // lc.AbstractC6727z
    /* JADX INFO: renamed from: k */
    public final void mo14822k(C6703f c6703f, C8561b c8561b) {
        ArrayList arrayList = this.f29294f;
        int size = arrayList.size();
        if (c8561b.m17661d()) {
            c8561b.m17659b(0, m14869g() + " " + mo14819b().mo13896a());
            c8561b.m17659b(4, "  size: ".concat(AbstractC11828o6.m21130c(size)));
        }
        c8561b.m17666j(size);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((AbstractC6727z) it.next()).mo14824d(c6703f, c8561b);
        }
    }

    public final String toString() {
        StringBuffer stringBuffer = new StringBuffer(100);
        stringBuffer.append(C6710i0.class.getName());
        stringBuffer.append(this.f29294f);
        return stringBuffer.toString();
    }
}
