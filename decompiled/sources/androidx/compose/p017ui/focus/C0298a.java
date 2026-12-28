package androidx.compose.p017ui.focus;

import android.view.KeyEvent;
import androidx.fragment.app.C0436e0;
import androidx.room.C0648i0;
import androidx.room.C0651j0;
import androidx.room.C0656l;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.util.ArrayList;
import je.C6146a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import p008a7.C0138j0;
import p040c0.C1265a;
import p042c2.AbstractC1414b1;
import p042c2.AbstractC1426f;
import p042c2.AbstractC1450n;
import p042c2.C1433h0;
import p042c2.C1488z1;
import p042c2.InterfaceC1447m;
import p081d2.C3778o;
import p135f1.AbstractC4518k;
import p135f1.InterfaceC4519l;
import p255k1.AbstractC6258e;
import p255k1.AbstractC6262i;
import p255k1.AbstractC6277x;
import p255k1.C6255b;
import p255k1.C6259f;
import p255k1.C6260g;
import p255k1.C6265l;
import p255k1.C6266m;
import p255k1.C6269p;
import p255k1.C6274u;
import p255k1.InterfaceC6261h;
import p255k1.InterfaceC6270q;
import p274l1.C6519d;
import p466u1.InterfaceC9997c;
import p492v0.C10629d;
import p494v2.EnumC10649j;
import p578y9.AbstractC12475k0;
import p578y9.AbstractC12493l0;
import p578y9.AbstractC12687ve;
import p600z.AbstractC12934d0;
import p600z.C12952s;

