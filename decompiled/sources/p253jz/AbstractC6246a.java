package p253jz;

import java.io.EOFException;
import kotlin.jvm.internal.AbstractC6405j;
import p227iz.C5906g;
import p227iz.C5915p;
import p227iz.C5919t;
import p566xx.AbstractC12151a;

/* JADX INFO: renamed from: jz.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6246a {

    /* JADX INFO: renamed from: a */
    public static final byte[] f27688a;

    static {
        byte[] bytes = "0123456789abcdef".getBytes(AbstractC12151a.f46090a);
        AbstractC6405j.m14277e(bytes, "getBytes(...)");
        f27688a = bytes;
    }

    /* JADX INFO: renamed from: a */
    public static final String m14074a(C5906g c5906g, long j11) throws EOFException {
        if (j11 > 0) {
            long j12 = j11 - 1;
            if (c5906g.m13507F(j12) == 13) {
                String strM13512L = c5906g.m13512L(j12, AbstractC12151a.f46090a);
                c5906g.skip(2L);
                return strM13512L;
            }
        }
        String strM13512L2 = c5906g.m13512L(j11, AbstractC12151a.f46090a);
        c5906g.skip(1L);
        return strM13512L2;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00a3 A[LOOP:0: B:8:0x001e->B:49:0x00a3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:55:0x00a2 A[SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public static final int m14075b(C5906g c5906g, C5915p options, boolean z9) {
        int i11;
        int i12;
        int i13;
        C5919t c5919t;
        int i14;
        AbstractC6405j.m14278f(options, "options");
        C5919t c5919t2 = c5906g.f26511a;
        if (c5919t2 == null) {
            return z9 ? -2 : -1;
        }
        byte[] bArr = c5919t2.f26543a;
        int i15 = c5919t2.f26544b;
        int i16 = c5919t2.f26545c;
        int[] iArr = options.f26530b;
        C5919t c5919t3 = c5919t2;
        int i17 = -1;
        int i18 = 0;
        loop0: while (true) {
            int i19 = i18 + 1;
            int i21 = iArr[i18];
            int i22 = i18 + 2;
            int i23 = iArr[i19];
            if (i23 != -1) {
                i17 = i23;
            }
            if (c5919t3 == null) {
                break;
            }
            if (i21 >= 0) {
                int i24 = i15 + 1;
                int i25 = bArr[i15] & 255;
                int i26 = i22 + i21;
                while (i22 != i26) {
                    if (i25 == iArr[i22]) {
                        i11 = iArr[i22 + i21];
                        if (i24 == i16) {
                            c5919t3 = c5919t3.f26548f;
                            AbstractC6405j.m14275c(c5919t3);
                            int i27 = c5919t3.f26544b;
                            byte[] bArr2 = c5919t3.f26543a;
                            i12 = c5919t3.f26545c;
                            if (c5919t3 == c5919t2) {
                                i13 = i27;
                                bArr = bArr2;
                                c5919t3 = null;
                            } else {
                                i13 = i27;
                                bArr = bArr2;
                            }
                        } else {
                            i12 = i16;
                            i13 = i24;
                        }
                        if (i11 >= 0) {
                            return i11;
                        }
                        int i28 = i12;
                        i18 = -i11;
                        i15 = i13;
                        i16 = i28;
                    } else {
                        i22++;
                    }
                }
                return i17;
            }
            int i29 = (i21 * (-1)) + i22;
            while (true) {
                int i31 = i15 + 1;
                int i32 = i22 + 1;
                if ((bArr[i15] & 255) == iArr[i22]) {
                    boolean z11 = i32 == i29;
                    if (i31 == i16) {
                        AbstractC6405j.m14275c(c5919t3);
                        C5919t c5919t4 = c5919t3.f26548f;
                        AbstractC6405j.m14275c(c5919t4);
                        i13 = c5919t4.f26544b;
                        byte[] bArr3 = c5919t4.f26543a;
                        i14 = c5919t4.f26545c;
                        if (c5919t4 != c5919t2) {
                            c5919t = c5919t4;
                            bArr = bArr3;
                        } else {
                            if (!z11) {
                                break loop0;
                            }
                            bArr = bArr3;
                            c5919t = null;
                        }
                    } else {
                        c5919t = c5919t3;
                        i14 = i16;
                        i13 = i31;
                    }
                    if (z11) {
                        i11 = iArr[i32];
                        int i33 = i14;
                        c5919t3 = c5919t;
                        i12 = i33;
                        break;
                    }
                    i15 = i13;
                    i16 = i14;
                    c5919t3 = c5919t;
                    i22 = i32;
                }
                return i17;
            }
            if (i11 >= 0) {
                return i11;
            }
            int i210 = i12;
            i18 = -i11;
            i15 = i13;
            i16 = i210;
        }
        if (z9) {
            return -2;
        }
        return i17;
    }
}
