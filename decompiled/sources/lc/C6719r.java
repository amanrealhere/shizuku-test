package lc;

import java.util.ArrayList;
import p392qc.C8561b;
import p545x9.AbstractC11828o6;

/* JADX INFO: renamed from: lc.r */
/* JADX INFO: loaded from: classes.dex */
public final class C6719r extends AbstractC6727z {

    /* JADX INFO: renamed from: H */
    public final int f29300H;

    /* JADX INFO: renamed from: e */
    public final EnumC6718q f29301e;

    /* JADX INFO: renamed from: f */
    public final AbstractC6698c0 f29302f;

    /* JADX INFO: renamed from: s */
    public final AbstractC6717p f29303s;

    public C6719r(EnumC6718q enumC6718q, AbstractC6698c0 abstractC6698c0, AbstractC6717p abstractC6717p, AbstractC6717p abstractC6717p2, int i11) {
        super(4, 12);
        if (enumC6718q == null) {
            throw new NullPointerException("type == null");
        }
        if (abstractC6717p == null) {
            throw new NullPointerException("firstItem == null");
        }
        if (abstractC6717p2 == null) {
            throw new NullPointerException("lastItem == null");
        }
        if (i11 <= 0) {
            throw new IllegalArgumentException("itemCount <= 0");
        }
        this.f29301e = enumC6718q;
        this.f29302f = abstractC6698c0;
        this.f29303s = abstractC6717p;
        this.f29300H = i11;
    }

    /* JADX INFO: renamed from: l */
    public static void m14862l(AbstractC6698c0[] abstractC6698c0Arr, C6726y c6726y) {
        if (abstractC6698c0Arr == null) {
            throw new NullPointerException("sections == null");
        }
        if (c6726y.f29308f.size() != 0) {
            throw new IllegalArgumentException("mapSection.items().size() != 0");
        }
        ArrayList arrayList = new ArrayList(50);
        for (AbstractC6698c0 abstractC6698c0 : abstractC6698c0Arr) {
            int i11 = 0;
            EnumC6718q enumC6718q = null;
            AbstractC6717p abstractC6717p = null;
            AbstractC6717p abstractC6717p2 = null;
            for (AbstractC6717p abstractC6717p3 : abstractC6698c0.mo14831c()) {
                EnumC6718q enumC6718qMo14819b = abstractC6717p3.mo14819b();
                if (enumC6718qMo14819b != enumC6718q) {
                    if (i11 != 0) {
                        arrayList.add(new C6719r(enumC6718q, abstractC6698c0, abstractC6717p, abstractC6717p2, i11));
                    }
                    i11 = 0;
                    abstractC6717p = abstractC6717p3;
                    enumC6718q = enumC6718qMo14819b;
                }
                i11++;
                abstractC6717p2 = abstractC6717p3;
            }
            if (i11 != 0) {
                arrayList.add(new C6719r(enumC6718q, abstractC6698c0, abstractC6717p, abstractC6717p2, i11));
            } else if (abstractC6698c0 == c6726y) {
                arrayList.add(new C6719r(c6726y));
            }
        }
        c6726y.m14865k(new C6710i0(EnumC6718q.TYPE_MAP_LIST, arrayList));
    }

    @Override // lc.AbstractC6717p
    /* JADX INFO: renamed from: a */
    public final void mo14818a(C6703f c6703f) {
    }

    @Override // lc.AbstractC6717p
    /* JADX INFO: renamed from: b */
    public final EnumC6718q mo14819b() {
        return EnumC6718q.TYPE_MAP_ITEM;
    }

    @Override // lc.AbstractC6727z
    /* JADX INFO: renamed from: k */
    public final void mo14822k(C6703f c6703f, C8561b c8561b) {
        EnumC6718q enumC6718q = this.f29301e;
        int iM14860c = enumC6718q.m14860c();
        AbstractC6698c0 abstractC6698c0 = this.f29302f;
        AbstractC6717p abstractC6717p = this.f29303s;
        int iM14840b = abstractC6717p == null ? abstractC6698c0.m14840b() : abstractC6698c0.mo14839a(abstractC6717p);
        boolean zM17661d = c8561b.m17661d();
        int i11 = this.f29300H;
        if (zM17661d) {
            c8561b.m17659b(0, m14869g() + ' ' + enumC6718q.m14861d() + " map");
            StringBuilder sb2 = new StringBuilder("  type:   ");
            sb2.append(AbstractC11828o6.m21129b(iM14860c));
            sb2.append(" // ");
            sb2.append(enumC6718q.toString());
            c8561b.m17659b(2, sb2.toString());
            c8561b.m17659b(2, "  unused: 0");
            c8561b.m17659b(4, "  size:   ".concat(AbstractC11828o6.m21130c(i11)));
            c8561b.m17659b(4, "  offset: ".concat(AbstractC11828o6.m21130c(iM14840b)));
        }
        c8561b.m17667k(iM14860c);
        c8561b.m17667k(0);
        c8561b.m17666j(i11);
        c8561b.m17666j(iM14840b);
    }

    public final String toString() {
        StringBuffer stringBuffer = new StringBuffer(100);
        stringBuffer.append(C6719r.class.getName());
        stringBuffer.append('{');
        stringBuffer.append(this.f29302f.toString());
        stringBuffer.append(' ');
        stringBuffer.append(this.f29301e.mo13896a());
        stringBuffer.append('}');
        return stringBuffer.toString();
    }

    public C6719r(C6726y c6726y) {
        super(4, 12);
        if (c6726y != null) {
            this.f29301e = EnumC6718q.TYPE_MAP_LIST;
            this.f29302f = c6726y;
            this.f29303s = null;
            this.f29300H = 1;
            return;
        }
        throw new NullPointerException("section == null");
    }
}
