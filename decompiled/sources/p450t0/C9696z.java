package p450t0;

import kotlin.jvm.internal.AbstractC6405j;
import p080d1.AbstractC3692b0;
import p080d1.AbstractC3702h;
import p080d1.AbstractC3709o;
import p080d1.C3716v;
import p080d1.InterfaceC3720z;
import p492v0.C10629d;
import p600z.AbstractC12930b0;
import p600z.C12954u;

/* JADX INFO: renamed from: t0.z */
/* JADX INFO: loaded from: classes.dex */
public final class C9696z extends AbstractC3692b0 {

    /* JADX INFO: renamed from: h */
    public static final Object f40019h = new Object();

    /* JADX INFO: renamed from: c */
    public int f40020c;

    /* JADX INFO: renamed from: d */
    public int f40021d;

    /* JADX INFO: renamed from: e */
    public C12954u f40022e;

    /* JADX INFO: renamed from: f */
    public Object f40023f;

    /* JADX INFO: renamed from: g */
    public int f40024g;

    public C9696z() {
        C12954u c12954u = AbstractC12930b0.f47841a;
        AbstractC6405j.m14276d(c12954u, "null cannot be cast to non-null type androidx.collection.ObjectIntMap<K of androidx.collection.ObjectIntMapKt.emptyObjectIntMap>");
        this.f40022e = c12954u;
        this.f40023f = f40019h;
    }

    @Override // p080d1.AbstractC3692b0
    /* JADX INFO: renamed from: a */
    public final void mo10918a(AbstractC3692b0 abstractC3692b0) {
        AbstractC6405j.m14276d(abstractC3692b0, "null cannot be cast to non-null type androidx.compose.runtime.DerivedSnapshotState.ResultRecord<T of androidx.compose.runtime.DerivedSnapshotState.ResultRecord>");
        C9696z c9696z = (C9696z) abstractC3692b0;
        this.f40022e = c9696z.f40022e;
        this.f40023f = c9696z.f40023f;
        this.f40024g = c9696z.f40024g;
    }

    @Override // p080d1.AbstractC3692b0
    /* JADX INFO: renamed from: b */
    public final AbstractC3692b0 mo10919b() {
        return new C9696z();
    }

    /* JADX INFO: renamed from: c */
    public final boolean m18969c(C9618a0 c9618a0, AbstractC3702h abstractC3702h) {
        boolean z9;
        boolean z11;
        Object obj = AbstractC3709o.f19855b;
        synchronized (obj) {
            z9 = true;
            z11 = (this.f40020c == abstractC3702h.mo10943d() && this.f40021d == abstractC3702h.mo10931h()) ? false : true;
        }
        if (this.f40023f == f40019h || (z11 && this.f40024g != m18970d(c9618a0, abstractC3702h))) {
            z9 = false;
        }
        if (!z9 || !z11) {
            return z9;
        }
        synchronized (obj) {
            this.f40020c = abstractC3702h.mo10943d();
            this.f40021d = abstractC3702h.mo10931h();
        }
        return z9;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00d4  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v7, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.k] */
    /* JADX INFO: renamed from: d */
    public final int m18970d(C9618a0 c9618a0, AbstractC3702h abstractC3702h) throws Throwable {
        C12954u c12954u;
        int iIdentityHashCode;
        int i11;
        Object[] objArr;
        int i12;
        int i13;
        int i14;
        int i15;
        AbstractC3692b0 abstractC3692b0M10969j;
        synchronized (AbstractC3709o.f19855b) {
            c12954u = this.f40022e;
        }
        int i16 = 7;
        if (c12954u.f47911e == 0) {
            return 7;
        }
        C10629d c10629dM18783x = C9629d.m18783x();
        int i17 = c10629dM18783x.f42457c;
        int i18 = 1;
        int i19 = 0;
        if (i17 > 0) {
            Object[] objArr2 = c10629dM18783x.f42455a;
            int i21 = 0;
            do {
                ((C3716v) objArr2[i21]).m10997b();
                i21++;
            } while (i21 < i17);
        }
        try {
            Object[] objArr3 = c12954u.f47908b;
            int[] iArr = c12954u.f47909c;
            long[] jArr = c12954u.f47907a;
            int length = jArr.length - 2;
            if (length >= 0) {
                iIdentityHashCode = 7;
                int i22 = 0;
                while (true) {
                    long j11 = jArr[i22];
                    if ((((~j11) << i16) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i23 = 8;
                        int i24 = 8 - ((~(i22 - length)) >>> 31);
                        int i25 = 0;
                        while (i25 < i24) {
                            if ((j11 & 255) < 128) {
                                int i26 = (i22 << 3) + i25;
                                i14 = i16;
                                i15 = i23;
                                InterfaceC3720z interfaceC3720z = (InterfaceC3720z) objArr3[i26];
                                if (iArr[i26] != i18) {
                                    i18 = i18;
                                } else {
                                    if (interfaceC3720z instanceof C9618a0) {
                                        C9618a0 c9618a1 = (C9618a0) interfaceC3720z;
                                        try {
                                            abstractC3692b0M10969j = c9618a1.m18737d((C9696z) AbstractC3709o.m10969j(c9618a1.f39744d, abstractC3702h), abstractC3702h, false, c9618a1.f39742b);
                                        } catch (Throwable th2) {
                                            th = th2;
                                            int i27 = c10629dM18783x.f42457c;
                                            if (i27 > 0) {
                                                Object[] objArr4 = c10629dM18783x.f42455a;
                                                do {
                                                    ((C3716v) objArr4[i19]).m10996a();
                                                    i19++;
                                                } while (i19 < i27);
                                            }
                                            throw th;
                                        }
                                    } else {
                                        abstractC3692b0M10969j = AbstractC3709o.m10969j(interfaceC3720z.mo10984e(), abstractC3702h);
                                    }
                                    iIdentityHashCode = (((iIdentityHashCode * 31) + System.identityHashCode(abstractC3692b0M10969j)) * 31) + abstractC3692b0M10969j.f19796a;
                                }
                            } else {
                                i14 = i16;
                                i18 = i18;
                                i15 = i23;
                            }
                            j11 >>= i15;
                            i25++;
                            i16 = i14;
                            i23 = i15;
                            i18 = i18;
                        }
                        i12 = i16;
                        i13 = i18;
                        if (i24 != i23) {
                            break;
                        }
                    } else {
                        i12 = i16;
                        i13 = i18;
                    }
                    if (i22 != length) {
                        i22++;
                        i16 = i12;
                        i18 = i13;
                    } else {
                        i16 = iIdentityHashCode;
                    }
                }
                i11 = c10629dM18783x.f42457c;
                if (i11 > 0) {
                    objArr = c10629dM18783x.f42455a;
                    do {
                        ((C3716v) objArr[i19]).m10996a();
                        i19++;
                    } while (i19 < i11);
                }
                return iIdentityHashCode;
            }
            iIdentityHashCode = i16;
            i11 = c10629dM18783x.f42457c;
            if (i11 > 0) {
                objArr = c10629dM18783x.f42455a;
                do {
                    ((C3716v) objArr[i19]).m10996a();
                    i19++;
                } while (i19 < i11);
            }
            return iIdentityHashCode;
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
