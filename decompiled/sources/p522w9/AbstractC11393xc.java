package p522w9;

import android.os.LocaleList;
import androidx.fragment.app.C0436e0;
import java.util.ArrayList;
import p256k2.AbstractC6288d0;
import p256k2.AbstractC6300n;
import p256k2.AbstractC6310x;
import p256k2.C6286c0;
import p256k2.C6299m;
import p256k2.C6301o;
import p256k2.C6309w;
import p299m1.C7050g0;
import p306m8.C7238b;
import p333o1.AbstractC7764c;
import p333o1.C7767f;
import p334o2.AbstractC7786q;
import p334o2.C7778i;
import p334o2.C7779j;
import p334o2.C7780k;
import p384q2.AbstractC8494c;
import p384q2.C8492a;
import p384q2.C8493b;
import p467u2.C10000a;
import p467u2.C10004e;
import p467u2.C10007h;
import p467u2.C10009j;
import p467u2.C10011l;
import p467u2.C10012m;
import p467u2.C10013n;
import p467u2.InterfaceC10010k;
import p494v2.EnumC10649j;
import p500v9.C10736h;
import p578y9.AbstractC12432ha;
import p578y9.AbstractC12511m0;

/* JADX INFO: renamed from: w9.xc */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11393xc {
    /* JADX INFO: renamed from: a */
    public static final C6286c0 m20661a(C6286c0 c6286c0, EnumC10649j enumC10649j) {
        AbstractC7786q abstractC7786q;
        long j11;
        C6309w c6309w = c6286c0.f27781a;
        InterfaceC10010k interfaceC10010k = AbstractC6310x.f27904d;
        InterfaceC10010k interfaceC10010k2 = c6309w.f27886a;
        long j12 = c6309w.f27893h;
        if (interfaceC10010k2.equals(C10009j.f40945a)) {
            interfaceC10010k2 = AbstractC6310x.f27904d;
        }
        InterfaceC10010k interfaceC10010k3 = interfaceC10010k2;
        long j13 = c6309w.f27887b;
        if (AbstractC12432ha.m21945c(j13)) {
            j13 = AbstractC6310x.f27901a;
        }
        C7780k c7780k = c6309w.f27888c;
        if (c7780k == null) {
            c7780k = C7780k.f32541c;
        }
        C7780k c7780k2 = c7780k;
        C7778i c7778i = c6309w.f27889d;
        C7778i c7778i2 = new C7778i(c7778i != null ? c7778i.f32538a : 0);
        C7779j c7779j = c6309w.f27890e;
        C7779j c7779j2 = new C7779j(c7779j != null ? c7779j.f32539a : 1);
        AbstractC7786q abstractC7786q2 = c6309w.f27891f;
        if (abstractC7786q2 == null) {
            abstractC7786q2 = AbstractC7786q.f32548a;
        }
        String str = c6309w.f27892g;
        if (str == null) {
            str = "";
        }
        if (AbstractC12432ha.m21945c(j12)) {
            j12 = AbstractC6310x.f27902b;
        }
        long j14 = j12;
        C10000a c10000a = c6309w.f27894i;
        C10000a c10000a2 = new C10000a(c10000a != null ? c10000a.f40931a : 0.0f);
        C10011l c10011l = c6309w.f27895j;
        if (c10011l == null) {
            c10011l = C10011l.f40946c;
        }
        C10011l c10011l2 = c10011l;
        C8493b c8493b = c6309w.f27896k;
        if (c8493b == null) {
            C8493b c8493b2 = C8493b.f36007c;
            C7238b c7238b = AbstractC8494c.f36010a;
            c7238b.getClass();
            LocaleList localeList = LocaleList.getDefault();
            synchronized (((C10736h) c7238b.f30699d)) {
                abstractC7786q = abstractC7786q2;
                try {
                    C8493b c8493b3 = (C8493b) c7238b.f30698c;
                    if (c8493b3 == null || localeList != ((LocaleList) c7238b.f30697b)) {
                        int size = localeList.size();
                        ArrayList arrayList = new ArrayList(size);
                        int i11 = 0;
                        while (i11 < size) {
                            arrayList.add(new C8492a(localeList.get(i11)));
                            i11++;
                            size = size;
                            j13 = j13;
                        }
                        j11 = j13;
                        C8493b c8493b4 = new C8493b(arrayList);
                        c7238b.f30697b = localeList;
                        c7238b.f30698c = c8493b4;
                        c8493b = c8493b4;
                    } else {
                        j11 = j13;
                        c8493b = c8493b3;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } else {
            abstractC7786q = abstractC7786q2;
            j11 = j13;
        }
        long j15 = c6309w.f27897l;
        if (j15 == 16) {
            j15 = AbstractC6310x.f27903c;
        }
        C10007h c10007h = c6309w.f27898m;
        if (c10007h == null) {
            c10007h = C10007h.f40941b;
        }
        C7050g0 c7050g0 = c6309w.f27899n;
        if (c7050g0 == null) {
            c7050g0 = C7050g0.f30176d;
        }
        AbstractC7764c abstractC7764c = c6309w.f27900o;
        if (abstractC7764c == null) {
            abstractC7764c = C7767f.f32519b;
        }
        C6309w c6309w2 = new C6309w(interfaceC10010k3, j11, c7780k2, c7778i2, c7779j2, abstractC7786q, str, j14, c10000a2, c10011l2, c8493b, j15, c10007h, c7050g0, abstractC7764c);
        C6299m c6299m = c6286c0.f27782b;
        int i12 = AbstractC6300n.f27814b;
        int i13 = c6299m.f27804a;
        long j16 = c6299m.f27806c;
        int i14 = 5;
        if (i13 == Integer.MIN_VALUE) {
            i13 = 5;
        }
        int i15 = c6299m.f27805b;
        if (i15 == 3) {
            int i16 = AbstractC6288d0.f27785a[enumC10649j.ordinal()];
            if (i16 == 1) {
                i14 = 4;
            } else if (i16 != 2) {
                throw new C0436e0(7);
            }
        } else if (i15 == Integer.MIN_VALUE) {
            int i17 = AbstractC6288d0.f27785a[enumC10649j.ordinal()];
            if (i17 == 1) {
                i14 = 1;
            } else {
                if (i17 != 2) {
                    throw new C0436e0(7);
                }
                i14 = 2;
            }
        } else {
            i14 = i15;
        }
        if (AbstractC12432ha.m21945c(j16)) {
            j16 = AbstractC6300n.f27813a;
        }
        long j17 = j16;
        C10012m c10012m = c6299m.f27807d;
        if (c10012m == null) {
            c10012m = C10012m.f40949c;
        }
        C6301o c6301o = c6299m.f27808e;
        C10004e c10004e = c6299m.f27809f;
        int i18 = c6299m.f27810g;
        if (i18 == 0) {
            i18 = AbstractC12511m0.f46824a;
        }
        int i19 = i18;
        int i21 = c6299m.f27811h;
        int i22 = i21 == Integer.MIN_VALUE ? 1 : i21;
        C10013n c10013n = c6299m.f27812i;
        if (c10013n == null) {
            c10013n = C10013n.f40952c;
        }
        return new C6286c0(c6309w2, new C6299m(i13, i14, j17, c10012m, c6301o, c10004e, i19, i22, c10013n), c6286c0.f27783c);
    }
}
