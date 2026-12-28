package p578y9;

import androidx.datastore.preferences.protobuf.C0371k;
import b50.AbstractC1064d;
import p005a4.C0099k;
import p474u9.C10205n6;
import r50.C8886s;
import v30.AbstractC10672m;
import v30.C10666g;
import v30.C10667h;
import v30.C10668i;
import v30.C10669j;
import v30.C10677r;

/* JADX INFO: renamed from: y9.ka */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12485ka {
    /* JADX INFO: renamed from: a */
    public static C10677r m21992a(C10205n6 c10205n6, C8886s c8886s, C10669j c10669j) {
        int i11;
        long j11;
        double d11;
        int i12;
        int i13;
        int i14;
        int iCeil = ((C0371k) c10205n6.f41256a).f1677d;
        byte[][] bArrM22011c = AbstractC12503la.m22011c((byte[][]) c8886s.f37036a);
        C10677r[] c10677rArr = new C10677r[bArrM22011c.length];
        for (int i15 = 0; i15 < bArrM22011c.length; i15++) {
            c10677rArr[i15] = new C10677r(0, bArrM22011c[i15]);
        }
        C10668i c10668i = new C10668i(0);
        c10668i.f42605c = c10669j.f42603a;
        c10668i.f42604b = c10669j.f42604b;
        c10668i.f42592e = c10669j.f42595e;
        c10668i.f42593f = 0;
        c10668i.f42594g = c10669j.f42597g;
        c10668i.f42606d = c10669j.f42606d;
        C10669j c10669j2 = new C10669j(c10668i);
        while (iCeil > 1) {
            int i16 = 0;
            while (true) {
                i11 = c10669j2.f42606d;
                j11 = c10669j2.f42604b;
                d11 = iCeil / 2;
                int iFloor = (int) Math.floor(d11);
                i12 = c10669j2.f42596f;
                i13 = c10669j2.f42595e;
                i14 = c10669j2.f42603a;
                if (i16 >= iFloor) {
                    break;
                }
                C10668i c10668i2 = new C10668i(0);
                c10668i2.f42605c = i14;
                c10668i2.f42604b = j11;
                c10668i2.f42592e = i13;
                c10668i2.f42593f = i12;
                c10668i2.f42594g = i16;
                c10668i2.f42606d = i11;
                C10669j c10669j3 = new C10669j(c10668i2);
                int i17 = i16 * 2;
                c10677rArr[i16] = m21993b(c10205n6, c10677rArr[i17], c10677rArr[i17 + 1], c10669j3);
                i16++;
                c10669j2 = c10669j3;
            }
            if (iCeil % 2 == 1) {
                c10677rArr[(int) Math.floor(d11)] = c10677rArr[iCeil - 1];
            }
            iCeil = (int) Math.ceil(((double) iCeil) / 2.0d);
            C10668i c10668i3 = new C10668i(0);
            c10668i3.f42605c = i14;
            c10668i3.f42604b = j11;
            c10668i3.f42592e = i13;
            c10668i3.f42593f = i12 + 1;
            c10668i3.f42594g = c10669j2.f42597g;
            c10668i3.f42606d = i11;
            c10669j2 = new C10669j(c10668i3);
        }
        return c10677rArr[0];
    }

    /* JADX INFO: renamed from: b */
    public static C10677r m21993b(C10205n6 c10205n6, C10677r c10677r, C10677r c10677r2, AbstractC10672m abstractC10672m) {
        if (c10677r == null) {
            throw new NullPointerException("left == null");
        }
        int i11 = c10677r.f42633a;
        if (c10677r2 == null) {
            throw new NullPointerException("right == null");
        }
        if (i11 != c10677r2.f42633a) {
            throw new IllegalStateException("height of both nodes must be equal");
        }
        byte[] bArr = (byte[]) c10205n6.f41259d;
        C0099k c0099k = (C0099k) c10205n6.f41257b;
        byte[] bArrM2647h = AbstractC1064d.m2647h(bArr);
        if (abstractC10672m instanceof C10669j) {
            C10669j c10669j = (C10669j) abstractC10672m;
            C10668i c10668i = new C10668i(0);
            c10668i.f42605c = c10669j.f42603a;
            c10668i.f42604b = c10669j.f42604b;
            c10668i.f42592e = c10669j.f42595e;
            c10668i.f42593f = c10669j.f42596f;
            c10668i.f42594g = c10669j.f42597g;
            c10668i.f42606d = 0;
            abstractC10672m = new C10669j(c10668i);
        } else if (abstractC10672m instanceof C10667h) {
            C10667h c10667h = (C10667h) abstractC10672m;
            C10666g c10666g = new C10666g();
            c10666g.f42605c = c10667h.f42603a;
            c10666g.f42604b = c10667h.f42604b;
            c10666g.f42588e = c10667h.f42590e;
            c10666g.f42589f = c10667h.f42591f;
            c10666g.f42606d = 0;
            abstractC10672m = new C10667h(c10666g);
        }
        byte[] bArrM315l = c0099k.m315l(bArrM2647h, abstractC10672m.mo20014a());
        if (abstractC10672m instanceof C10669j) {
            C10669j c10669j2 = (C10669j) abstractC10672m;
            C10668i c10668i2 = new C10668i(0);
            c10668i2.f42605c = c10669j2.f42603a;
            c10668i2.f42604b = c10669j2.f42604b;
            c10668i2.f42592e = c10669j2.f42595e;
            c10668i2.f42593f = c10669j2.f42596f;
            c10668i2.f42594g = c10669j2.f42597g;
            c10668i2.f42606d = 1;
            abstractC10672m = new C10669j(c10668i2);
        } else if (abstractC10672m instanceof C10667h) {
            C10667h c10667h2 = (C10667h) abstractC10672m;
            C10666g c10666g2 = new C10666g();
            c10666g2.f42605c = c10667h2.f42603a;
            c10666g2.f42604b = c10667h2.f42604b;
            c10666g2.f42588e = c10667h2.f42590e;
            c10666g2.f42589f = c10667h2.f42591f;
            c10666g2.f42606d = 1;
            abstractC10672m = new C10667h(c10666g2);
        }
        byte[] bArrM315l2 = c0099k.m315l(bArrM2647h, abstractC10672m.mo20014a());
        if (abstractC10672m instanceof C10669j) {
            C10669j c10669j3 = (C10669j) abstractC10672m;
            C10668i c10668i3 = new C10668i(0);
            c10668i3.f42605c = c10669j3.f42603a;
            c10668i3.f42604b = c10669j3.f42604b;
            c10668i3.f42592e = c10669j3.f42595e;
            c10668i3.f42593f = c10669j3.f42596f;
            c10668i3.f42594g = c10669j3.f42597g;
            c10668i3.f42606d = 2;
            abstractC10672m = new C10669j(c10668i3);
        } else if (abstractC10672m instanceof C10667h) {
            C10667h c10667h3 = (C10667h) abstractC10672m;
            C10666g c10666g3 = new C10666g();
            c10666g3.f42605c = c10667h3.f42603a;
            c10666g3.f42604b = c10667h3.f42604b;
            c10666g3.f42588e = c10667h3.f42590e;
            c10666g3.f42589f = c10667h3.f42591f;
            c10666g3.f42606d = 2;
            abstractC10672m = new C10667h(c10666g3);
        }
        byte[] bArrM315l3 = c0099k.m315l(bArrM2647h, abstractC10672m.mo20014a());
        int i12 = ((C0371k) c10205n6.f41256a).f1675b;
        int i13 = i12 * 2;
        byte[] bArr2 = new byte[i13];
        for (int i14 = 0; i14 < i12; i14++) {
            bArr2[i14] = (byte) (AbstractC12503la.m22010b(c10677r.f42634b)[i14] ^ bArrM315l2[i14]);
        }
        for (int i15 = 0; i15 < i12; i15++) {
            bArr2[i15 + i12] = (byte) (AbstractC12503la.m22010b(c10677r2.f42634b)[i15] ^ bArrM315l3[i15]);
        }
        int length = bArrM315l.length;
        int i16 = c0099k.f267b;
        if (length != i16) {
            throw new IllegalArgumentException("wrong key length");
        }
        if (i13 == i16 * 2) {
            return new C10677r(i11, c0099k.m320q(1, bArrM315l, bArr2));
        }
        throw new IllegalArgumentException("wrong in length");
    }
}