/* JADX INFO: renamed from: androidx.compose.ui.focus.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0298a implements InterfaceC6261h {

    /* JADX INFO: renamed from: a */
    public final C0651j0 f1399a;

    /* JADX INFO: renamed from: b */
    public final C0648i0 f1400b;

    /* JADX INFO: renamed from: c */
    public final C3778o f1401c;

    /* JADX INFO: renamed from: e */
    public final C6259f f1403e;

    /* JADX INFO: renamed from: h */
    public C12952s f1406h;

    /* JADX INFO: renamed from: d */
    public final C6274u f1402d = new C6274u();

    /* JADX INFO: renamed from: f */
    public final C6146a f1404f = new C6146a(4);

    /* JADX INFO: renamed from: g */
    public final InterfaceC4519l f1405g = new FocusPropertiesElement(new C6266m()).mo11932d(new AbstractC1414b1() { // from class: androidx.compose.ui.focus.FocusOwnerImpl$modifier$2
        public final boolean equals(Object obj) {
            return obj == this;
        }

        @Override // p042c2.AbstractC1414b1
        /* JADX INFO: renamed from: f */
        public final AbstractC4518k mo733f() {
            return this.f1397a.f1402d;
        }

        @Override // p042c2.AbstractC1414b1
        /* JADX INFO: renamed from: g */
        public final /* bridge */ /* synthetic */ void mo734g(AbstractC4518k abstractC4518k) {
        }

        public final int hashCode() {
            return this.f1397a.f1402d.hashCode();
        }
    });

    public C0298a(C0656l c0656l, C0651j0 c0651j0, C0656l c0656l2, C0648i0 c0648i0, C0648i0 c0648i1, C3778o c3778o) {
        this.f1399a = c0651j0;
        this.f1400b = c0648i0;
        this.f1401c = c3778o;
        this.f1403e = new C6259f(c0656l, new C0648i0(0, this, C0298a.class, "invalidateOwnerFocusState", "invalidateOwnerFocusState()V", 0, 25));
    }

    /* JADX INFO: renamed from: a */
    public final boolean m777a(int i11, boolean z9, boolean z11) {
        boolean zM14094e;
        C6146a c6146a = this.f1404f;
        C6260g c6260g = C6260g.f27712d;
        try {
            if (c6146a.f27438a) {
                C6146a.m13924b(c6146a);
            }
            c6146a.f27438a = true;
            ((C10629d) c6146a.f27440c).m19930b(c6260g);
            C6274u c6274u = this.f1402d;
            if (!z9) {
                int i12 = AbstractC6262i.f27714a[AbstractC6258e.m14110u(c6274u).ordinal()];
                zM14094e = (i12 == 1 || i12 == 2 || i12 == 3) ? false : AbstractC6258e.m14094e(c6274u, z9);
            }
            C6146a.m13925c(c6146a);
            if (zM14094e && z11) {
                this.f1400b.invoke();
            }
            return zM14094e;
        } catch (Throwable th2) {
            C6146a.m13925c(c6146a);
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:111:0x03cd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:112:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:114:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:116:0x03db  */
    /* JADX WARN: Code duplicated, block: B:118:0x03e7 A[ADDED_TO_REGION, LOOP:14: B:118:0x03e7->B:147:0x0436, LOOP_START, PHI: r6
      0x03e7: PHI (r6v33 f1.k) = (r6v27 f1.k), (r6v34 f1.k) binds: [B:117:0x03e5, B:147:0x0436] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:119:0x03e9  */
    /* JADX WARN: Code duplicated, block: B:121:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:123:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:126:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:157:0x044f  */
    /* JADX WARN: Code duplicated, block: B:158:0x0455  */
    /* JADX WARN: Code duplicated, block: B:160:0x045b  */
    /* JADX WARN: Code duplicated, block: B:162:0x0461  */
    /* JADX WARN: Code duplicated, block: B:164:0x0469  */
    /* JADX WARN: Code duplicated, block: B:166:0x0475 A[ADDED_TO_REGION, LOOP:18: B:166:0x0475->B:195:0x04c4, LOOP_START, PHI: r2
      0x0475: PHI (r2v19 f1.k) = (r2v13 f1.k), (r2v20 f1.k) binds: [B:165:0x0473, B:195:0x04c4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:167:0x0477  */
    /* JADX WARN: Code duplicated, block: B:169:0x047d  */
    /* JADX WARN: Code duplicated, block: B:171:0x0481  */
    /* JADX WARN: Code duplicated, block: B:174:0x0486  */
    /* JADX WARN: Code duplicated, block: B:176:0x048c  */
    /* JADX WARN: Code duplicated, block: B:198:0x04cd  */
    /* JADX WARN: Code duplicated, block: B:205:0x04dd  */
    /* JADX WARN: Code duplicated, block: B:206:0x04e2  */
    /* JADX WARN: Code duplicated, block: B:331:0x065e  */
    /* JADX WARN: Code duplicated, block: B:393:0x044a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:394:0x044b A[EDGE_INSN: B:394:0x044b->B:155:0x044b BREAK  A[LOOP:13: B:115:0x03d9->B:396:0x03d9, LOOP_LABEL: LOOP:13: B:115:0x03d9->B:396:0x03d9], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:400:0x0436 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:412:0x04d6 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:414:0x04d8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:415:0x04d9 A[EDGE_INSN: B:415:0x04d9->B:203:0x04d9 BREAK  A[LOOP:17: B:163:0x0467->B:417:0x0467, LOOP_LABEL: LOOP:17: B:163:0x0467->B:417:0x0467], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:421:0x04c4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:424:0x04bf A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [f1.k] */
    /* JADX WARN: Type inference failed for: r0v12, types: [f1.k] */
    /* JADX WARN: Type inference failed for: r0v16, types: [f1.k] */
    /* JADX WARN: Type inference failed for: r0v17, types: [f1.k] */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22, types: [f1.k] */
    /* JADX WARN: Type inference failed for: r0v23, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v31, types: [f1.k] */
    /* JADX WARN: Type inference failed for: r0v32, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v33 */
    /* JADX WARN: Type inference failed for: r0v34 */
    /* JADX WARN: Type inference failed for: r0v35 */
    /* JADX WARN: Type inference failed for: r0v36 */
    /* JADX WARN: Type inference failed for: r0v51 */
    /* JADX WARN: Type inference failed for: r0v52 */
    /* JADX WARN: Type inference failed for: r0v53 */
    /* JADX WARN: Type inference failed for: r0v54 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r2v35, types: [v0.d] */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v37 */
    /* JADX WARN: Type inference failed for: r2v38, types: [v0.d] */
    /* JADX WARN: Type inference failed for: r2v40 */
    /* JADX WARN: Type inference failed for: r2v41, types: [v0.d] */
    /* JADX WARN: Type inference failed for: r2v42 */
    /* JADX WARN: Type inference failed for: r2v43 */
    /* JADX WARN: Type inference failed for: r2v44, types: [v0.d] */
    /* JADX WARN: Type inference failed for: r2v83 */
    /* JADX WARN: Type inference failed for: r2v84 */
    /* JADX WARN: Type inference failed for: r2v85 */
    /* JADX WARN: Type inference failed for: r2v86 */
    /* JADX WARN: Type inference failed for: r2v87 */
    /* JADX WARN: Type inference failed for: r2v88 */
    /* JADX WARN: Type inference failed for: r2v89 */
    /* JADX WARN: Type inference failed for: r2v90 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18, types: [f1.k] */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v20, types: [f1.k] */
    /* JADX WARN: Type inference failed for: r6v21, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v39 */
    /* JADX WARN: Type inference failed for: r6v48 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v79 */
    /* JADX WARN: Type inference failed for: r6v80 */
    /* JADX WARN: Type inference failed for: r7v10, types: [v0.d] */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v26, types: [f1.k] */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v28, types: [f1.k] */
    /* JADX WARN: Type inference failed for: r7v29, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v30 */
    /* JADX WARN: Type inference failed for: r7v31 */
    /* JADX WARN: Type inference failed for: r7v32 */
    /* JADX WARN: Type inference failed for: r7v33 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v52 */
    /* JADX WARN: Type inference failed for: r7v53 */
    /* JADX WARN: Type inference failed for: r7v54 */
    /* JADX WARN: Type inference failed for: r7v55 */
    /* JADX WARN: Type inference failed for: r7v56 */
    /* JADX WARN: Type inference failed for: r7v57 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [v0.d] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v100 */
    /* JADX WARN: Type inference failed for: r8v101 */
    /* JADX WARN: Type inference failed for: r8v102 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19, types: [v0.d] */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22, types: [v0.d] */
    /* JADX WARN: Type inference failed for: r8v99 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX INFO: renamed from: b */
    public final boolean m778b(KeyEvent keyEvent, Function0 function0) {
        int iNumberOfTrailingZeros;
        AbstractC4518k abstractC4518k;
        AbstractC4518k abstractC4518k2;
        C1433h0 c1433h0M3137v;
        ?? M3121f;
        InterfaceC1447m interfaceC1447m;
        AbstractC4518k abstractC4518k3;
        C0138j0 c0138j0;
        ?? c10629d;
        AbstractC4518k abstractC4518k4;
        C1433h0 c1433h0M3137v2;
        ?? M3121f2;
        InterfaceC1447m interfaceC1447m2;
        C0138j0 c0138j1;
        ?? c10629d2;
        int size;
        C0138j0 c0138j2;
        long j11;
        C12952s c12952s;
        long j12;
        long j13;
        int iNumberOfTrailingZeros2;
        long j14;
        long[] jArr;
        long[] jArr2;
        if (this.f1403e.m14116a()) {
            System.out.println((Object) "FocusRelatedWarning: Dispatching key event while focus system is invalidated.");
            return false;
        }
        long jM22005a = AbstractC12493l0.m22005a(keyEvent.getKeyCode());
        int iM21991a = AbstractC12475k0.m21991a(keyEvent);
        int i11 = 1;
        int i12 = -862048943;
        long j15 = 255;
        if (iM21991a != 2) {
            if (iM21991a == 1) {
                C12952s c12952s2 = this.f1406h;
                if (c12952s2 != null && c12952s2.m22467a(jM22005a)) {
                    C12952s c12952s3 = this.f1406h;
                    if (c12952s3 != null) {
                        int iHashCode = Long.hashCode(jM22005a) * (-862048943);
                        int i13 = iHashCode ^ (iHashCode << 16);
                        int i14 = i13 & 127;
                        int i15 = c12952s3.f47898c;
                        int i16 = (i13 >>> 7) & i15;
                        int i17 = 0;
                        loop24: while (true) {
                            long[] jArr3 = c12952s3.f47896a;
                            int i18 = i16 >> 3;
                            int i19 = (i16 & 7) << 3;
                            long j16 = ((jArr3[i18 + 1] << (64 - i19)) & ((-i19) >> 63)) | (jArr3[i18] >>> i19);
                            long j17 = (((long) i14) * 72340172838076673L) ^ j16;
                            for (long j18 = (~j17) & (j17 - 72340172838076673L) & (-9187201950435737472L); j18 != 0; j18 &= j18 - 1) {
                                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j18) >> 3) + i16) & i15;
                                if (c12952s3.f47897b[iNumberOfTrailingZeros] == jM22005a) {
                                    break loop24;
                                }
                            }
                            if ((j16 & ((~j16) << 6) & (-9187201950435737472L)) != 0) {
                                iNumberOfTrailingZeros = -1;
                                break;
                            }
                            i17 += 8;
                            i16 = (i16 + i17) & i15;
                        }
                        if (iNumberOfTrailingZeros >= 0) {
                            c12952s3.f47899d--;
                            long[] jArr4 = c12952s3.f47896a;
                            int i21 = c12952s3.f47898c;
                            int i22 = iNumberOfTrailingZeros >> 3;
                            int i23 = (iNumberOfTrailingZeros & 7) << 3;
                            long j19 = (jArr4[i22] & (~(255 << i23))) | (254 << i23);
                            jArr4[i22] = j19;
                            jArr4[(((iNumberOfTrailingZeros - 7) & i21) + (i21 & 7)) >> 3] = j19;
                        }
                    }
                }
            }
            return false;
        }
        C12952s c12952s4 = this.f1406h;
        if (c12952s4 == null) {
            c12952s4 = new C12952s(3);
            this.f1406h = c12952s4;
        }
        C12952s c12952s5 = c12952s4;
        int iHashCode2 = Long.hashCode(jM22005a) * (-862048943);
        int i24 = iHashCode2 ^ (iHashCode2 << 16);
        int i25 = i24 >>> 7;
        int i26 = i24 & 127;
        int i27 = c12952s5.f47898c;
        int i28 = i25 & i27;
        int i29 = 0;
        loop0: while (true) {
            long[] jArr5 = c12952s5.f47896a;
            int i31 = i28 >> 3;
            int i32 = (i28 & 7) << 3;
            int i33 = i12;
            long j21 = (jArr5[i31] >>> i32) | ((jArr5[i31 + i11] << (64 - i32)) & ((-i32) >> 63));
            long j22 = i26;
            int i34 = i11;
            int i35 = i27;
            long j23 = j21 ^ (j22 * 72340172838076673L);
            long j24 = (j23 - 72340172838076673L) & (~j23) & (-9187201950435737472L);
            while (j24 != 0) {
                iNumberOfTrailingZeros2 = (i28 + (Long.numberOfTrailingZeros(j24) >> 3)) & i35;
                int i36 = i34;
                if (c12952s5.f47897b[iNumberOfTrailingZeros2] == jM22005a) {
                    j11 = jM22005a;
                    c12952s = c12952s5;
                    break loop0;
                }
                j24 &= j24 - 1;
                i34 = i36;
            }
            int i37 = i34;
            if ((((~j21) << 6) & j21 & (-9187201950435737472L)) != 0) {
                int iM22468b = c12952s5.m22468b(i25);
                if (c12952s5.f47900e != 0 || ((c12952s5.f47896a[iM22468b >> 3] >> ((iM22468b & 7) << 3)) & 255) == 254) {
                    j11 = jM22005a;
                    c12952s = c12952s5;
                    j12 = 255;
                    j13 = 128;
                } else {
                    int i38 = c12952s5.f47898c;
                    if (i38 > 8) {
                        j13 = 128;
                        j11 = jM22005a;
                        char c11 = '\b';
                        if (Long.compareUnsigned(((long) c12952s5.f47899d) * 32, ((long) i38) * 25) <= 0) {
                            long[] jArr6 = c12952s5.f47896a;
                            int i39 = c12952s5.f47898c;
                            long[] jArr7 = c12952s5.f47897b;
                            int i41 = (i39 + 7) >> 3;
                            int i42 = 0;
                            while (i42 < i41) {
                                long j25 = jArr6[i42] & (-9187201950435737472L);
                                jArr6[i42] = ((~j25) + (j25 >>> 7)) & (-72340172838076674L);
                                i42++;
                                c12952s5 = c12952s5;
                                c11 = c11;
                            }
                            c12952s = c12952s5;
                            int iM15707x = AbstractC7329l.m15707x(jArr6);
                            int i43 = iM15707x - 1;
                            long j26 = 72057594037927935L;
                            jArr6[i43] = (jArr6[i43] & 72057594037927935L) | (-72057594037927936L);
                            jArr6[iM15707x] = jArr6[0];
                            int i44 = 0;
                            while (i44 != i39) {
                                int i45 = i44 >> 3;
                                int i46 = (i44 & 7) << 3;
                                long j27 = (jArr6[i45] >> i46) & 255;
                                if (j27 != 128 && j27 == 254) {
                                    int iHashCode3 = Long.hashCode(jArr7[i44]) * i33;
                                    int i47 = iHashCode3 ^ (iHashCode3 << 16);
                                    int i48 = i47 >>> 7;
                                    int iM22468b2 = c12952s.m22468b(i48);
                                    int i49 = i48 & i39;
                                    long j28 = j26;
                                    if (((iM22468b2 - i49) & i39) / 8 == ((i44 - i49) & i39) / 8) {
                                        jArr2 = jArr7;
                                        jArr6[i45] = ((~(255 << i46)) & jArr6[i45]) | (((long) (i47 & 127)) << i46);
                                        jArr6[jArr6.length - 1] = (jArr6[0] & j28) | Long.MIN_VALUE;
                                    } else {
                                        jArr2 = jArr7;
                                        int i51 = iM22468b2 >> 3;
                                        long j29 = jArr6[i51];
                                        int i52 = (iM22468b2 & 7) << 3;
                                        if (((j29 >> i52) & 255) == 128) {
                                            jArr6[i51] = ((~(255 << i52)) & j29) | (((long) (i47 & 127)) << i52);
                                            jArr6[i45] = (jArr6[i45] & (~(255 << i46))) | (128 << i46);
                                            jArr2[iM22468b2] = jArr2[i44];
                                            jArr2[i44] = 0;
                                        } else {
                                            jArr6[i51] = ((~(255 << i52)) & j29) | (((long) (i47 & 127)) << i52);
                                            long j31 = jArr2[iM22468b2];
                                            jArr2[iM22468b2] = jArr2[i44];
                                            jArr2[i44] = j31;
                                            i44--;
                                        }
                                        jArr6[jArr6.length - 1] = (jArr6[0] & j28) | Long.MIN_VALUE;
                                    }
                                    i44++;
                                    i39 = i39;
                                    j26 = j28;
                                    jArr7 = jArr2;
                                } else {
                                    i44++;
                                }
                            }
                            c12952s.f47900e = AbstractC12934d0.m22419a(c12952s.f47898c) - c12952s.f47899d;
                        }
                        j12 = j15;
                        iM22468b = c12952s.m22468b(i25);
                    } else {
                        j11 = jM22005a;
                        j13 = 128;
                    }
                    c12952s = c12952s5;
                    int iM22420b = AbstractC12934d0.m22420b(c12952s.f47898c);
                    long[] jArr8 = c12952s.f47896a;
                    long[] jArr9 = c12952s.f47897b;
                    int i53 = c12952s.f47898c;
                    c12952s.m22469c(iM22420b);
                    long[] jArr10 = c12952s.f47896a;
                    long[] jArr11 = c12952s.f47897b;
                    int i54 = c12952s.f47898c;
                    int i55 = 0;
                    while (i55 < i53) {
                        if (((jArr8[i55 >> 3] >> ((i55 & 7) << 3)) & j15) < j13) {
                            long j32 = jArr9[i55];
                            int iHashCode4 = Long.hashCode(j32) * i33;
                            int i56 = iHashCode4 ^ (iHashCode4 << 16);
                            j14 = j15;
                            int iM22468b3 = c12952s.m22468b(i56 >>> 7);
                            jArr = jArr10;
                            int i57 = iM22468b3 >> 3;
                            int i58 = (iM22468b3 & 7) << 3;
                            long j33 = (jArr[i57] & (~(j14 << i58))) | (((long) (i56 & 127)) << i58);
                            jArr[i57] = j33;
                            jArr[(((iM22468b3 - 7) & i54) + (i54 & 7)) >> 3] = j33;
                            jArr11[iM22468b3] = j32;
                        } else {
                            j14 = j15;
                            jArr = jArr10;
                        }
                        i55++;
                        jArr10 = jArr;
                        jArr8 = jArr8;
                        j15 = j14;
                    }
                    j12 = j15;
                    iM22468b = c12952s.m22468b(i25);
                }
                iNumberOfTrailingZeros2 = iM22468b;
                c12952s.f47899d++;
                int i59 = c12952s.f47900e;
                long[] jArr12 = c12952s.f47896a;
                int i60 = iNumberOfTrailingZeros2 >> 3;
                long j34 = jArr12[i60];
                int i61 = (iNumberOfTrailingZeros2 & 7) << 3;
                c12952s.f47900e = i59 - (((j34 >> i61) & j12) == j13 ? i37 : 0);
                int i62 = c12952s.f47898c;
                long j35 = (j34 & (~(j12 << i61))) | (j22 << i61);
                jArr12[i60] = j35;
                jArr12[(((iNumberOfTrailingZeros2 - 7) & i62) + (i62 & 7)) >> 3] = j35;
                break;
            }
            i29 += 8;
            i28 = (i28 + i29) & i35;
            i11 = i37;
            i12 = i33;
            i27 = i35;
        }
        c12952s.f47897b[iNumberOfTrailingZeros2] = j11;
        C6274u c6274u = this.f1402d;
        C6274u c6274uM14096g = AbstractC6258e.m14096g(c6274u);
        if (c6274uM14096g != null) {
            AbstractC4518k abstractC4518k5 = c6274uM14096g.f22174a;
            if (!abstractC4518k5.f22173Y) {
                AbstractC12687ve.m22203b("visitLocalDescendants called on an unattached node");
                throw null;
            }
            if ((abstractC4518k5.f22177d & 9216) != 0) {
                abstractC4518k3 = null;
                for (AbstractC4518k abstractC4518k6 = abstractC4518k5.f22179f; abstractC4518k6 != null; abstractC4518k6 = abstractC4518k6.f22179f) {
                    int i63 = abstractC4518k6.f22176c;
                    if ((i63 & 9216) != 0) {
                        if ((i63 & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
                            break;
                        }
                        abstractC4518k3 = abstractC4518k6;
                    }
                }
            } else {
                abstractC4518k3 = null;
            }
            if (abstractC4518k3 == null) {
                if (c6274uM14096g != null) {
                    abstractC4518k4 = c6274uM14096g.f22174a;
                    if (abstractC4518k4.f22173Y) {
                        throw new IllegalStateException("visitAncestors called on an unattached node");
                    }
                    c1433h0M3137v2 = AbstractC1426f.m3137v(c6274uM14096g);
                    loop13: while (true) {
                        if (c1433h0M3137v2 != null) {
                            M3121f2 = 0;
                            break;
                        }
                        if ((((AbstractC4518k) c1433h0M3137v2.f5763p2.f389f).f22177d & SpenSettingSelectionInfo.FIND_TYPE_PAINTING) != 0) {
                            while (abstractC4518k4 != null) {
                                if ((abstractC4518k4.f22176c & SpenSettingSelectionInfo.FIND_TYPE_PAINTING) != 0) {
                                    c10629d2 = 0;
                                    M3121f2 = abstractC4518k4;
                                    while (M3121f2 != 0) {
                                        if (M3121f2 instanceof InterfaceC9997c) {
                                            break loop13;
                                        }
                                        if ((M3121f2.f22176c & SpenSettingSelectionInfo.FIND_TYPE_PAINTING) == 0 && (M3121f2 instanceof AbstractC1450n)) {
                                            AbstractC4518k abstractC4518k7 = ((AbstractC1450n) M3121f2).f5839V1;
                                            int i64 = 0;
                                            M3121f2 = M3121f2;
                                            c10629d2 = c10629d2;
                                            while (abstractC4518k7 != null) {
                                                if ((abstractC4518k7.f22176c & SpenSettingSelectionInfo.FIND_TYPE_PAINTING) != 0) {
                                                    i64++;
                                                    c10629d2 = c10629d2;
                                                    if (i64 == 1) {
                                                        M3121f2 = abstractC4518k7;
                                                    } else {
                                                        if (c10629d2 == 0) {
                                                            c10629d2 = new C10629d(new AbstractC4518k[16]);
                                                        }
                                                        if (M3121f2 != 0) {
                                                            c10629d2.m19930b(M3121f2);
                                                            M3121f2 = 0;
                                                        }
                                                        c10629d2.m19930b(abstractC4518k7);
                                                    }
                                                }
                                                abstractC4518k7 = abstractC4518k7.f22179f;
                                                M3121f2 = M3121f2;
                                                c10629d2 = c10629d2;
                                            }
                                            if (i64 == 1) {
                                            }
                                        }
                                        M3121f2 = AbstractC1426f.m3121f(c10629d2);
                                    }
                                }
                                abstractC4518k4 = abstractC4518k4.f22178e;
                            }
                        }
                        c1433h0M3137v2 = c1433h0M3137v2.m3184t();
                        abstractC4518k4 = (c1433h0M3137v2 != null || (c0138j1 = c1433h0M3137v2.f5763p2) == null) ? null : (C1488z1) c0138j1.f388e;
                    }
                    interfaceC1447m2 = (InterfaceC9997c) M3121f2;
                    if (interfaceC1447m2 != null) {
                        abstractC4518k3 = ((AbstractC4518k) interfaceC1447m2).f22174a;
                    } else {
                        abstractC4518k = c6274u.f22174a;
                        if (abstractC4518k.f22173Y) {
                            throw new IllegalStateException("visitAncestors called on an unattached node");
                        }
                        abstractC4518k2 = abstractC4518k.f22178e;
                        c1433h0M3137v = AbstractC1426f.m3137v(c6274u);
                        loop17: while (true) {
                            if (c1433h0M3137v != null) {
                                M3121f = 0;
                                break;
                            }
                            if ((((AbstractC4518k) c1433h0M3137v.f5763p2.f389f).f22177d & SpenSettingSelectionInfo.FIND_TYPE_PAINTING) != 0) {
                                while (abstractC4518k2 != null) {
                                    if ((abstractC4518k2.f22176c & SpenSettingSelectionInfo.FIND_TYPE_PAINTING) != 0) {
                                        M3121f = abstractC4518k2;
                                        c10629d = 0;
                                        while (M3121f != 0) {
                                            if (M3121f instanceof InterfaceC9997c) {
                                                break loop17;
                                            }
                                            if ((M3121f.f22176c & SpenSettingSelectionInfo.FIND_TYPE_PAINTING) == 0 && (M3121f instanceof AbstractC1450n)) {
                                                AbstractC4518k abstractC4518k8 = ((AbstractC1450n) M3121f).f5839V1;
                                                int i65 = 0;
                                                M3121f = M3121f;
                                                c10629d = c10629d;
                                                while (abstractC4518k8 != null) {
                                                    if ((abstractC4518k8.f22176c & SpenSettingSelectionInfo.FIND_TYPE_PAINTING) != 0) {
                                                        i65++;
                                                        c10629d = c10629d;
                                                        if (i65 == 1) {
                                                            M3121f = abstractC4518k8;
                                                        } else {
                                                            if (c10629d == 0) {
                                                                c10629d = new C10629d(new AbstractC4518k[16]);
                                                            }
                                                            if (M3121f != 0) {
                                                                c10629d.m19930b(M3121f);
                                                                M3121f = 0;
                                                            }
                                                            c10629d.m19930b(abstractC4518k8);
                                                        }
                                                    }
                                                    abstractC4518k8 = abstractC4518k8.f22179f;
                                                    M3121f = M3121f;
                                                    c10629d = c10629d;
                                                }
                                                if (i65 == 1) {
                                                }
                                            }
                                            M3121f = AbstractC1426f.m3121f(c10629d);
                                        }
                                    }
                                    abstractC4518k2 = abstractC4518k2.f22178e;
                                }
                            }
                            c1433h0M3137v = c1433h0M3137v.m3184t();
                            abstractC4518k2 = (c1433h0M3137v != null || (c0138j0 = c1433h0M3137v.f5763p2) == null) ? null : (C1488z1) c0138j0.f388e;
                        }
                        interfaceC1447m = (InterfaceC9997c) M3121f;
                        if (interfaceC1447m != null) {
                            abstractC4518k3 = ((AbstractC4518k) interfaceC1447m).f22174a;
                        } else {
                            abstractC4518k3 = null;
                        }
                    }
                } else {
                    abstractC4518k = c6274u.f22174a;
                    if (abstractC4518k.f22173Y) {
                        throw new IllegalStateException("visitAncestors called on an unattached node");
                    }
                    abstractC4518k2 = abstractC4518k.f22178e;
                    c1433h0M3137v = AbstractC1426f.m3137v(c6274u);
                    loop17: while (true) {
                        if (c1433h0M3137v != null) {
                            M3121f = 0;
                            break;
                        }
                        if ((((AbstractC4518k) c1433h0M3137v.f5763p2.f389f).f22177d & SpenSettingSelectionInfo.FIND_TYPE_PAINTING) != 0) {
                            while (abstractC4518k2 != null) {
                                if ((abstractC4518k2.f22176c & SpenSettingSelectionInfo.FIND_TYPE_PAINTING) != 0) {
                                    M3121f = abstractC4518k2;
                                    c10629d = 0;
                                    while (M3121f != 0) {
                                        if (M3121f instanceof InterfaceC9997c) {
                                            break loop17;
                                            break loop17;
                                        }
                                        if ((M3121f.f22176c & SpenSettingSelectionInfo.FIND_TYPE_PAINTING) == 0) {
                                        }
                                        M3121f = AbstractC1426f.m3121f(c10629d);
                                    }
                                }
                                abstractC4518k2 = abstractC4518k2.f22178e;
                            }
                        }
                        c1433h0M3137v = c1433h0M3137v.m3184t();
                        if (c1433h0M3137v != null) {
                        }
                    }
                    interfaceC1447m = (InterfaceC9997c) M3121f;
                    if (interfaceC1447m != null) {
                        abstractC4518k3 = ((AbstractC4518k) interfaceC1447m).f22174a;
                    } else {
                        abstractC4518k3 = null;
                    }
                }
            }
        } else if (c6274uM14096g != null) {
            abstractC4518k4 = c6274uM14096g.f22174a;
            if (abstractC4518k4.f22173Y) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            c1433h0M3137v2 = AbstractC1426f.m3137v(c6274uM14096g);
            loop13: while (true) {
                if (c1433h0M3137v2 != null) {
                    M3121f2 = 0;
                    break;
                }
                if ((((AbstractC4518k) c1433h0M3137v2.f5763p2.f389f).f22177d & SpenSettingSelectionInfo.FIND_TYPE_PAINTING) != 0) {
                    while (abstractC4518k4 != null) {
                        if ((abstractC4518k4.f22176c & SpenSettingSelectionInfo.FIND_TYPE_PAINTING) != 0) {
                            c10629d2 = 0;
                            M3121f2 = abstractC4518k4;
                            while (M3121f2 != 0) {
                                if (M3121f2 instanceof InterfaceC9997c) {
                                    break loop13;
                                    break loop13;
                                }
                                if ((M3121f2.f22176c & SpenSettingSelectionInfo.FIND_TYPE_PAINTING) == 0) {
                                }
                                M3121f2 = AbstractC1426f.m3121f(c10629d2);
                            }
                        }
                        abstractC4518k4 = abstractC4518k4.f22178e;
                    }
                }
                c1433h0M3137v2 = c1433h0M3137v2.m3184t();
                if (c1433h0M3137v2 != null) {
                }
            }
            interfaceC1447m2 = (InterfaceC9997c) M3121f2;
            if (interfaceC1447m2 != null) {
                abstractC4518k3 = ((AbstractC4518k) interfaceC1447m2).f22174a;
            } else {
                abstractC4518k = c6274u.f22174a;
                if (abstractC4518k.f22173Y) {
                    throw new IllegalStateException("visitAncestors called on an unattached node");
                }
                abstractC4518k2 = abstractC4518k.f22178e;
                c1433h0M3137v = AbstractC1426f.m3137v(c6274u);
                loop17: while (true) {
                    if (c1433h0M3137v != null) {
                        M3121f = 0;
                        break;
                    }
                    if ((((AbstractC4518k) c1433h0M3137v.f5763p2.f389f).f22177d & SpenSettingSelectionInfo.FIND_TYPE_PAINTING) != 0) {
                        while (abstractC4518k2 != null) {
                            if ((abstractC4518k2.f22176c & SpenSettingSelectionInfo.FIND_TYPE_PAINTING) != 0) {
                                M3121f = abstractC4518k2;
                                c10629d = 0;
                                while (M3121f != 0) {
                                    if (M3121f instanceof InterfaceC9997c) {
                                        break loop17;
                                        break loop17;
                                    }
                                    if ((M3121f.f22176c & SpenSettingSelectionInfo.FIND_TYPE_PAINTING) == 0) {
                                    }
                                    M3121f = AbstractC1426f.m3121f(c10629d);
                                }
                            }
                            abstractC4518k2 = abstractC4518k2.f22178e;
                        }
                    }
                    c1433h0M3137v = c1433h0M3137v.m3184t();
                    if (c1433h0M3137v != null) {
                    }
                }
                interfaceC1447m = (InterfaceC9997c) M3121f;
                if (interfaceC1447m != null) {
                    abstractC4518k3 = ((AbstractC4518k) interfaceC1447m).f22174a;
                } else {
                    abstractC4518k3 = null;
                }
            }
        } else {
            abstractC4518k = c6274u.f22174a;
            if (abstractC4518k.f22173Y) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            abstractC4518k2 = abstractC4518k.f22178e;
            c1433h0M3137v = AbstractC1426f.m3137v(c6274u);
            loop17: while (true) {
                if (c1433h0M3137v != null) {
                    M3121f = 0;
                    break;
                }
                if ((((AbstractC4518k) c1433h0M3137v.f5763p2.f389f).f22177d & SpenSettingSelectionInfo.FIND_TYPE_PAINTING) != 0) {
                    while (abstractC4518k2 != null) {
                        if ((abstractC4518k2.f22176c & SpenSettingSelectionInfo.FIND_TYPE_PAINTING) != 0) {
                            M3121f = abstractC4518k2;
                            c10629d = 0;
                            while (M3121f != 0) {
                                if (M3121f instanceof InterfaceC9997c) {
                                    break loop17;
                                    break loop17;
                                }
                                if ((M3121f.f22176c & SpenSettingSelectionInfo.FIND_TYPE_PAINTING) == 0) {
                                }
                                M3121f = AbstractC1426f.m3121f(c10629d);
                            }
                        }
                        abstractC4518k2 = abstractC4518k2.f22178e;
                    }
                }
                c1433h0M3137v = c1433h0M3137v.m3184t();
                if (c1433h0M3137v != null) {
                }
            }
            interfaceC1447m = (InterfaceC9997c) M3121f;
            if (interfaceC1447m != null) {
                abstractC4518k3 = ((AbstractC4518k) interfaceC1447m).f22174a;
            } else {
                abstractC4518k3 = null;
            }
        }
        if (abstractC4518k3 != null) {
            AbstractC4518k abstractC4518k9 = abstractC4518k3.f22174a;
            if (!abstractC4518k9.f22173Y) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            AbstractC4518k abstractC4518k10 = abstractC4518k9.f22178e;
            C1433h0 c1433h0M3137v3 = AbstractC1426f.m3137v(abstractC4518k3);
            ArrayList arrayList = null;
            while (c1433h0M3137v3 != null) {
                if ((((AbstractC4518k) c1433h0M3137v3.f5763p2.f389f).f22177d & SpenSettingSelectionInfo.FIND_TYPE_PAINTING) != 0) {
                    while (abstractC4518k10 != null) {
                        if ((abstractC4518k10.f22176c & SpenSettingSelectionInfo.FIND_TYPE_PAINTING) != 0) {
                            AbstractC4518k abstractC4518kM3121f = abstractC4518k10;
                            C10629d c10629d3 = null;
                            while (abstractC4518kM3121f != null) {
                                if (abstractC4518kM3121f instanceof InterfaceC9997c) {
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    arrayList.add(abstractC4518kM3121f);
                                } else if ((abstractC4518kM3121f.f22176c & SpenSettingSelectionInfo.FIND_TYPE_PAINTING) != 0 && (abstractC4518kM3121f instanceof AbstractC1450n)) {
                                    int i66 = 0;
                                    for (AbstractC4518k abstractC4518k11 = ((AbstractC1450n) abstractC4518kM3121f).f5839V1; abstractC4518k11 != null; abstractC4518k11 = abstractC4518k11.f22179f) {
                                        if ((abstractC4518k11.f22176c & SpenSettingSelectionInfo.FIND_TYPE_PAINTING) != 0) {
                                            i66++;
                                            if (i66 == 1) {
                                                abstractC4518kM3121f = abstractC4518k11;
                                            } else {
                                                if (c10629d3 == null) {
                                                    c10629d3 = new C10629d(new AbstractC4518k[16]);
                                                }
                                                if (abstractC4518kM3121f != null) {
                                                    c10629d3.m19930b(abstractC4518kM3121f);
                                                    abstractC4518kM3121f = null;
                                                }
                                                c10629d3.m19930b(abstractC4518k11);
                                            }
                                        }
                                    }
                                    if (i66 == 1) {
                                    }
                                }
                                abstractC4518kM3121f = AbstractC1426f.m3121f(c10629d3);
                            }
                        }
                        abstractC4518k10 = abstractC4518k10.f22178e;
                    }
                }
                c1433h0M3137v3 = c1433h0M3137v3.m3184t();
                abstractC4518k10 = (c1433h0M3137v3 == null || (c0138j2 = c1433h0M3137v3.f5763p2) == null) ? null : (C1488z1) c0138j2.f388e;
            }
            if (arrayList != null && (size = arrayList.size() - 1) >= 0) {
                while (true) {
                    int i67 = size - 1;
                    if (((InterfaceC9997c) arrayList.get(size)).mo10893f(keyEvent)) {
                        return true;
                    }
                    if (i67 < 0) {
                        break;
                    }
                    size = i67;
                }
            }
            ?? M3121f3 = abstractC4518k3.f22174a;
            ?? c10629d4 = 0;
            while (M3121f3 != 0) {
                if (M3121f3 instanceof InterfaceC9997c) {
                    if (((InterfaceC9997c) M3121f3).mo10893f(keyEvent)) {
                        return true;
                    }
                } else if ((M3121f3.f22176c & SpenSettingSelectionInfo.FIND_TYPE_PAINTING) != 0 && (M3121f3 instanceof AbstractC1450n)) {
                    AbstractC4518k abstractC4518k12 = ((AbstractC1450n) M3121f3).f5839V1;
                    int i68 = 0;
                    M3121f3 = M3121f3;
                    c10629d4 = c10629d4;
                    while (abstractC4518k12 != null) {
                        if ((abstractC4518k12.f22176c & SpenSettingSelectionInfo.FIND_TYPE_PAINTING) != 0) {
                            i68++;
                            c10629d4 = c10629d4;
                            if (i68 == 1) {
                                M3121f3 = abstractC4518k12;
                            } else {
                                if (c10629d4 == 0) {
                                    c10629d4 = new C10629d(new AbstractC4518k[16]);
                                }
                                if (M3121f3 != 0) {
                                    c10629d4.m19930b(M3121f3);
                                    M3121f3 = 0;
                                }
                                c10629d4.m19930b(abstractC4518k12);
                            }
                        }
                        abstractC4518k12 = abstractC4518k12.f22179f;
                        M3121f3 = M3121f3;
                        c10629d4 = c10629d4;
                    }
                    if (i68 == 1) {
                    }
                }
                M3121f3 = AbstractC1426f.m3121f(c10629d4);
            }
            if (((Boolean) function0.invoke()).booleanValue()) {
                return true;
            }
            ?? M3121f4 = abstractC4518k3.f22174a;
            ?? c10629d5 = 0;
            while (M3121f4 != 0) {
                if (M3121f4 instanceof InterfaceC9997c) {
                    if (((InterfaceC9997c) M3121f4).mo10894q(keyEvent)) {
                        return true;
                    }
                } else if ((M3121f4.f22176c & SpenSettingSelectionInfo.FIND_TYPE_PAINTING) != 0 && (M3121f4 instanceof AbstractC1450n)) {
                    AbstractC4518k abstractC4518k13 = ((AbstractC1450n) M3121f4).f5839V1;
                    int i69 = 0;
                    M3121f4 = M3121f4;
                    c10629d5 = c10629d5;
                    while (abstractC4518k13 != null) {
                        if ((abstractC4518k13.f22176c & SpenSettingSelectionInfo.FIND_TYPE_PAINTING) != 0) {
                            i69++;
                            c10629d5 = c10629d5;
                            if (i69 == 1) {
                                M3121f4 = abstractC4518k13;
                            } else {
                                if (c10629d5 == 0) {
                                    c10629d5 = new C10629d(new AbstractC4518k[16]);
                                }
                                if (M3121f4 != 0) {
                                    c10629d5.m19930b(M3121f4);
                                    M3121f4 = 0;
                                }
                                c10629d5.m19930b(abstractC4518k13);
                            }
                        }
                        abstractC4518k13 = abstractC4518k13.f22179f;
                        M3121f4 = M3121f4;
                        c10629d5 = c10629d5;
                    }
                    if (i69 == 1) {
                    }
                }
                M3121f4 = AbstractC1426f.m3121f(c10629d5);
            }
            if (arrayList != null) {
                int size2 = arrayList.size();
                for (int i70 = 0; i70 < size2; i70++) {
                    if (((InterfaceC9997c) arrayList.get(i70)).mo10894q(keyEvent)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0061 A[PHI: r8
      0x0061: PHI (r8v12 k1.p) = (r8v10 k1.p), (r8v14 k1.p) binds: [B:37:0x0080, B:23:0x005c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: c */
    public final Boolean m779c(int i11, C6519d c6519d, Function1 function1) {
        boolean zM14090a;
        C0138j0 c0138j0;
        C6269p c6269p;
        boolean z9;
        C6274u c6274u = this.f1402d;
        C6274u c6274uM14096g = AbstractC6258e.m14096g(c6274u);
        int i12 = 4;
        C3778o c3778o = this.f1401c;
        C6274u c6274u2 = null;
        if (c6274uM14096g != null) {
            EnumC10649j enumC10649j = (EnumC10649j) c3778o.get();
            C6265l c6265lM14122v0 = c6274uM14096g.m14122v0();
            C6269p c6269p2 = c6265lM14122v0.f27727h;
            C6269p c6269p3 = c6265lM14122v0.f27728i;
            if (i11 == 1) {
                c6269p = c6265lM14122v0.f27721b;
            } else if (i11 == 2) {
                c6269p = c6265lM14122v0.f27722c;
            } else if (i11 == 5) {
                c6269p = c6265lM14122v0.f27723d;
            } else if (i11 == 6) {
                c6269p = c6265lM14122v0.f27724e;
            } else if (i11 == 3) {
                int i13 = AbstractC6277x.f27744a[enumC10649j.ordinal()];
                if (i13 != 1) {
                    if (i13 != 2) {
                        throw new C0436e0(7);
                    }
                    c6269p2 = c6269p3;
                }
                if (c6269p2 == C6269p.f27732b) {
                    c6269p2 = null;
                }
                if (c6269p2 == null) {
                    c6269p = c6265lM14122v0.f27725f;
                } else {
                    c6269p = c6269p2;
                }
            } else if (i11 == 4) {
                int i14 = AbstractC6277x.f27744a[enumC10649j.ordinal()];
                if (i14 == 1) {
                    c6269p2 = c6269p3;
                } else if (i14 != 2) {
                    throw new C0436e0(7);
                }
                if (c6269p2 == C6269p.f27732b) {
                    c6269p2 = null;
                }
                if (c6269p2 == null) {
                    c6269p = c6265lM14122v0.f27726g;
                } else {
                    c6269p = c6269p2;
                }
            } else if (i11 == 7) {
                c6265lM14122v0.f27729j.getClass();
                c6269p = C6269p.f27732b;
            } else {
                if (i11 != 8) {
                    throw new IllegalStateException("invalid FocusDirection");
                }
                c6265lM14122v0.f27730k.getClass();
                c6269p = C6269p.f27732b;
            }
            C6269p c6269p4 = C6269p.f27733c;
            if (!AbstractC6405j.m14274b(c6269p, c6269p4)) {
                C6269p c6269p5 = C6269p.f27732b;
                if (!AbstractC6405j.m14274b(c6269p, c6269p5)) {
                    C10629d c10629d = c6269p.f27734a;
                    if (c6269p == c6269p5) {
                        throw new IllegalStateException("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
                    }
                    if (c6269p == c6269p4) {
                        throw new IllegalStateException("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
                    }
                    if (!c10629d.m19940m()) {
                        throw new IllegalStateException("\n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n");
                    }
                    int i15 = c10629d.f42457c;
                    if (i15 > 0) {
                        Object[] objArr = c10629d.f42455a;
                        int i16 = 0;
                        boolean z11 = false;
                        do {
                            AbstractC4518k abstractC4518k = ((AbstractC4518k) ((InterfaceC6270q) objArr[i16])).f22174a;
                            if (!abstractC4518k.f22173Y) {
                                throw new IllegalStateException("visitChildren called on an unattached node");
                            }
                            C10629d c10629d2 = new C10629d(new AbstractC4518k[16]);
                            AbstractC4518k abstractC4518k2 = abstractC4518k.f22179f;
                            if (abstractC4518k2 == null) {
                                AbstractC1426f.m3117b(c10629d2, abstractC4518k);
                            } else {
                                c10629d2.m19930b(abstractC4518k2);
                            }
                            while (c10629d2.m19940m()) {
                                AbstractC4518k abstractC4518kM3121f = (AbstractC4518k) c10629d2.m19942o(c10629d2.f42457c - 1);
                                if ((abstractC4518kM3121f.f22177d & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) == 0) {
                                    AbstractC1426f.m3117b(c10629d2, abstractC4518kM3121f);
                                } else {
                                    while (abstractC4518kM3121f != null) {
                                        if ((abstractC4518kM3121f.f22176c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
                                            C10629d c10629d3 = null;
                                            while (abstractC4518kM3121f != null) {
                                                if (abstractC4518kM3121f instanceof C6274u) {
                                                    C6274u c6274u3 = (C6274u) abstractC4518kM3121f;
                                                    if (c6274u3.m14122v0().f27720a ? ((Boolean) function1.invoke(c6274u3)).booleanValue() : AbstractC6258e.m14098i(c6274u3, 7, function1)) {
                                                        z11 = true;
                                                        break;
                                                    }
                                                } else if (((abstractC4518kM3121f.f22176c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) && (abstractC4518kM3121f instanceof AbstractC1450n)) {
                                                    int i17 = 0;
                                                    for (AbstractC4518k abstractC4518k3 = ((AbstractC1450n) abstractC4518kM3121f).f5839V1; abstractC4518k3 != null; abstractC4518k3 = abstractC4518k3.f22179f) {
                                                        if ((abstractC4518k3.f22176c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
                                                            i17++;
                                                            if (i17 == 1) {
                                                                abstractC4518kM3121f = abstractC4518k3;
                                                            } else {
                                                                if (c10629d3 == null) {
                                                                    c10629d3 = new C10629d(new AbstractC4518k[16]);
                                                                }
                                                                if (abstractC4518kM3121f != null) {
                                                                    c10629d3.m19930b(abstractC4518kM3121f);
                                                                    abstractC4518kM3121f = null;
                                                                }
                                                                c10629d3.m19930b(abstractC4518k3);
                                                            }
                                                        }
                                                    }
                                                    if (i17 == 1) {
                                                    }
                                                }
                                                abstractC4518kM3121f = AbstractC1426f.m3121f(c10629d3);
                                            }
                                            break;
                                        }
                                        abstractC4518kM3121f = abstractC4518kM3121f.f22179f;
                                    }
                                }
                            }
                            i16++;
                        } while (i16 < i15);
                        z9 = z11;
                    } else {
                        z9 = false;
                    }
                    return Boolean.valueOf(z9);
                }
            }
            return null;
        }
        c6274uM14096g = null;
        EnumC10649j enumC10649j2 = (EnumC10649j) c3778o.get();
        C1265a c1265a = new C1265a(c6274uM14096g, this, function1);
        if (i11 == 1 || i11 == 2) {
            if (i11 == 1) {
                zM14090a = AbstractC6258e.m14100k(c6274u, c1265a);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("This function should only be used for 1-D focus search");
                }
                zM14090a = AbstractC6258e.m14090a(c6274u, c1265a);
            }
            return Boolean.valueOf(zM14090a);
        }
        if (i11 == 3 || i11 == 4 || i11 == 5 || i11 == 6) {
            return AbstractC6258e.m14089K(i11, c1265a, c6274u, c6519d);
        }
        if (i11 == 7) {
            int i18 = AbstractC6277x.f27744a[enumC10649j2.ordinal()];
            if (i18 != 1) {
                if (i18 != 2) {
                    throw new C0436e0(7);
                }
                i12 = 3;
            }
            C6274u c6274uM14096g2 = AbstractC6258e.m14096g(c6274u);
            if (c6274uM14096g2 != null) {
                return AbstractC6258e.m14089K(i12, c1265a, c6274uM14096g2, c6519d);
            }
            return null;
        }
        if (i11 != 8) {
            throw new IllegalStateException(("Focus search invoked with invalid FocusDirection " + ((Object) C6255b.m14078a(i11))).toString());
        }
        C6274u c6274uM14096g3 = AbstractC6258e.m14096g(c6274u);
        if (c6274uM14096g3 != null) {
            AbstractC4518k abstractC4518k4 = c6274uM14096g3.f22174a;
            if (!abstractC4518k4.f22173Y) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            AbstractC4518k abstractC4518k5 = abstractC4518k4.f22178e;
            C1433h0 c1433h0M3137v = AbstractC1426f.m3137v(c6274uM14096g3);
            loop5: while (c1433h0M3137v != null) {
                if ((((AbstractC4518k) c1433h0M3137v.f5763p2.f389f).f22177d & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
                    while (abstractC4518k5 != null) {
                        if ((abstractC4518k5.f22176c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
                            AbstractC4518k abstractC4518kM3121f2 = abstractC4518k5;
                            C10629d c10629d4 = null;
                            while (abstractC4518kM3121f2 != null) {
                                if (abstractC4518kM3121f2 instanceof C6274u) {
                                    C6274u c6274u4 = (C6274u) abstractC4518kM3121f2;
                                    if (c6274u4.m14122v0().f27720a) {
                                        c6274u2 = c6274u4;
                                        break loop5;
                                    }
                                } else if ((abstractC4518kM3121f2.f22176c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0 && (abstractC4518kM3121f2 instanceof AbstractC1450n)) {
                                    int i19 = 0;
                                    for (AbstractC4518k abstractC4518k6 = ((AbstractC1450n) abstractC4518kM3121f2).f5839V1; abstractC4518k6 != null; abstractC4518k6 = abstractC4518k6.f22179f) {
                                        if ((abstractC4518k6.f22176c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
                                            i19++;
                                            if (i19 == 1) {
                                                abstractC4518kM3121f2 = abstractC4518k6;
                                            } else {
                                                if (c10629d4 == null) {
                                                    c10629d4 = new C10629d(new AbstractC4518k[16]);
                                                }
                                                if (abstractC4518kM3121f2 != null) {
                                                    c10629d4.m19930b(abstractC4518kM3121f2);
                                                    abstractC4518kM3121f2 = null;
                                                }
                                                c10629d4.m19930b(abstractC4518k6);
                                            }
                                        }
                                    }
                                    if (i19 != 1) {
                                        abstractC4518kM3121f2 = AbstractC1426f.m3121f(c10629d4);
                                    }
                                }
                                abstractC4518kM3121f2 = AbstractC1426f.m3121f(c10629d4);
                            }
                        }
                        abstractC4518k5 = abstractC4518k5.f22178e;
                    }
                }
                c1433h0M3137v = c1433h0M3137v.m3184t();
                abstractC4518k5 = (c1433h0M3137v == null || (c0138j0 = c1433h0M3137v.f5763p2) == null) ? null : (C1488z1) c0138j0.f388e;
            }
        }
        C6274u c6274u5 = c6274u2;
        return Boolean.valueOf((c6274u5 == null || c6274u5.equals(c6274u)) ? false : ((Boolean) c1265a.invoke(c6274u5)).booleanValue());
    }
}
