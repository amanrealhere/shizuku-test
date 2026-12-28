package p450t0;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function3;
import p600z.C12958y;
import su.AbstractC9534h;

/* JADX INFO: renamed from: t0.j1 */
/* JADX INFO: loaded from: classes.dex */
public final class C9650j1 extends AbstractC9534h implements Function3 {

    /* JADX INFO: renamed from: H */
    public C12958y f39821H;

    /* JADX INFO: renamed from: L */
    public C12958y f39822L;

    /* JADX INFO: renamed from: M */
    public C12958y f39823M;

    /* JADX INFO: renamed from: Q */
    public Set f39824Q;

    /* JADX INFO: renamed from: V1 */
    public final /* synthetic */ C9653k1 f39825V1;

    /* JADX INFO: renamed from: X */
    public C12958y f39826X;

    /* JADX INFO: renamed from: Y */
    public int f39827Y;

    /* JADX INFO: renamed from: Z */
    public /* synthetic */ InterfaceC9667p0 f39828Z;

    /* JADX INFO: renamed from: e */
    public List f39829e;

    /* JADX INFO: renamed from: f */
    public List f39830f;

    /* JADX INFO: renamed from: s */
    public List f39831s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9650j1(C9653k1 c9653k1, Continuation continuation) {
        super(3, continuation);
        this.f39825V1 = c9653k1;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0075 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0077 A[Catch: all -> 0x0029, LOOP:1: B:12:0x0041->B:22:0x0077, LOOP_END, TryCatch #0 {all -> 0x0029, blocks: (B:4:0x000b, B:6:0x0018, B:9:0x002c, B:12:0x0041, B:14:0x0052, B:16:0x005c, B:18:0x0062, B:19:0x006f, B:24:0x0082, B:27:0x008f, B:29:0x009a, B:31:0x00a4, B:33:0x00aa, B:34:0x00b4, B:37:0x00bc, B:38:0x00bf, B:41:0x00cf, B:43:0x00da, B:45:0x00e4, B:47:0x00ea, B:48:0x00f7, B:51:0x00ff, B:52:0x0102, B:22:0x0077), top: B:57:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00ba A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x00bc A[Catch: all -> 0x0029, LOOP:3: B:27:0x008f->B:37:0x00bc, LOOP_END, TryCatch #0 {all -> 0x0029, blocks: (B:4:0x000b, B:6:0x0018, B:9:0x002c, B:12:0x0041, B:14:0x0052, B:16:0x005c, B:18:0x0062, B:19:0x006f, B:24:0x0082, B:27:0x008f, B:29:0x009a, B:31:0x00a4, B:33:0x00aa, B:34:0x00b4, B:37:0x00bc, B:38:0x00bf, B:41:0x00cf, B:43:0x00da, B:45:0x00e4, B:47:0x00ea, B:48:0x00f7, B:51:0x00ff, B:52:0x0102, B:22:0x0077), top: B:57:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00fd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x00ff A[Catch: all -> 0x0029, LOOP:5: B:41:0x00cf->B:51:0x00ff, LOOP_END, TryCatch #0 {all -> 0x0029, blocks: (B:4:0x000b, B:6:0x0018, B:9:0x002c, B:12:0x0041, B:14:0x0052, B:16:0x005c, B:18:0x0062, B:19:0x006f, B:24:0x0082, B:27:0x008f, B:29:0x009a, B:31:0x00a4, B:33:0x00aa, B:34:0x00b4, B:37:0x00bc, B:38:0x00bf, B:41:0x00cf, B:43:0x00da, B:45:0x00e4, B:47:0x00ea, B:48:0x00f7, B:51:0x00ff, B:52:0x0102, B:22:0x0077), top: B:57:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0082 A[EDGE_INSN: B:61:0x0082->B:24:0x0082 BREAK  A[LOOP:1: B:12:0x0041->B:22:0x0077], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x00bf A[EDGE_INSN: B:66:0x00bf->B:38:0x00bf BREAK  A[LOOP:3: B:27:0x008f->B:37:0x00bc], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x0102 A[EDGE_INSN: B:71:0x0102->B:52:0x0102 BREAK  A[LOOP:5: B:41:0x00cf->B:51:0x00ff], SYNTHETIC] */
    /* JADX INFO: renamed from: i */
    public static final void m18797i(C9653k1 c9653k1, List list, List list2, List list3, C12958y c12958y, C12958y c12958y2, C12958y c12958y3, C12958y c12958y4) {
        char c11;
        long j11;
        long j12;
        synchronized (c9653k1.f39838b) {
            try {
                list.clear();
                list2.clear();
                int size = list3.size();
                for (int i11 = 0; i11 < size; i11++) {
                    C9675s c9675s = (C9675s) list3.get(i11);
                    c9675s.m18940a();
                    c9653k1.m18803A(c9675s);
                }
                list3.clear();
                Object[] objArr = c12958y.f47928b;
                long[] jArr = c12958y.f47927a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i12 = 0;
                    j11 = 255;
                    while (true) {
                        long j13 = jArr[i12];
                        c11 = 7;
                        j12 = -9187201950435737472L;
                        if ((((~j13) << 7) & j13 & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i12 != length) {
                                break;
                                break;
                            }
                            i12++;
                        } else {
                            int i13 = 8 - ((~(i12 - length)) >>> 31);
                            for (int i14 = 0; i14 < i13; i14++) {
                                if ((j13 & 255) < 128) {
                                    C9675s c9675s2 = (C9675s) objArr[(i12 << 3) + i14];
                                    c9675s2.m18940a();
                                    c9653k1.m18803A(c9675s2);
                                }
                                j13 >>= 8;
                            }
                            if (i13 != 8) {
                                break;
                            } else if (i12 != length) {
                                break;
                            } else {
                                i12++;
                            }
                        }
                    }
                } else {
                    c11 = 7;
                    j11 = 255;
                    j12 = -9187201950435737472L;
                }
                c12958y.m22496b();
                Object[] objArr2 = c12958y2.f47928b;
                long[] jArr2 = c12958y2.f47927a;
                int length2 = jArr2.length - 2;
                if (length2 >= 0) {
                    int i15 = 0;
                    while (true) {
                        long j14 = jArr2[i15];
                        if ((((~j14) << c11) & j14 & j12) == j12) {
                            if (i15 != length2) {
                                break;
                                break;
                            }
                            i15++;
                        } else {
                            int i16 = 8 - ((~(i15 - length2)) >>> 31);
                            for (int i17 = 0; i17 < i16; i17++) {
                                if ((j14 & j11) < 128) {
                                    ((C9675s) objArr2[(i15 << 3) + i17]).m18946g();
                                }
                                j14 >>= 8;
                            }
                            if (i16 != 8) {
                                break;
                            } else if (i15 != length2) {
                                break;
                            } else {
                                i15++;
                            }
                        }
                    }
                }
                c12958y2.m22496b();
                c12958y3.m22496b();
                Object[] objArr3 = c12958y4.f47928b;
                long[] jArr3 = c12958y4.f47927a;
                int length3 = jArr3.length - 2;
                if (length3 >= 0) {
                    int i18 = 0;
                    while (true) {
                        long j15 = jArr3[i18];
                        if ((((~j15) << c11) & j15 & j12) == j12) {
                            if (i18 != length3) {
                                break;
                                break;
                            }
                            i18++;
                        } else {
                            int i19 = 8 - ((~(i18 - length3)) >>> 31);
                            for (int i21 = 0; i21 < i19; i21++) {
                                if ((j15 & j11) < 128) {
                                    C9675s c9675s3 = (C9675s) objArr3[(i18 << 3) + i21];
                                    c9675s3.m18940a();
                                    c9653k1.m18803A(c9675s3);
                                }
                                j15 >>= 8;
                            }
                            if (i19 != 8) {
                                break;
                            } else if (i18 != length3) {
                                break;
                            } else {
                                i18++;
                            }
                        }
                    }
                }
                c12958y4.m22496b();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public static final void m18798j(List list, C9653k1 c9653k1) {
        list.clear();
        synchronized (c9653k1.f39838b) {
            try {
                ArrayList arrayList = c9653k1.f39846j;
                int size = arrayList.size();
                for (int i11 = 0; i11 < size; i11++) {
                    list.add((AbstractC9673r0) arrayList.get(i11));
                }
                c9653k1.f39846j.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        C9650j1 c9650j1 = new C9650j1(this.f39825V1, (Continuation) obj3);
        c9650j1.f39828Z = (InterfaceC9667p0) obj2;
        return c9650j1.invokeSuspend(Unit.f28134a);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0099 A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:17:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:21:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:22:0x00d0 A[Catch: all -> 0x00e7, TRY_LEAVE, TryCatch #0 {, blocks: (B:19:0x00c8, B:22:0x00d0), top: B:63:0x00c8 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:30:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:40:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:43:0x0123  */
    /* JADX WARN: Code duplicated, block: B:62:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x0123 -> B:44:0x012b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:62:0x01b7 -> B:12:0x0094). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // su.AbstractC9527a
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instruction units count: 451
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p450t0.C9650j1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
