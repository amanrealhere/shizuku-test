package p450t0;

import android.os.Trace;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6406k;
import p080d1.AbstractC3709o;
import p080d1.C3693c;
import p492v0.C10629d;
import p600z.C12958y;

/* JADX INFO: renamed from: t0.i1 */
/* JADX INFO: loaded from: classes.dex */
public final class C9647i1 extends AbstractC6406k implements Function1 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ List f39812H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ C12958y f39813L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ Set f39814M;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9653k1 f39815b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C12958y f39816c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C12958y f39817d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ List f39818e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ List f39819f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C12958y f39820s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9647i1(C9653k1 c9653k1, C12958y c12958y, C12958y c12958y2, List list, List list2, C12958y c12958y3, List list3, C12958y c12958y4, Set set) {
        super(1);
        this.f39815b = c9653k1;
        this.f39816c = c12958y;
        this.f39817d = c12958y2;
        this.f39818e = list;
        this.f39819f = list2;
        this.f39820s = c12958y3;
        this.f39812H = list3;
        this.f39813L = c12958y4;
        this.f39814M = set;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x016a  */
    /* JADX WARN: Code duplicated, block: B:105:0x0179 A[Catch: all -> 0x019b, Exception -> 0x019d, TryCatch #9 {Exception -> 0x019d, blocks: (B:100:0x0161, B:103:0x016b, B:105:0x0179, B:107:0x0185, B:109:0x018b), top: B:221:0x0161, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:107:0x0185 A[Catch: all -> 0x019b, Exception -> 0x019d, TryCatch #9 {Exception -> 0x019d, blocks: (B:100:0x0161, B:103:0x016b, B:105:0x0179, B:107:0x0185, B:109:0x018b), top: B:221:0x0161, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:109:0x018b A[Catch: all -> 0x019b, Exception -> 0x019d, TRY_LEAVE, TryCatch #9 {Exception -> 0x019d, blocks: (B:100:0x0161, B:103:0x016b, B:105:0x0179, B:107:0x0185, B:109:0x018b), top: B:221:0x0161, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:119:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:121:0x01af A[LOOP:2: B:103:0x016b->B:121:0x01af, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:128:0x01c7 A[Catch: all -> 0x02cb, TryCatch #5 {all -> 0x02cb, blocks: (B:29:0x0065, B:30:0x006a, B:40:0x0088, B:41:0x0089, B:42:0x008f, B:44:0x0096, B:47:0x009e, B:60:0x00ce, B:67:0x00e4, B:91:0x0143, B:98:0x015b, B:122:0x01b4, B:128:0x01c7, B:129:0x01c9, B:131:0x01cd, B:132:0x01ce, B:134:0x01e1, B:135:0x01e2, B:126:0x01c3, B:127:0x01c6, B:125:0x01be, B:95:0x0151, B:96:0x0154, B:94:0x014d, B:65:0x00e0, B:66:0x00e3, B:63:0x00d8, B:147:0x0207, B:149:0x0210, B:175:0x027a, B:177:0x0280, B:178:0x0283, B:180:0x0289, B:181:0x0294, B:183:0x029a, B:184:0x02a7, B:188:0x02ad, B:151:0x0218, B:152:0x021a, B:174:0x0279, B:189:0x02b5, B:190:0x02b6, B:196:0x02c5, B:197:0x02c8, B:192:0x02bd, B:198:0x02c9, B:199:0x02ca, B:130:0x01ca, B:31:0x006b, B:33:0x0071, B:34:0x0074, B:39:0x0083, B:70:0x00ef, B:73:0x0100, B:75:0x0110, B:77:0x011a, B:79:0x0120, B:93:0x0147, B:136:0x01e3, B:138:0x01ea, B:140:0x01f6, B:145:0x0201, B:100:0x0161, B:103:0x016b, B:105:0x0179, B:107:0x0185, B:109:0x018b, B:49:0x00a4, B:51:0x00ab, B:56:0x00bb, B:58:0x00c2, B:62:0x00d2, B:191:0x02b7, B:124:0x01b8, B:153:0x021b, B:155:0x0226, B:157:0x0232, B:159:0x0238, B:162:0x023f, B:163:0x0242, B:165:0x024a, B:167:0x0256, B:169:0x025c, B:172:0x026c, B:171:0x0264, B:173:0x026f), top: B:215:0x0065, inners: #0, #1, #2, #3, #6, #8, #9, #10, #11, #12, #13, #15 }] */
    /* JADX WARN: Code duplicated, block: B:16:0x0039  */
    /* JADX WARN: Code duplicated, block: B:206:0x01ca A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:210:0x00ef A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:221:0x0161 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:238:0x01b4 A[EDGE_INSN: B:238:0x01b4->B:122:0x01b4 BREAK  A[LOOP:2: B:103:0x016b->B:121:0x01af], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:239:0x01b4 A[EDGE_INSN: B:239:0x01b4->B:122:0x01b4 BREAK  A[LOOP:2: B:103:0x016b->B:121:0x01af], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:241:0x0143 A[EDGE_INSN: B:241:0x0143->B:91:0x0143 BREAK  A[LOOP:4: B:73:0x0100->B:89:0x013c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:242:0x0143 A[EDGE_INSN: B:242:0x0143->B:91:0x0143 BREAK  A[LOOP:4: B:73:0x0100->B:89:0x013c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:244:0x0131 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:75:0x0110 A[Catch: all -> 0x012c, Exception -> 0x012e, TryCatch #2 {Exception -> 0x012e, blocks: (B:70:0x00ef, B:73:0x0100, B:75:0x0110, B:77:0x011a, B:79:0x0120), top: B:210:0x00ef, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x011a A[Catch: all -> 0x012c, Exception -> 0x012e, TryCatch #2 {Exception -> 0x012e, blocks: (B:70:0x00ef, B:73:0x0100, B:75:0x0110, B:77:0x011a, B:79:0x0120), top: B:210:0x00ef, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0120 A[Catch: all -> 0x012c, Exception -> 0x012e, TRY_LEAVE, TryCatch #2 {Exception -> 0x012e, blocks: (B:70:0x00ef, B:73:0x0100, B:75:0x0110, B:77:0x011a, B:79:0x0120), top: B:210:0x00ef, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x013a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x013c A[LOOP:4: B:73:0x0100->B:89:0x013c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:90:0x013f  */
    /* JADX WARN: Code duplicated, block: B:97:0x0155  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean zM18816u;
        Object[] objArr;
        char c11;
        long[] jArr;
        int length;
        long j11;
        long j12;
        int i11;
        long j13;
        int i12;
        int i13;
        Object[] objArr2;
        long[] jArr2;
        int length2;
        int i14;
        long j14;
        Object[] objArr3;
        long[] jArr3;
        int i15;
        int i16;
        boolean z9;
        long jLongValue = ((Number) obj).longValue();
        C9653k1 c9653k1 = this.f39815b;
        synchronized (c9653k1.f39838b) {
            zM18816u = c9653k1.m18816u();
        }
        if (zM18816u) {
            C9653k1 c9653k2 = this.f39815b;
            Trace.beginSection("Recomposer:animation");
            try {
                c9653k2.f39837a.m18788b(jLongValue);
                synchronized (AbstractC3709o.f19855b) {
                    C12958y c12958y = ((C3693c) AbstractC3709o.f19862i.get()).f19804h;
                    if (c12958y != null) {
                        z9 = c12958y.m22502h();
                    }
                }
                if (z9) {
                    AbstractC3709o.m10960a();
                }
                Trace.endSection();
            } catch (Throwable th2) {
                Trace.endSection();
                throw th2;
            }
        }
        C9653k1 c9653k3 = this.f39815b;
        C12958y c12958y2 = this.f39816c;
        C12958y c12958y3 = this.f39817d;
        List list = this.f39818e;
        List list2 = this.f39819f;
        C12958y c12958y4 = this.f39820s;
        List list3 = this.f39812H;
        C12958y c12958y5 = this.f39813L;
        Set set = this.f39814M;
        Trace.beginSection("Recomposer:recompose");
        try {
            C9653k1.m18800q(c9653k3);
            synchronized (c9653k3.f39838b) {
                try {
                    C10629d c10629d = c9653k3.f39844h;
                    int i17 = c10629d.f42457c;
                    if (i17 > 0) {
                        Object[] objArr4 = c10629d.f42455a;
                        int i18 = 0;
                        do {
                            list.add((C9675s) objArr4[i18]);
                            i18++;
                        } while (i18 < i17);
                    }
                    c9653k3.f39844h.m19935h();
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            c12958y2.m22496b();
            c12958y3.m22496b();
            while (true) {
                if (list.isEmpty() && list2.isEmpty()) {
                    break;
                }
                try {
                    try {
                        int size = list.size();
                        for (int i19 = 0; i19 < size; i19++) {
                            C9675s c9675s = (C9675s) list.get(i19);
                            C9675s c9675sM18799p = C9653k1.m18799p(c9653k3, c9675s, c12958y2);
                            if (c9675sM18799p != null) {
                                list3.add(c9675sM18799p);
                            }
                            c12958y3.m22495a(c9675s);
                        }
                        list.clear();
                        if (c12958y2.m22502h() || c9653k3.f39844h.m19940m()) {
                            synchronized (c9653k3.f39838b) {
                                try {
                                    List listM18818w = c9653k3.m18818w();
                                    int size2 = listM18818w.size();
                                    for (int i21 = 0; i21 < size2; i21++) {
                                        C9675s c9675s2 = (C9675s) listM18818w.get(i21);
                                        if (!c12958y3.m22497c(c9675s2) && c9675s2.m18958s(set)) {
                                            list.add(c9675s2);
                                        }
                                    }
                                    C10629d c10629d2 = c9653k3.f39844h;
                                    int i22 = c10629d2.f42457c;
                                    int i23 = 0;
                                    for (int i24 = 0; i24 < i22; i24++) {
                                        C9675s c9675s3 = (C9675s) c10629d2.f42455a[i24];
                                        if (!c12958y3.m22497c(c9675s3) && !list.contains(c9675s3)) {
                                            list.add(c9675s3);
                                            i23++;
                                        } else if (i23 > 0) {
                                            Object[] objArr5 = c10629d2.f42455a;
                                            objArr5[i24 - i23] = objArr5[i24];
                                        }
                                    }
                                    int i25 = i22 - i23;
                                    Arrays.fill(c10629d2.f42455a, i25, i22, (Object) null);
                                    c10629d2.f42457c = i25;
                                } catch (Throwable th4) {
                                    throw th4;
                                }
                            }
                        }
                        if (list.isEmpty()) {
                            try {
                                C9650j1.m18798j(list2, c9653k3);
                                while (!list2.isEmpty()) {
                                    List listM18819y = c9653k3.m18819y(list2, c12958y2);
                                    c12958y4.getClass();
                                    for (Object obj2 : listM18819y) {
                                        c12958y4.f47928b[c12958y4.m22498d(obj2)] = obj2;
                                    }
                                    C9650j1.m18798j(list2, c9653k3);
                                }
                            } catch (Exception e2) {
                                c9653k3.m18820z(e2, null);
                                C9650j1.m18797i(c9653k3, list, list2, list3, c12958y4, c12958y5, c12958y2, c12958y3);
                            }
                        }
                    } catch (Exception e11) {
                        c9653k3.m18820z(e11, null);
                        C9650j1.m18797i(c9653k3, list, list2, list3, c12958y4, c12958y5, c12958y2, c12958y3);
                        list.clear();
                    }
                } catch (Throwable th5) {
                    list.clear();
                    throw th5;
                }
                Trace.endSection();
                return Unit.f28134a;
            }
            if (list3.isEmpty()) {
                if (c12958y4.m22502h()) {
                    c12958y5.m22503i(c12958y4);
                    objArr = c12958y4.f47928b;
                    c11 = 7;
                    jArr = c12958y4.f47927a;
                    length = jArr.length - 2;
                    if (length >= 0) {
                        i11 = 0;
                        j11 = 128;
                        while (true) {
                            j13 = jArr[i11];
                            j12 = 255;
                            if ((((~j13) << 7) & j13 & (-9187201950435737472L)) != -9187201950435737472L) {
                                if (i11 != length) {
                                    break;
                                    break;
                                }
                                i11++;
                            } else {
                                i12 = 8 - ((~(i11 - length)) >>> 31);
                                for (i13 = 0; i13 < i12; i13++) {
                                    if ((j13 & 255) < 128) {
                                        ((C9675s) objArr[(i11 << 3) + i13]).m18945f();
                                    }
                                    j13 >>= 8;
                                }
                                if (i12 == 8) {
                                    break;
                                    break;
                                }
                                if (i11 != length) {
                                    break;
                                    break;
                                }
                                i11++;
                            }
                        }
                    } else {
                        j11 = 128;
                        j12 = 255;
                    }
                } else {
                    c11 = 7;
                    j11 = 128;
                    j12 = 255;
                }
                if (c12958y5.m22502h()) {
                    objArr2 = c12958y5.f47928b;
                    jArr2 = c12958y5.f47927a;
                    length2 = jArr2.length - 2;
                    if (length2 >= 0) {
                        i14 = 0;
                        while (true) {
                            j14 = jArr2[i14];
                            objArr3 = objArr2;
                            jArr3 = jArr2;
                            if ((((~j14) << c11) & j14 & (-9187201950435737472L)) != -9187201950435737472L) {
                                i15 = 8 - ((~(i14 - length2)) >>> 31);
                                for (i16 = 0; i16 < i15; i16++) {
                                    if ((j14 & j12) < j11) {
                                        ((C9675s) objArr3[(i14 << 3) + i16]).m18946g();
                                    }
                                    j14 >>= 8;
                                }
                                if (i15 == 8) {
                                    break;
                                    break;
                                }
                            }
                            if (i14 != length2) {
                                break;
                                break;
                            }
                            i14++;
                            objArr2 = objArr3;
                            jArr2 = jArr3;
                        }
                    }
                    c12958y5.m22496b();
                    synchronized (c9653k3.f39838b) {
                        c9653k3.m18815t();
                        AbstractC3709o.m10970k().mo10924m();
                        c12958y3.m22496b();
                        c12958y2.m22496b();
                        c9653k3.f39850n = null;
                    }
                } else {
                    synchronized (c9653k3.f39838b) {
                        c9653k3.m18815t();
                        AbstractC3709o.m10970k().mo10924m();
                        c12958y3.m22496b();
                        c12958y2.m22496b();
                        c9653k3.f39850n = null;
                    }
                }
            } else {
                try {
                    try {
                        int size3 = list3.size();
                        for (int i26 = 0; i26 < size3; i26++) {
                            c12958y5.m22495a((C9675s) list3.get(i26));
                        }
                        int size4 = list3.size();
                        for (int i27 = 0; i27 < size4; i27++) {
                            ((C9675s) list3.get(i27)).m18943d();
                        }
                        list3.clear();
                        if (c12958y4.m22502h()) {
                            try {
                                try {
                                    c12958y5.m22503i(c12958y4);
                                    objArr = c12958y4.f47928b;
                                    c11 = 7;
                                    jArr = c12958y4.f47927a;
                                    length = jArr.length - 2;
                                    if (length >= 0) {
                                        i11 = 0;
                                        j11 = 128;
                                        while (true) {
                                            j13 = jArr[i11];
                                            j12 = 255;
                                            if ((((~j13) << 7) & j13 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                if (i11 != length) {
                                                    break;
                                                    break;
                                                }
                                                i11++;
                                            } else {
                                                i12 = 8 - ((~(i11 - length)) >>> 31);
                                                while (i13 < i12) {
                                                    if ((j13 & 255) < 128) {
                                                        ((C9675s) objArr[(i11 << 3) + i13]).m18945f();
                                                    }
                                                    j13 >>= 8;
                                                }
                                                if (i12 == 8) {
                                                    break;
                                                }
                                                if (i11 != length) {
                                                    break;
                                                }
                                                i11++;
                                            }
                                        }
                                    } else {
                                        j11 = 128;
                                        j12 = 255;
                                    }
                                } catch (Exception e12) {
                                    c9653k3.m18820z(e12, null);
                                    C9650j1.m18797i(c9653k3, list, list2, list3, c12958y4, c12958y5, c12958y2, c12958y3);
                                    c12958y4.m22496b();
                                }
                            } finally {
                                c12958y4.m22496b();
                            }
                        } else {
                            c11 = 7;
                            j11 = 128;
                            j12 = 255;
                        }
                        if (c12958y5.m22502h()) {
                            try {
                                try {
                                    objArr2 = c12958y5.f47928b;
                                    jArr2 = c12958y5.f47927a;
                                    length2 = jArr2.length - 2;
                                    if (length2 >= 0) {
                                        i14 = 0;
                                        while (true) {
                                            j14 = jArr2[i14];
                                            objArr3 = objArr2;
                                            jArr3 = jArr2;
                                            if ((((~j14) << c11) & j14 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                i15 = 8 - ((~(i14 - length2)) >>> 31);
                                                while (i16 < i15) {
                                                    if ((j14 & j12) < j11) {
                                                        ((C9675s) objArr3[(i14 << 3) + i16]).m18946g();
                                                    }
                                                    j14 >>= 8;
                                                }
                                                if (i15 == 8) {
                                                    break;
                                                }
                                            }
                                            if (i14 != length2) {
                                                break;
                                            }
                                            i14++;
                                            objArr2 = objArr3;
                                            jArr2 = jArr3;
                                        }
                                    }
                                    c12958y5.m22496b();
                                    synchronized (c9653k3.f39838b) {
                                        c9653k3.m18815t();
                                    }
                                    AbstractC3709o.m10970k().mo10924m();
                                    c12958y3.m22496b();
                                    c12958y2.m22496b();
                                    c9653k3.f39850n = null;
                                } catch (Exception e13) {
                                    c9653k3.m18820z(e13, null);
                                    C9650j1.m18797i(c9653k3, list, list2, list3, c12958y4, c12958y5, c12958y2, c12958y3);
                                    c12958y5.m22496b();
                                }
                            } catch (Throwable th6) {
                                c12958y5.m22496b();
                                throw th6;
                            }
                        } else {
                            synchronized (c9653k3.f39838b) {
                                c9653k3.m18815t();
                                AbstractC3709o.m10970k().mo10924m();
                                c12958y3.m22496b();
                                c12958y2.m22496b();
                                c9653k3.f39850n = null;
                            }
                        }
                    } catch (Exception e14) {
                        c9653k3.m18820z(e14, null);
                        C9650j1.m18797i(c9653k3, list, list2, list3, c12958y4, c12958y5, c12958y2, c12958y3);
                        list3.clear();
                    }
                } catch (Throwable th7) {
                    list3.clear();
                    throw th7;
                }
            }
            Trace.endSection();
            return Unit.f28134a;
        } catch (Throwable th8) {
            Trace.endSection();
            throw th8;
        }
    }
}
