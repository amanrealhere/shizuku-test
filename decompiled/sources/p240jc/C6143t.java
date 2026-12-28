package p240jc;

import aq.C0726b0;
import cz.C3590c0;
import nc.AbstractC7526f;
import nc.C7521a;
import nc.C7522b;
import nc.C7527g;
import nc.C7531k;
import nc.C7532l;
import p004a3.C0076d;
import p088d9.C3977g;
import p142f8.C4652l;
import p143f9.C4679l;
import p306m8.C7238b;

/* JADX INFO: renamed from: jc.t */
/* JADX INFO: loaded from: classes.dex */
public final class C6143t {

    /* JADX INFO: renamed from: a */
    public final C7238b f27428a;

    /* JADX INFO: renamed from: b */
    public final C0076d f27429b;

    /* JADX INFO: renamed from: c */
    public final C4679l f27430c;

    /* JADX INFO: renamed from: d */
    public final C0726b0 f27431d;

    /* JADX INFO: renamed from: e */
    public final int f27432e;

    /* JADX INFO: renamed from: f */
    public int[] f27433f = null;

    /* JADX INFO: renamed from: g */
    public final int f27434g;

    /* JADX INFO: renamed from: h */
    public final boolean f27435h;

    public C6143t(C7238b c7238b, int i11, C3977g c3977g) {
        this.f27428a = c7238b;
        this.f27429b = new C0076d(c7238b);
        this.f27434g = i11;
        boolean[] zArr = {true};
        C7522b c7522b = (C7522b) c7238b.f30697b;
        Object[] objArr = c7522b.f36185b;
        if (c7522b.f31417d == -1) {
            C4652l c4652l = new C4652l(3);
            c4652l.f22831b = 0;
            int length = objArr.length;
            for (int i12 = 0; i12 < length; i12++) {
                C7527g c7527g = ((C7521a) c7522b.m17672d(i12)).f31413b;
                int length2 = c7527g.f36185b.length;
                for (int i13 = 0; i13 < length2; i13++) {
                    ((AbstractC7526f) c7527g.m17672d(i13)).mo16053c(c4652l);
                }
            }
            c7522b.f31417d = c4652l.f22831b;
        }
        int i14 = c7522b.f31417d;
        C3590c0 c3590c0 = new C3590c0();
        c3590c0.f19439c = zArr;
        c3590c0.f19437a = i14;
        c3590c0.f19438b = i11;
        int length3 = objArr.length;
        for (int i15 = 0; i15 < length3; i15++) {
            C7527g c7527g2 = ((C7521a) c7522b.m17672d(i15)).f31413b;
            int length4 = c7527g2.f36185b.length;
            for (int i16 = 0; i16 < length4; i16++) {
                ((AbstractC7526f) c7527g2.m17672d(i16)).mo16053c(c3590c0);
            }
        }
        this.f27435h = zArr[0];
        int length5 = objArr.length * 3;
        int length6 = 0;
        for (Object obj : objArr) {
            C7521a c7521a = (C7521a) obj;
            if (c7521a != null) {
                length6 += c7521a.f31413b.f36185b.length;
            }
        }
        int i17 = length6 + length5;
        if (c7522b.f31417d == -1) {
            C4652l c4652l2 = new C4652l(3);
            c4652l2.f22831b = 0;
            int length7 = objArr.length;
            for (int i18 = 0; i18 < length7; i18++) {
                C7527g c7527g3 = ((C7521a) c7522b.m17672d(i18)).f31413b;
                int length8 = c7527g3.f36185b.length;
                for (int i19 = 0; i19 < length8; i19++) {
                    ((AbstractC7526f) c7527g3.m17672d(i19)).mo16053c(c4652l2);
                }
            }
            c7522b.f31417d = c4652l2.f22831b;
        }
        int i21 = c7522b.f31417d + (this.f27435h ? 0 : this.f27434g);
        this.f27432e = i21;
        C4679l c4679l = new C4679l(c3977g, i17, length5, i21);
        this.f27430c = c4679l;
        this.f27431d = new C0726b0(this, c4679l);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0013  */
    /* JADX INFO: renamed from: a */
    public static C7532l m13920a(AbstractC7526f abstractC7526f, C7531k c7531k) {
        C7532l c7532lM16062i = abstractC7526f.f31430d;
        int i11 = abstractC7526f.f31427a.f31440a;
        if (i11 != 14 && i11 != 16) {
            switch (i11) {
                case 20:
                case 21:
                case 22:
                    if (c7532lM16062i.f36185b.length == 2) {
                        c7532lM16062i = C7532l.m16062i((C7531k) c7532lM16062i.m17672d(1), (C7531k) c7532lM16062i.m17672d(0));
                    }
                    break;
            }
        } else if (c7532lM16062i.f36185b.length == 2 && c7531k.f31435a == ((C7531k) c7532lM16062i.m17672d(1)).f31435a) {
            c7532lM16062i = C7532l.m16062i((C7531k) c7532lM16062i.m17672d(1), (C7531k) c7532lM16062i.m17672d(0));
        }
        if (c7531k == null) {
            return c7532lM16062i;
        }
        int length = c7532lM16062i.f36185b.length;
        C7532l c7532l = new C7532l(length + 1);
        int i12 = 0;
        while (i12 < length) {
            int i13 = i12 + 1;
            c7532l.m17673e(i13, c7532lM16062i.m17672d(i12));
            i12 = i13;
        }
        c7532l.m17673e(0, c7531k);
        if (!c7532lM16062i.f36196a) {
            c7532l.f36196a = false;
        }
        return c7532l;
    }
}
