package p181h1;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;
import androidx.lifecycle.InterfaceC0529e;
import androidx.lifecycle.LifecycleOwner;
import androidx.room.C0648i0;
import fj.RunnableC4750h;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import p004a3.C0080h;
import p042c2.AbstractC1426f;
import p042c2.AbstractC1440j1;
import p042c2.C1433h0;
import p081d2.AbstractC3763k0;
import p081d2.C3790r;
import p081d2.C3800t1;
import p106dy.C4061j;
import p136f2.AbstractC4526a;
import p136f2.AbstractC4527b;
import p136f2.AbstractC4528c;
import p136f2.AbstractC4531f;
import p136f2.C4532g;
import p208i2.AbstractC5611h;
import p208i2.C5604a;
import p208i2.C5609f;
import p208i2.C5612i;
import p208i2.C5616m;
import p208i2.C5619p;
import p256k2.C6285c;
import p256k2.C6286c0;
import p256k2.C6311y;
import p256k2.C6312z;
import p274l1.C6519d;
import p474u9.AbstractC10326z6;
import p494v2.C10651l;
import p494v2.InterfaceC10641b;
import p578y9.AbstractC12649tc;
import p578y9.AbstractC12687ve;
import p600z.AbstractC12943j;
import p600z.C12937f;
import p600z.C12949p;
import p600z.C12950q;

