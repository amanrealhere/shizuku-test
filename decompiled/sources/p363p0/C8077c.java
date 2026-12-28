package p363p0;

import a10.C0009b;
import com.samsung.android.ocr.MOCRLang;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import p021ay.AbstractC0878d0;
import p040c0.C1271d;
import p042c2.AbstractC1426f;
import p042c2.C1439j0;
import p115e8.C4206c;
import p134f0.C4462i;
import p134f0.C4464k;
import p274l1.C6518c;
import p274l1.C6521f;
import p299m1.C7064p;
import p305m7.C7224m;
import p306m8.C7238b;
import p333o1.C7763b;
import p333o1.InterfaceC7765d;
import p382q0.C8420n0;
import p522w9.AbstractC11247pd;
import p578y9.AbstractC12667uc;
import p600z.C12957x;

/* JADX INFO: renamed from: p0.c */
/* JADX INFO: loaded from: classes.dex */
public final class C8077c extends AbstractC8090p {

    /* JADX INFO: renamed from: p2 */
    public final C12957x f34158p2;

    public C8077c(C4462i c4462i, boolean z9, float f11, C4206c c4206c, C8420n0 c8420n0) {
        super(c4462i, z9, f11, c4206c, c8420n0);
        this.f34158p2 = new C12957x();
    }

