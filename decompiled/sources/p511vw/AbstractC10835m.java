package p511vw;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p036bq.C1192c;

/* JADX INFO: renamed from: vw.m */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC10835m extends AbstractC10839p {

    /* JADX INFO: renamed from: a */
    public final C10827i f43158a;

    public AbstractC10835m() {
        this.f43158a = new C10827i();
    }

    /* JADX INFO: renamed from: i */
    public final boolean m20211i() {
        C10812a0 c10812a0 = this.f43158a.f43152a;
        for (int i11 = 0; i11 < c10812a0.f43118b.size(); i11++) {
            if (!C10827i.m20198e((Map.Entry) c10812a0.f43118b.get(i11))) {
                return false;
            }
        }
        Iterator it = c10812a0.m20147c().iterator();
        while (it.hasNext()) {
            if (!C10827i.m20198e((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: j */
    public final int m20212j() {
        C10812a0 c10812a0 = this.f43158a.f43152a;
        int iM20197d = 0;
        for (int i11 = 0; i11 < c10812a0.f43118b.size(); i11++) {
            Map.Entry entry = (Map.Entry) c10812a0.f43118b.get(i11);
            iM20197d += C10827i.m20197d((C10837n) entry.getKey(), entry.getValue());
        }
        for (Map.Entry entry2 : c10812a0.m20147c()) {
            iM20197d += C10827i.m20197d((C10837n) entry2.getKey(), entry2.getValue());
        }
        return iM20197d;
    }

    /* JADX INFO: renamed from: k */
    public final Object m20213k(C10838o c10838o) {
        m20217p(c10838o);
        C10837n c10837n = c10838o.f43165d;
        Object obj = this.f43158a.f43152a.get(c10837n);
        if (obj == null) {
            return c10838o.f43163b;
        }
        if (!c10837n.f43161c) {
            return c10838o.m20218a(obj);
        }
        if (c10837n.f43160b.m20209a() != EnumC10836m0.ENUM) {
            return obj;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = ((List) obj).iterator();
        while (it.hasNext()) {
            arrayList.add(c10838o.m20218a(it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m20214l(C10838o c10838o) {
        m20217p(c10838o);
        C10837n c10837n = c10838o.f43165d;
        C10827i c10827i = this.f43158a;
        c10827i.getClass();
        if (c10837n.f43161c) {
            throw new IllegalArgumentException("hasField() can only be called on non-repeated fields.");
        }
        return c10827i.f43152a.get(c10837n) != null;
    }

    /* JADX INFO: renamed from: n */
    public final void m20215n() {
        this.f43158a.m20204f();
    }

    /* JADX WARN: Code duplicated, block: B:4:0x001a  */
    /* JADX INFO: renamed from: o */
    public final boolean m20216o(C10819e c10819e, C1192c c1192c, C10823g c10823g, int i11) throws C10843t {
        boolean z9;
        boolean z11;
        Object objMo17378c;
        AbstractC10811a abstractC10811a;
        int i12 = i11 & 7;
        C10838o c10838o = (C10838o) c10823g.f43147a.get(new C10821f(i11 >>> 3, mo17390a()));
        if (c10838o == null) {
            z11 = true;
            z9 = false;
        } else {
            C10837n c10837n = c10838o.f43165d;
            EnumC10834l0 enumC10834l0 = c10837n.f43160b;
            C10827i c10827i = C10827i.f43151c;
            if (i12 == enumC10834l0.m20210b()) {
                z11 = false;
                z9 = false;
            } else if (c10837n.f43161c && c10837n.f43160b.mo20207c() && i12 == 2) {
                z9 = true;
                z11 = false;
            } else {
                z11 = true;
                z9 = false;
            }
        }
        if (z11) {
            return c10819e.m20188q(i11, c1192c);
        }
        AbstractC10831k abstractC10831kMo17393d = null;
        C10827i c10827i2 = this.f43158a;
        if (z9) {
            int iM20175d = c10819e.m20175d(c10819e.m20182k());
            C10837n c10837n2 = c10838o.f43165d;
            if (c10837n2.f43160b != EnumC10834l0.ENUM) {
                while (c10819e.m20173b() > 0) {
                    c10827i2.m20202a(c10837n2, C10827i.m20199h(c10819e, c10837n2.f43160b));
                }
            } else if (c10819e.m20173b() > 0) {
                c10819e.m20182k();
                throw null;
            }
            c10819e.m20174c(iM20175d);
            return true;
        }
        int[] iArr = AbstractC10829j.f43154a;
        C10837n c10837n3 = c10838o.f43165d;
        EnumC10834l0 enumC10834l1 = c10837n3.f43160b;
        boolean z12 = c10837n3.f43161c;
        int i13 = iArr[enumC10834l1.m20209a().ordinal()];
        if (i13 == 1) {
            if (!z12 && (abstractC10811a = (AbstractC10811a) c10827i2.f43152a.get(c10837n3)) != null) {
                abstractC10831kMo17393d = abstractC10811a.mo17394e();
            }
            if (abstractC10831kMo17393d == null) {
                abstractC10831kMo17393d = c10838o.f43164c.mo17393d();
            }
            if (enumC10834l1 == EnumC10834l0.GROUP) {
                int i14 = c10837n3.f43159a;
                int i15 = c10819e.f43139i;
                if (i15 >= 64) {
                    throw new C10843t("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
                }
                c10819e.f43139i = i15 + 1;
                abstractC10831kMo17393d.mo17379d(c10819e, c10823g);
                c10819e.m20172a((i14 << 3) | 4);
                c10819e.f43139i--;
            } else {
                int iM20182k = c10819e.m20182k();
                if (c10819e.f43139i >= 64) {
                    throw new C10843t("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
                }
                int iM20175d2 = c10819e.m20175d(iM20182k);
                c10819e.f43139i++;
                abstractC10831kMo17393d.mo17379d(c10819e, c10823g);
                c10819e.m20172a(0);
                c10819e.f43139i--;
                c10819e.m20174c(iM20175d2);
            }
            objMo17378c = abstractC10831kMo17393d.mo17378c();
        } else {
            if (i13 == 2) {
                c10819e.m20182k();
                throw null;
            }
            objMo17378c = C10827i.m20199h(c10819e, enumC10834l1);
        }
        if (z12) {
            c10827i2.m20202a(c10837n3, c10838o.m20219b(objMo17378c));
            return true;
        }
        c10827i2.m20206i(c10837n3, c10838o.m20219b(objMo17378c));
        return true;
    }

    /* JADX INFO: renamed from: p */
    public final void m20217p(C10838o c10838o) {
        if (c10838o.f43162a != mo17390a()) {
            throw new IllegalArgumentException("This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings.");
        }
    }

    public AbstractC10835m(AbstractC10833l abstractC10833l) {
        abstractC10833l.f43156b.m20204f();
        abstractC10833l.f43157c = false;
        this.f43158a = abstractC10833l.f43156b;
    }
}