/* JADX INFO: renamed from: h1.d */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnAttachStateChangeListenerC5271d implements InterfaceC0529e, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: V1 */
    public C3800t1 f24454V1;

    /* JADX INFO: renamed from: X */
    public C12949p f24455X;

    /* JADX INFO: renamed from: Y */
    public long f24456Y;

    /* JADX INFO: renamed from: Z */
    public final C12949p f24457Z;

    /* JADX INFO: renamed from: a */
    public final C3790r f24458a;

    /* JADX INFO: renamed from: b */
    public final C0648i0 f24459b;

    /* JADX INFO: renamed from: c */
    public C0080h f24460c;

    /* JADX INFO: renamed from: h2 */
    public boolean f24464h2;

    /* JADX INFO: renamed from: i2 */
    public final RunnableC4750h f24465i2;

    /* JADX INFO: renamed from: d */
    public final C12949p f24461d = new C12949p();

    /* JADX INFO: renamed from: e */
    public final C12950q f24462e = new C12950q();

    /* JADX INFO: renamed from: f */
    public final long f24463f = 100;

    /* JADX INFO: renamed from: s */
    public EnumC5268a f24466s = EnumC5268a.SHOW_ORIGINAL;

    /* JADX INFO: renamed from: H */
    public boolean f24450H = true;

    /* JADX INFO: renamed from: L */
    public final C12937f f24451L = new C12937f(null);

    /* JADX INFO: renamed from: M */
    public final C4061j f24452M = AbstractC10326z6.m19579a(1, 6, null);

    /* JADX INFO: renamed from: Q */
    public final Handler f24453Q = new Handler(Looper.getMainLooper());

    public ViewOnAttachStateChangeListenerC5271d(C3790r c3790r, C0648i0 c0648i0) {
        this.f24458a = c3790r;
        this.f24459b = c0648i0;
        C12949p c12949p = AbstractC12943j.f47865a;
        AbstractC6405j.m14276d(c12949p, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>");
        this.f24455X = c12949p;
        this.f24457Z = new C12949p();
        C5616m c5616mM13139a = c3790r.getSemanticsOwner().m13139a();
        AbstractC6405j.m14276d(c12949p, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>");
        this.f24454V1 = new C3800t1(c5616mM13139a, c12949p);
        this.f24465i2 = new RunnableC4750h(3, this);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0054 A[Catch: all -> 0x0076, PHI: r2 r8
      0x0054: PHI (r2v8 dy.e) = (r2v4 dy.e), (r2v7 dy.e), (r2v9 dy.e) binds: [B:14:0x002d, B:38:0x0098, B:23:0x004a] A[DONT_GENERATE, DONT_INLINE]
      0x0054: PHI (r8v13 'this' h1.d) = (r8v6 'this' h1.d), (r8v10 'this' h1.d), (r8v0 'this' h1.d A[IMMUTABLE_TYPE, THIS]) binds: [B:14:0x002d, B:38:0x0098, B:23:0x004a] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x0076, blocks: (B:24:0x0054, B:27:0x0061, B:29:0x0069, B:31:0x0072, B:34:0x007a, B:36:0x007e, B:37:0x0087, B:23:0x004a), top: B:45:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:26:0x0060  */
    /* JADX WARN: Code duplicated, block: B:27:0x0061 A[Catch: all -> 0x0076, PHI: r2 r8 r9
      0x0061: PHI (r2v7 dy.e) = (r2v2 dy.e), (r2v8 dy.e) binds: [B:21:0x0043, B:25:0x005e] A[DONT_GENERATE, DONT_INLINE]
      0x0061: PHI (r8v10 'this' h1.d) = (r8v3 'this' h1.d), (r8v13 'this' h1.d) binds: [B:21:0x0043, B:25:0x005e] A[DONT_GENERATE, DONT_INLINE]
      0x0061: PHI (r9v5 java.lang.Object) = (r9v1 java.lang.Object), (r9v13 java.lang.Object) binds: [B:21:0x0043, B:25:0x005e] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x0076, blocks: (B:24:0x0054, B:27:0x0061, B:29:0x0069, B:31:0x0072, B:34:0x007a, B:36:0x007e, B:37:0x0087, B:23:0x004a), top: B:45:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0069 A[Catch: all -> 0x0076, TryCatch #1 {all -> 0x0076, blocks: (B:24:0x0054, B:27:0x0061, B:29:0x0069, B:31:0x0072, B:34:0x007a, B:36:0x007e, B:37:0x0087, B:23:0x004a), top: B:45:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0072 A[Catch: all -> 0x0076, TryCatch #1 {all -> 0x0076, blocks: (B:24:0x0054, B:27:0x0061, B:29:0x0069, B:31:0x0072, B:34:0x007a, B:36:0x007e, B:37:0x0087, B:23:0x004a), top: B:45:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:36:0x007e A[Catch: all -> 0x0076, TryCatch #1 {all -> 0x0076, blocks: (B:24:0x0054, B:27:0x0061, B:29:0x0069, B:31:0x0072, B:34:0x007a, B:36:0x007e, B:37:0x0087, B:23:0x004a), top: B:45:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x0098 -> B:24:0x0054). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: a */
    public final java.lang.Object m12737a(su.AbstractC9529c r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof p181h1.C5270c
            if (r0 == 0) goto L13
            r0 = r9
            h1.c r0 = (p181h1.C5270c) r0
            int r1 = r0.f24446L
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f24446L = r1
            goto L18
        L13:
            h1.c r0 = new h1.c
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.f24449s
            ru.a r1 = ru.EnumC9174a.COROUTINE_SUSPENDED
            int r2 = r0.f24446L
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L47
            if (r2 == r4) goto L3c
            if (r2 != r3) goto L34
            dy.e r8 = r0.f24448f
            h1.d r2 = r0.f24447e
            p522w9.AbstractC11267qe.m20542b(r9)     // Catch: java.lang.Throwable -> L31
            r7 = r2
            r2 = r8
            r8 = r7
            goto L54
        L31:
            r8 = move-exception
            goto La3
        L34:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3c:
            dy.e r8 = r0.f24448f
            h1.d r2 = r0.f24447e
            p522w9.AbstractC11267qe.m20542b(r9)     // Catch: java.lang.Throwable -> L31
            r7 = r2
            r2 = r8
            r8 = r7
            goto L61
        L47:
            p522w9.AbstractC11267qe.m20542b(r9)
            dy.j r9 = r8.f24452M     // Catch: java.lang.Throwable -> L76
            r9.getClass()     // Catch: java.lang.Throwable -> L76
            dy.e r2 = new dy.e     // Catch: java.lang.Throwable -> L76
            r2.<init>(r9)     // Catch: java.lang.Throwable -> L76
        L54:
            r0.f24447e = r8     // Catch: java.lang.Throwable -> L76
            r0.f24448f = r2     // Catch: java.lang.Throwable -> L76
            r0.f24446L = r4     // Catch: java.lang.Throwable -> L76
            java.lang.Object r9 = r2.m11475a(r0)     // Catch: java.lang.Throwable -> L76
            if (r9 != r1) goto L61
            goto L9a
        L61:
            java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch: java.lang.Throwable -> L76
            boolean r9 = r9.booleanValue()     // Catch: java.lang.Throwable -> L76
            if (r9 == 0) goto L9b
            r2.m11476c()     // Catch: java.lang.Throwable -> L76
            boolean r9 = r8.m12739c()     // Catch: java.lang.Throwable -> L76
            if (r9 == 0) goto L7a
            r8.m12740d()     // Catch: java.lang.Throwable -> L76
            goto L7a
        L76:
            r9 = move-exception
            r2 = r8
            r8 = r9
            goto La3
        L7a:
            boolean r9 = r8.f24464h2     // Catch: java.lang.Throwable -> L76
            if (r9 != 0) goto L87
            r8.f24464h2 = r4     // Catch: java.lang.Throwable -> L76
            android.os.Handler r9 = r8.f24453Q     // Catch: java.lang.Throwable -> L76
            fj.h r5 = r8.f24465i2     // Catch: java.lang.Throwable -> L76
            r9.post(r5)     // Catch: java.lang.Throwable -> L76
        L87:
            z.f r9 = r8.f24451L     // Catch: java.lang.Throwable -> L76
            r9.clear()     // Catch: java.lang.Throwable -> L76
            long r5 = r8.f24463f     // Catch: java.lang.Throwable -> L76
            r0.f24447e = r8     // Catch: java.lang.Throwable -> L76
            r0.f24448f = r2     // Catch: java.lang.Throwable -> L76
            r0.f24446L = r3     // Catch: java.lang.Throwable -> L76
            java.lang.Object r9 = p021ay.AbstractC0878d0.m2373o(r5, r0)     // Catch: java.lang.Throwable -> L76
            if (r9 != r1) goto L54
        L9a:
            return r1
        L9b:
            z.f r8 = r8.f24451L
            r8.clear()
            kotlin.Unit r8 = kotlin.Unit.f28134a
            return r8
        La3:
            z.f r9 = r2.f24451L
            r9.clear()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p181h1.ViewOnAttachStateChangeListenerC5271d.m12737a(su.c):java.lang.Object");
    }

    /* JADX INFO: renamed from: b */
    public final C12949p m12738b() {
        if (this.f24450H) {
            this.f24450H = false;
            this.f24455X = AbstractC3763k0.m11091i(this.f24458a.getSemanticsOwner());
            this.f24456Y = System.currentTimeMillis();
        }
        return this.f24455X;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m12739c() {
        return this.f24460c != null;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x005d A[LOOP:0: B:10:0x0028->B:20:0x005d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:41:0x00dc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x00de A[LOOP:3: B:32:0x00ae->B:42:0x00de, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:49:0x0069 A[EDGE_INSN: B:49:0x0069->B:22:0x0069 BREAK  A[LOOP:0: B:10:0x0028->B:20:0x005d], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x00e1 A[EDGE_INSN: B:55:0x00e1->B:43:0x00e1 BREAK  A[LOOP:3: B:32:0x00ae->B:42:0x00de], SYNTHETIC] */
    /* JADX INFO: renamed from: d */
    public final void m12740d() {
        long j11;
        long j12;
        char c11;
        long j13;
        C0080h c0080h = this.f24460c;
        if (c0080h == null) {
            return;
        }
        ContentCaptureSession contentCaptureSession = (ContentCaptureSession) c0080h.f202b;
        C12949p c12949p = this.f24461d;
        if (c12949p.f47883e != 0) {
            ArrayList arrayList = new ArrayList();
            Object[] objArr = c12949p.f47881c;
            long[] jArr = c12949p.f47879a;
            j11 = 128;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i11 = 0;
                j12 = 255;
                while (true) {
                    long j14 = jArr[i11];
                    c11 = 7;
                    j13 = -9187201950435737472L;
                    if ((((~j14) << 7) & j14 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i11 != length) {
                            break;
                            break;
                        }
                        i11++;
                    } else {
                        int i12 = 8 - ((~(i11 - length)) >>> 31);
                        for (int i13 = 0; i13 < i12; i13++) {
                            if ((j14 & 255) < 128) {
                                arrayList.add((C4532g) objArr[(i11 << 3) + i13]);
                            }
                            j14 >>= 8;
                        }
                        if (i12 != 8) {
                            break;
                        } else if (i11 != length) {
                            break;
                        } else {
                            i11++;
                        }
                    }
                }
            } else {
                j12 = 255;
                c11 = 7;
                j13 = -9187201950435737472L;
            }
            ArrayList arrayList2 = new ArrayList(arrayList.size());
            int size = arrayList.size();
            for (int i14 = 0; i14 < size; i14++) {
                arrayList2.add(((C4532g) arrayList.get(i14)).f22198a);
            }
            AbstractC4527b.m11953a(contentCaptureSession, arrayList2);
            c12949p.m22450a();
        } else {
            j11 = 128;
            j12 = 255;
            c11 = 7;
            j13 = -9187201950435737472L;
        }
        C12950q c12950q = this.f24462e;
        if (c12950q.f47888d != 0) {
            ArrayList arrayList3 = new ArrayList();
            int[] iArr = c12950q.f47886b;
            long[] jArr2 = c12950q.f47885a;
            int length2 = jArr2.length - 2;
            if (length2 >= 0) {
                int i15 = 0;
                while (true) {
                    long j15 = jArr2[i15];
                    if ((((~j15) << c11) & j15 & j13) == j13) {
                        if (i15 != length2) {
                            break;
                            break;
                        }
                        i15++;
                    } else {
                        int i16 = 8 - ((~(i15 - length2)) >>> 31);
                        for (int i17 = 0; i17 < i16; i17++) {
                            if ((j15 & j12) < j11) {
                                arrayList3.add(Integer.valueOf(iArr[(i15 << 3) + i17]));
                            }
                            j15 >>= 8;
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
            ArrayList arrayList4 = new ArrayList(arrayList3.size());
            int size2 = arrayList3.size();
            for (int i18 = 0; i18 < size2; i18++) {
                arrayList4.add(Long.valueOf(((Number) arrayList3.get(i18)).intValue()));
            }
            AbstractC4526a.m11952f(contentCaptureSession, AbstractC4528c.m11954a((View) c0080h.f203c), AbstractC7332o.m15764w0(arrayList4));
            c12950q.m22458b();
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x008f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x0091 A[LOOP:1: B:14:0x0044->B:29:0x0091, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:48:0x0094 A[EDGE_INSN: B:48:0x0094->B:30:0x0094 BREAK  A[LOOP:1: B:14:0x0044->B:29:0x0091], SYNTHETIC] */
    /* JADX INFO: renamed from: f */
    public final void m12741f(C5616m c5616m, C3800t1 c3800t1) {
        List listM13124h = C5616m.m13124h(c5616m, 4);
        int size = listM13124h.size();
        for (int i11 = 0; i11 < size; i11++) {
            C5616m c5616m2 = (C5616m) listM13124h.get(i11);
            if (m12738b().m22451b(c5616m2.f25628g) && !c3800t1.f20280b.m22459c(c5616m2.f25628g)) {
                m12743h(c5616m2);
            }
        }
        C12949p c12949p = this.f24457Z;
        int[] iArr = c12949p.f47880b;
        long[] jArr = c12949p.f47879a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i12 = 0;
            while (true) {
                long j11 = jArr[i12];
                if ((((~j11) << 7) & j11 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i12 != length) {
                        break;
                        break;
                    }
                    i12++;
                } else {
                    int i13 = 8 - ((~(i12 - length)) >>> 31);
                    for (int i14 = 0; i14 < i13; i14++) {
                        if ((255 & j11) < 128) {
                            int i15 = iArr[(i12 << 3) + i14];
                            if (!m12738b().m22451b(i15)) {
                                C12949p c12949p2 = this.f24461d;
                                if (c12949p2.m22451b(i15)) {
                                    c12949p2.m22455f(i15);
                                } else {
                                    this.f24462e.m22457a(i15);
                                }
                            }
                        }
                        j11 >>= 8;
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
        }
        List listM13124h2 = C5616m.m13124h(c5616m, 4);
        int size2 = listM13124h2.size();
        for (int i16 = 0; i16 < size2; i16++) {
            C5616m c5616m3 = (C5616m) listM13124h2.get(i16);
            C12949p c12949pM12738b = m12738b();
            int i17 = c5616m3.f25628g;
            if (c12949pM12738b.m22451b(i17) && c12949p.m22451b(i17)) {
                Object objM22453d = c12949p.m22453d(i17);
                if (objM22453d == null) {
                    AbstractC12687ve.m22204c("node not present in pruned tree before this change");
                    throw null;
                }
                m12741f(c5616m3, (C3800t1) objM22453d);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x009f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x00a1 A[LOOP:1: B:18:0x0055->B:35:0x00a1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:51:0x009d A[EDGE_INSN: B:51:0x009d->B:33:0x009d BREAK  A[LOOP:1: B:18:0x0055->B:35:0x00a1], SYNTHETIC] */
    /* JADX INFO: renamed from: g */
    public final void m12742g(C5616m c5616m, C3800t1 c3800t1) {
        C12950q c12950q = new C12950q();
        List listM13124h = C5616m.m13124h(c5616m, 4);
        C1433h0 c1433h0 = c5616m.f25624c;
        int size = listM13124h.size();
        int i11 = 0;
        while (true) {
            Unit unit = Unit.f28134a;
            C4061j c4061j = this.f24452M;
            C12937f c12937f = this.f24451L;
            if (i11 >= size) {
                C12950q c12950q2 = c3800t1.f20280b;
                int[] iArr = c12950q2.f47886b;
                long[] jArr = c12950q2.f47885a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i12 = 0;
                    while (true) {
                        long j11 = jArr[i12];
                        int[] iArr2 = iArr;
                        if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i13 = 8 - ((~(i12 - length)) >>> 31);
                            for (int i14 = 0; i14 < i13; i14++) {
                                if ((j11 & 255) < 128 && !c12950q.m22459c(iArr2[(i12 << 3) + i14])) {
                                    if (c12937f.add(c1433h0)) {
                                        c4061j.mo11473c(unit);
                                        return;
                                    }
                                    return;
                                }
                                j11 >>= 8;
                            }
                            if (i13 != 8) {
                                break;
                            }
                            if (i12 != length) {
                                break;
                            }
                            i12++;
                            iArr = iArr2;
                        } else if (i12 != length) {
                            break;
                            break;
                        } else {
                            i12++;
                            iArr = iArr2;
                        }
                    }
                }
                List listM13124h2 = C5616m.m13124h(c5616m, 4);
                int size2 = listM13124h2.size();
                for (int i15 = 0; i15 < size2; i15++) {
                    C5616m c5616m2 = (C5616m) listM13124h2.get(i15);
                    if (m12738b().m22451b(c5616m2.f25628g)) {
                        Object objM22453d = this.f24457Z.m22453d(c5616m2.f25628g);
                        if (objM22453d == null) {
                            AbstractC12687ve.m22204c("node not present in pruned tree before this change");
                            throw null;
                        }
                        m12742g(c5616m2, (C3800t1) objM22453d);
                    }
                }
                return;
            }
            C5616m c5616m3 = (C5616m) listM13124h.get(i11);
            C12949p c12949pM12738b = m12738b();
            int i16 = c5616m3.f25628g;
            if (c12949pM12738b.m22451b(i16)) {
                if (!c3800t1.f20280b.m22459c(i16)) {
                    if (c12937f.add(c1433h0)) {
                        c4061j.mo11473c(unit);
                        return;
                    }
                    return;
                }
                c12950q.m22457a(i16);
            }
            i11++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x009e A[PHI: r9
      0x009e: PHI (r9v3 android.view.autofill.AutofillId) = (r9v2 android.view.autofill.AutofillId), (r9v20 android.view.autofill.AutofillId) binds: [B:36:0x0089, B:38:0x009a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:43:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:45:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:48:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:54:0x00db  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:63:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:66:0x010b  */
    /* JADX WARN: Code duplicated, block: B:69:0x0110  */
    /* JADX WARN: Code duplicated, block: B:72:0x011f  */
    /* JADX WARN: Code duplicated, block: B:80:0x0135  */
    /* JADX WARN: Code duplicated, block: B:88:0x0167  */
    /* JADX WARN: Code duplicated, block: B:90:0x016a  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: h */
    public final void m12743h(C5616m c5616m) {
        Function1 function1;
        int iNumberOfTrailingZeros;
        ViewStructure viewStructureM11949c;
        C4532g c4532g;
        C5612i c5612i;
        LinkedHashMap linkedHashMap;
        Bundle bundleM11957a;
        Object obj;
        String str;
        Object obj2;
        List list;
        Object obj3;
        C6285c c6285c;
        Object obj4;
        List list2;
        Object obj5;
        C5609f c5609f;
        C6312z c6312zM11093k;
        C5616m c5616mM13133j;
        C6519d c6519dMo86f;
        AbstractC1440j1 abstractC1440j1M13127c;
        AbstractC1440j1 abstractC1440j1;
        String strM11102t;
        Function1 function2;
        if (m12739c()) {
            LinkedHashMap linkedHashMap2 = c5616m.f25625d.f25615a;
            int i11 = c5616m.f25628g;
            Object obj6 = linkedHashMap2.get(C5619p.f25669v);
            C4532g c4532g2 = null;
            c4532g2 = null;
            c4532g2 = null;
            if (obj6 == null) {
                obj6 = null;
            }
            Boolean bool = (Boolean) obj6;
            if (this.f24466s == EnumC5268a.SHOW_ORIGINAL && AbstractC6405j.m14274b(bool, Boolean.TRUE)) {
                Object obj7 = linkedHashMap2.get(AbstractC5611h.f25599k);
                if (obj7 == null) {
                    obj7 = null;
                }
                C5604a c5604a = (C5604a) obj7;
                if (c5604a != null && (function2 = (Function1) c5604a.f25577b) != null) {
                }
            } else if (this.f24466s == EnumC5268a.SHOW_TRANSLATED && AbstractC6405j.m14274b(bool, Boolean.FALSE)) {
                Object obj8 = linkedHashMap2.get(AbstractC5611h.f25599k);
                if (obj8 == null) {
                    obj8 = null;
                }
                C5604a c5604a2 = (C5604a) obj8;
                if (c5604a2 != null && (function1 = (Function1) c5604a2.f25577b) != null) {
                }
            }
            C0080h c0080h = this.f24460c;
            int i12 = 1;
            char c11 = '\b';
            if (c0080h != null) {
                ContentCaptureSession contentCaptureSession = (ContentCaptureSession) c0080h.f202b;
                AutofillId autofillIdM11954a = AbstractC4528c.m11954a(this.f24458a);
                C5616m c5616mM13133j2 = c5616m.m13133j();
                if (c5616mM13133j2 != null) {
                    autofillIdM11954a = AbstractC4526a.m11947a(contentCaptureSession, AbstractC4528c.m11954a((View) c0080h.f203c), c5616mM13133j2.f25628g);
                    if (autofillIdM11954a != null) {
                        viewStructureM11949c = AbstractC4526a.m11949c(contentCaptureSession, autofillIdM11954a, i11);
                        c4532g = new C4532g(viewStructureM11949c);
                        c5612i = c5616m.f25625d;
                        linkedHashMap = c5612i.f25615a;
                        if (!linkedHashMap.containsKey(C5619p.f25643A)) {
                            bundleM11957a = AbstractC4531f.m11957a(viewStructureM11949c);
                            if (bundleM11957a != null) {
                                bundleM11957a.putLong("android.view.contentcapture.EventTimestamp", this.f24456Y);
                            }
                            obj = linkedHashMap.get(C5619p.f25666s);
                            if (obj == null) {
                                obj = null;
                            }
                            str = (String) obj;
                            if (str != null) {
                                viewStructureM11949c.setId(i11, null, null, str);
                            }
                            obj2 = linkedHashMap.get(C5619p.f25667t);
                            if (obj2 == null) {
                                obj2 = null;
                            }
                            list = (List) obj2;
                            if (list != null) {
                                AbstractC4531f.m11958b(viewStructureM11949c, "android.widget.TextView");
                                AbstractC4531f.m11961e(viewStructureM11949c, AbstractC12649tc.m22168a("\n", list));
                            }
                            obj3 = linkedHashMap.get(C5619p.f25670w);
                            if (obj3 == null) {
                                obj3 = null;
                            }
                            c6285c = (C6285c) obj3;
                            if (c6285c != null) {
                                AbstractC4531f.m11958b(viewStructureM11949c, "android.widget.EditText");
                                AbstractC4531f.m11961e(viewStructureM11949c, c6285c);
                            }
                            obj4 = linkedHashMap.get(C5619p.f25648a);
                            if (obj4 == null) {
                                obj4 = null;
                            }
                            list2 = (List) obj4;
                            if (list2 != null) {
                                AbstractC4531f.m11959c(viewStructureM11949c, AbstractC12649tc.m22168a("\n", list2));
                            }
                            obj5 = linkedHashMap.get(C5619p.f25665r);
                            if (obj5 == null) {
                                obj5 = null;
                            }
                            c5609f = (C5609f) obj5;
                            if (c5609f != null && (strM11102t = AbstractC3763k0.m11102t(c5609f.f25586a)) != null) {
                                AbstractC4531f.m11958b(viewStructureM11949c, strM11102t);
                            }
                            c6312zM11093k = AbstractC3763k0.m11093k(c5612i);
                            if (c6312zM11093k != null) {
                                C6311y c6311y = c6312zM11093k.f27915a;
                                C6286c0 c6286c0 = c6311y.f27906b;
                                InterfaceC10641b interfaceC10641b = c6311y.f27911g;
                                AbstractC4531f.m11962f(viewStructureM11949c, interfaceC10641b.mo117J() * interfaceC10641b.mo122b() * C10651l.m19981c(c6286c0.f27781a.f27887b), 0, 0, 0);
                            }
                            c5616mM13133j = c5616m.m13133j();
                            c6519dMo86f = C6519d.f28597e;
                            if (c5616mM13133j != null && (abstractC1440j1M13127c = c5616m.m13127c()) != null) {
                                abstractC1440j1 = abstractC1440j1M13127c.mo3073B0().f22173Y ? abstractC1440j1M13127c : null;
                                if (abstractC1440j1 != null) {
                                    c6519dMo86f = AbstractC1426f.m3135t(c5616mM13133j.f25622a, 8).mo86f(abstractC1440j1, true);
                                }
                            }
                            AbstractC4531f.m11960d(viewStructureM11949c, (int) c6519dMo86f.f28598a, (int) c6519dMo86f.f28599b, 0, 0, (int) c6519dMo86f.m14531c(), (int) c6519dMo86f.m14530b());
                            c4532g2 = c4532g;
                        }
                    }
                } else {
                    viewStructureM11949c = AbstractC4526a.m11949c(contentCaptureSession, autofillIdM11954a, i11);
                    c4532g = new C4532g(viewStructureM11949c);
                    c5612i = c5616m.f25625d;
                    linkedHashMap = c5612i.f25615a;
                    if (!linkedHashMap.containsKey(C5619p.f25643A)) {
                        bundleM11957a = AbstractC4531f.m11957a(viewStructureM11949c);
                        if (bundleM11957a != null) {
                            bundleM11957a.putLong("android.view.contentcapture.EventTimestamp", this.f24456Y);
                        }
                        obj = linkedHashMap.get(C5619p.f25666s);
                        if (obj == null) {
                            obj = null;
                        }
                        str = (String) obj;
                        if (str != null) {
                            viewStructureM11949c.setId(i11, null, null, str);
                        }
                        obj2 = linkedHashMap.get(C5619p.f25667t);
                        if (obj2 == null) {
                            obj2 = null;
                        }
                        list = (List) obj2;
                        if (list != null) {
                            AbstractC4531f.m11958b(viewStructureM11949c, "android.widget.TextView");
                            AbstractC4531f.m11961e(viewStructureM11949c, AbstractC12649tc.m22168a("\n", list));
                        }
                        obj3 = linkedHashMap.get(C5619p.f25670w);
                        if (obj3 == null) {
                            obj3 = null;
                        }
                        c6285c = (C6285c) obj3;
                        if (c6285c != null) {
                            AbstractC4531f.m11958b(viewStructureM11949c, "android.widget.EditText");
                            AbstractC4531f.m11961e(viewStructureM11949c, c6285c);
                        }
                        obj4 = linkedHashMap.get(C5619p.f25648a);
                        if (obj4 == null) {
                            obj4 = null;
                        }
                        list2 = (List) obj4;
                        if (list2 != null) {
                            AbstractC4531f.m11959c(viewStructureM11949c, AbstractC12649tc.m22168a("\n", list2));
                        }
                        obj5 = linkedHashMap.get(C5619p.f25665r);
                        if (obj5 == null) {
                            obj5 = null;
                        }
                        c5609f = (C5609f) obj5;
                        if (c5609f != null) {
                            AbstractC4531f.m11958b(viewStructureM11949c, strM11102t);
                        }
                        c6312zM11093k = AbstractC3763k0.m11093k(c5612i);
                        if (c6312zM11093k != null) {
                            C6311y c6311y2 = c6312zM11093k.f27915a;
                            C6286c0 c6286c1 = c6311y2.f27906b;
                            InterfaceC10641b interfaceC10641b2 = c6311y2.f27911g;
                            AbstractC4531f.m11962f(viewStructureM11949c, interfaceC10641b2.mo117J() * interfaceC10641b2.mo122b() * C10651l.m19981c(c6286c1.f27781a.f27887b), 0, 0, 0);
                        }
                        c5616mM13133j = c5616m.m13133j();
                        c6519dMo86f = C6519d.f28597e;
                        if (c5616mM13133j != null) {
                            if (abstractC1440j1M13127c.mo3073B0().f22173Y) {
                            }
                            if (abstractC1440j1 != null) {
                                c6519dMo86f = AbstractC1426f.m3135t(c5616mM13133j.f25622a, 8).mo86f(abstractC1440j1, true);
                            }
                        }
                        AbstractC4531f.m11960d(viewStructureM11949c, (int) c6519dMo86f.f28598a, (int) c6519dMo86f.f28599b, 0, 0, (int) c6519dMo86f.m14531c(), (int) c6519dMo86f.m14530b());
                        c4532g2 = c4532g;
                    }
                }
            }
            if (c4532g2 != null) {
                C12950q c12950q = this.f24462e;
                if (c12950q.m22459c(i11)) {
                    int iHashCode = Integer.hashCode(i11) * (-862048943);
                    int i13 = iHashCode ^ (iHashCode << 16);
                    int i14 = i13 & 127;
                    int i15 = c12950q.f47887c;
                    int i16 = (i13 >>> 7) & i15;
                    int i17 = 0;
                    loop0: while (true) {
                        long[] jArr = c12950q.f47885a;
                        int i18 = i16 >> 3;
                        int i19 = (i16 & 7) << 3;
                        int i21 = i16;
                        long j11 = (((-i19) >> 63) & (jArr[i18 + i12] << (64 - i19))) | (jArr[i18] >>> i19);
                        long j12 = (((long) i14) * 72340172838076673L) ^ j11;
                        long j13 = (~j12) & (j12 - 72340172838076673L) & (-9187201950435737472L);
                        while (j13 != 0) {
                            iNumberOfTrailingZeros = (i21 + (Long.numberOfTrailingZeros(j13) >> 3)) & i15;
                            char c12 = c11;
                            if (c12950q.f47886b[iNumberOfTrailingZeros] == i11) {
                                break loop0;
                            }
                            j13 &= j13 - 1;
                            c11 = c12;
                        }
                        char c13 = c11;
                        if ((j11 & ((~j11) << 6) & (-9187201950435737472L)) != 0) {
                            iNumberOfTrailingZeros = -1;
                            break;
                        }
                        i17 += 8;
                        i16 = (i21 + i17) & i15;
                        c11 = c13;
                        i12 = 1;
                    }
                    if (iNumberOfTrailingZeros >= 0) {
                        c12950q.m22462f(iNumberOfTrailingZeros);
                    }
                } else {
                    this.f24461d.m22456g(i11, c4532g2);
                }
            }
            List listM13124h = C5616m.m13124h(c5616m, 4);
            int size = listM13124h.size();
            for (int i22 = 0; i22 < size; i22++) {
                m12743h((C5616m) listM13124h.get(i22));
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m12744i(C5616m c5616m) {
        if (m12739c()) {
            int i11 = c5616m.f25628g;
            C12949p c12949p = this.f24461d;
            if (c12949p.m22451b(i11)) {
                c12949p.m22455f(i11);
            } else {
                this.f24462e.m22457a(i11);
            }
            List listM13124h = C5616m.m13124h(c5616m, 4);
            int size = listM13124h.size();
            for (int i12 = 0; i12 < size; i12++) {
                m12744i((C5616m) listM13124h.get(i12));
            }
        }
    }

    @Override // androidx.lifecycle.InterfaceC0529e
    public final void onStart(LifecycleOwner lifecycleOwner) {
        this.f24460c = (C0080h) this.f24459b.invoke();
        m12743h(this.f24458a.getSemanticsOwner().m13139a());
        m12740d();
    }

    @Override // androidx.lifecycle.InterfaceC0529e
    public final void onStop(LifecycleOwner lifecycleOwner) {
        m12744i(this.f24458a.getSemanticsOwner().m13139a());
        m12740d();
        this.f24460c = null;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.f24453Q.removeCallbacks(this.f24465i2);
        this.f24460c = null;
    }
}