    @Override // p135f1.AbstractC4518k
    /* JADX INFO: renamed from: o0 */
    public final void mo3098o0() {
        this.f34158p2.m22486a();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0056 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:15:0x0058 A[LOOP:0: B:5:0x0012->B:15:0x0058, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:23:0x005b A[EDGE_INSN: B:23:0x005b->B:16:0x005b BREAK  A[LOOP:0: B:5:0x0012->B:15:0x0058], SYNTHETIC] */
    @Override // p363p0.AbstractC8090p
    /* JADX INFO: renamed from: v0 */
    public final void mo17164v0(C4464k c4464k, long j11, float f11) {
        C12957x c12957x = this.f34158p2;
        Object[] objArr = c12957x.f47922b;
        Object[] objArr2 = c12957x.f47923c;
        long[] jArr = c12957x.f47921a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i11 = 0;
            while (true) {
                long j12 = jArr[i11];
                if ((((~j12) << 7) & j12 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i11 != length) {
                        break;
                        break;
                    }
                    i11++;
                } else {
                    int i12 = 8 - ((~(i11 - length)) >>> 31);
                    for (int i13 = 0; i13 < i12; i13++) {
                        if ((255 & j12) < 128) {
                            int i14 = (i11 << 3) + i13;
                            Object obj = objArr[i14];
                            C8084j c8084j = (C8084j) objArr2[i14];
                            c8084j.f34187k.setValue(Boolean.TRUE);
                            c8084j.f34185i.m2418d0(Unit.f28134a);
                        }
                        j12 >>= 8;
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
        }
        boolean z9 = this.f34202V1;
        C8084j c8084j2 = new C8084j(z9 ? new C6518c(c4464k.f21989a) : null, f11, z9);
        c12957x.m22494i(c4464k, c8084j2);
        AbstractC0878d0.m2345C(m11933j0(), null, null, new C7224m(c8084j2, this, c4464k, null, 4), 3);
        AbstractC1426f.m3129n(this);
    }

    @Override // p363p0.AbstractC8090p
    /* JADX INFO: renamed from: w0 */
    public final void mo17165w0(C1439j0 c1439j0) throws Throwable {
        int i11;
        C7763b c7763b;
        Object[] objArr;
        Object[] objArr2;
        int i12;
        int i13;
        int i14;
        long j11;
        C8077c c8077c = this;
        C7763b c7763b2 = c1439j0.f5805a;
        c8077c.f34206j2.invoke();
        float f11 = 0.1f;
        if (0.1f == 0.0f) {
            return;
        }
        C12957x c12957x = c8077c.f34158p2;
        Object[] objArr3 = c12957x.f47922b;
        Object[] objArr4 = c12957x.f47923c;
        long[] jArr = c12957x.f47921a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i15 = 0;
        while (true) {
            long j12 = jArr[i15];
            if ((((~j12) << 7) & j12 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i16 = 8;
                int i17 = 8 - ((~(i15 - length)) >>> 31);
                long j13 = j12;
                int i18 = 0;
                while (i18 < i17) {
                    if ((j13 & 255) < 128) {
                        int i19 = (i15 << 3) + i18;
                        Object obj = objArr3[i19];
                        C8084j c8084j = (C8084j) objArr4[i19];
                        long jM15306b = C7064p.m15306b(c8077c.f34205i2.m11612T(), f11);
                        C1271d c1271d = c8084j.f34184h;
                        if (c8084j.f34180d == null) {
                            long jMo3204c = c7763b2.mo3204c();
                            float f12 = AbstractC8085k.f34188a;
                            c8084j.f34180d = Float.valueOf(Math.max(C6521f.m14539d(jMo3204c), C6521f.m14537b(jMo3204c)) * 0.3f);
                        }
                        if (c8084j.f34177a == null) {
                            c8084j.f34177a = new C6518c(c7763b2.mo3202V());
                        }
                        if (c8084j.f34181e == null) {
                            c8084j.f34181e = new C6518c(AbstractC11247pd.m20526a(C6521f.m14539d(c7763b2.mo3204c()) / 2.0f, C6521f.m14537b(c7763b2.mo3204c()) / 2.0f));
                        }
                        float fFloatValue = (!((Boolean) c8084j.f34187k.getValue()).booleanValue() || ((Boolean) c8084j.f34186j.getValue()).booleanValue()) ? ((Number) c8084j.f34182f.m3001d()).floatValue() : 1.0f;
                        Float f13 = c8084j.f34180d;
                        AbstractC6405j.m14275c(f13);
                        float fM22182b = AbstractC12667uc.m22182b(f13.floatValue(), c8084j.f34178b, ((Number) c8084j.f34183g.m3001d()).floatValue());
                        C6518c c6518c = c8084j.f34177a;
                        AbstractC6405j.m14275c(c6518c);
                        float f14 = fFloatValue;
                        float fM14522d = C6518c.m14522d(c6518c.f28596a);
                        C6518c c6518c2 = c8084j.f34181e;
                        AbstractC6405j.m14275c(c6518c2);
                        i12 = i15;
                        float fM22182b2 = AbstractC12667uc.m22182b(fM14522d, C6518c.m14522d(c6518c2.f28596a), ((Number) c1271d.m3001d()).floatValue());
                        C6518c c6518c3 = c8084j.f34177a;
                        AbstractC6405j.m14275c(c6518c3);
                        float fM14523e = C6518c.m14523e(c6518c3.f28596a);
                        C6518c c6518c4 = c8084j.f34181e;
                        AbstractC6405j.m14275c(c6518c4);
                        i13 = i18;
                        long jM20526a = AbstractC11247pd.m20526a(fM22182b2, AbstractC12667uc.m22182b(fM14523e, C6518c.m14523e(c6518c4.f28596a), ((Number) c1271d.m3001d()).floatValue()));
                        long jM15306b2 = C7064p.m15306b(jM15306b, C7064p.m15308d(jM15306b) * f14);
                        if (c8084j.f34179c) {
                            float fM14539d = C6521f.m14539d(c7763b2.mo3204c());
                            float fM14537b = C6521f.m14537b(c7763b2.mo3204c());
                            C7238b c7238b = c7763b2.f32515b;
                            long jM15570w = c7238b.m15570w();
                            c7238b.m15564q().save();
                            try {
                                ((C7238b) ((C0009b) c7238b.f30697b).f33b).m15564q().mo15254l(0.0f, 0.0f, fM14539d, fM14537b, 1);
                                j11 = jM15570w;
                                i14 = 8;
                                try {
                                    InterfaceC7765d.m16447A(c1439j0, jM15306b2, fM22182b, jM20526a, null, MOCRLang.KANNADA);
                                    c7238b.m15564q().mo15256n();
                                    c7238b.m15550K(j11);
                                } catch (Throwable th2) {
                                    th = th2;
                                    c7238b.m15564q().mo15256n();
                                    c7238b.m15550K(j11);
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                j11 = jM15570w;
                            }
                        } else {
                            i14 = 8;
                            InterfaceC7765d.m16447A(c1439j0, jM15306b2, fM22182b, jM20526a, null, MOCRLang.KANNADA);
                        }
                    } else {
                        i12 = i15;
                        i13 = i18;
                        i14 = i16;
                    }
                    j13 >>= i14;
                    i18 = i13 + 1;
                    i17 = i17;
                    i16 = i14;
                    i15 = i12;
                    objArr3 = objArr3;
                    objArr4 = objArr4;
                    c7763b2 = c7763b2;
                    f11 = 0.1f;
                    c8077c = this;
                }
                i11 = i15;
                c7763b = c7763b2;
                objArr = objArr3;
                objArr2 = objArr4;
                if (i17 != i16) {
                    return;
                }
            } else {
                i11 = i15;
                c7763b = c7763b2;
                objArr = objArr3;
                objArr2 = objArr4;
            }
            if (i11 == length) {
                return;
            }
            i15 = i11 + 1;
            c8077c = this;
            objArr3 = objArr;
            objArr4 = objArr2;
            c7763b2 = c7763b;
            f11 = 0.1f;
        }
    }

    @Override // p363p0.AbstractC8090p
    /* JADX INFO: renamed from: y0 */
    public final void mo17166y0(C4464k c4464k) {
        C8084j c8084j = (C8084j) this.f34158p2.m22490e(c4464k);
        if (c8084j != null) {
            c8084j.f34187k.setValue(Boolean.TRUE);
            c8084j.f34185i.m2418d0(Unit.f28134a);
        }
    }
}
