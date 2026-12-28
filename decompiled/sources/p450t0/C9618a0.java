package p450t0;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6406k;
import p024b1.C0973c;
import p080d1.AbstractC3690a0;
import p080d1.AbstractC3692b0;
import p080d1.AbstractC3702h;
import p080d1.AbstractC3709o;
import p080d1.AbstractC3715u;
import p080d1.C3716v;
import p080d1.InterfaceC3720z;
import p163g0.C4980r0;
import p306m8.C7238b;
import p492v0.C10629d;
import p600z.C12954u;

/* JADX INFO: renamed from: t0.a0 */
/* JADX INFO: loaded from: classes.dex */
public final class C9618a0 extends AbstractC3690a0 implements InterfaceC9698z1 {

    /* JADX INFO: renamed from: b */
    public final AbstractC6406k f39742b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC9689w1 f39743c;

    /* JADX INFO: renamed from: d */
    public C9696z f39744d = new C9696z();

    /* JADX WARN: Multi-variable type inference failed */
    public C9618a0(Function0 function0, C9664o0 c9664o0) {
        this.f39742b = (AbstractC6406k) function0;
        this.f39743c = c9664o0;
    }

    /* JADX INFO: renamed from: d */
    public final C9696z m18737d(C9696z c9696z, AbstractC3702h abstractC3702h, boolean z9, Function0 function0) throws Throwable {
        InterfaceC9689w1 interfaceC9689w1;
        boolean z11;
        boolean z12;
        int i11;
        C9696z c9696z2 = c9696z;
        boolean z13 = true;
        if (!c9696z2.m18969c(this, abstractC3702h)) {
            C12954u c12954u = new C12954u();
            C7238b c7238b = AbstractC9692x1.f40011a;
            C0973c c0973c = (C0973c) c7238b.m15563p();
            if (c0973c == null) {
                c0973c = new C0973c();
                c7238b.m15546G(c0973c);
            }
            int i12 = c0973c.f4101a;
            C10629d c10629dM18783x = C9629d.m18783x();
            int i13 = c10629dM18783x.f42457c;
            if (i13 > 0) {
                Object[] objArr = c10629dM18783x.f42455a;
                int i14 = 0;
                do {
                    ((C3716v) objArr[i14]).m10997b();
                    i14++;
                } while (i14 < i13);
            }
            try {
                c0973c.f4101a = i12 + 1;
                Object objM10993e = AbstractC3715u.m10993e(new C4980r0(this, c0973c, c12954u, i12), function0);
                c0973c.f4101a = i12;
                int i15 = c10629dM18783x.f42457c;
                if (i15 > 0) {
                    Object[] objArr2 = c10629dM18783x.f42455a;
                    int i16 = 0;
                    do {
                        ((C3716v) objArr2[i16]).m10996a();
                        i16++;
                    } while (i16 < i15);
                }
                Object obj = AbstractC3709o.f19855b;
                synchronized (obj) {
                    try {
                        AbstractC3702h abstractC3702hM10970k = AbstractC3709o.m10970k();
                        Object obj2 = c9696z2.f40023f;
                        if (obj2 == C9696z.f40019h || (interfaceC9689w1 = this.f39743c) == null || !interfaceC9689w1.mo18883a(objM10993e, obj2)) {
                            C9696z c9696z3 = this.f39744d;
                            synchronized (obj) {
                                AbstractC3692b0 abstractC3692b0M10972m = AbstractC3709o.m10972m(c9696z3, this);
                                abstractC3692b0M10972m.mo10918a(c9696z3);
                                abstractC3692b0M10972m.f19796a = abstractC3702hM10970k.mo10943d();
                                c9696z2 = (C9696z) abstractC3692b0M10972m;
                                c9696z2.f40022e = c12954u;
                                c9696z2.f40024g = c9696z2.m18970d(this, abstractC3702hM10970k);
                                c9696z2.f40023f = objM10993e;
                            }
                            return c9696z2;
                        }
                        c9696z2.f40022e = c12954u;
                        c9696z2.f40024g = c9696z2.m18970d(this, abstractC3702hM10970k);
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                C0973c c0973c2 = (C0973c) AbstractC9692x1.f40011a.m15563p();
                if (c0973c2 == null || c0973c2.f4101a != 0) {
                    return c9696z2;
                }
                AbstractC3709o.m10970k().mo10924m();
                synchronized (obj) {
                    AbstractC3702h abstractC3702hM10970k2 = AbstractC3709o.m10970k();
                    c9696z2.f40020c = abstractC3702hM10970k2.mo10943d();
                    c9696z2.f40021d = abstractC3702hM10970k2.mo10931h();
                    return c9696z2;
                }
            } catch (Throwable th3) {
                int i17 = c10629dM18783x.f42457c;
                if (i17 > 0) {
                    Object[] objArr3 = c10629dM18783x.f42455a;
                    int i18 = 0;
                    do {
                        ((C3716v) objArr3[i18]).m10996a();
                        i18++;
                    } while (i18 < i17);
                }
                throw th3;
            }
        }
        if (z9) {
            C10629d c10629dM18783x2 = C9629d.m18783x();
            int i19 = c10629dM18783x2.f42457c;
            if (i19 > 0) {
                Object[] objArr4 = c10629dM18783x2.f42455a;
                int i21 = 0;
                do {
                    ((C3716v) objArr4[i21]).m10997b();
                    i21++;
                } while (i21 < i19);
            }
            try {
                C12954u c12954u2 = c9696z2.f40022e;
                C7238b c7238b2 = AbstractC9692x1.f40011a;
                C0973c c0973c3 = (C0973c) c7238b2.m15563p();
                if (c0973c3 == null) {
                    c0973c3 = new C0973c();
                    c7238b2.m15546G(c0973c3);
                }
                int i22 = c0973c3.f4101a;
                Object[] objArr5 = c12954u2.f47908b;
                int[] iArr = c12954u2.f47909c;
                long[] jArr = c12954u2.f47907a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i23 = 0;
                    while (true) {
                        long j11 = jArr[i23];
                        if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i24 = 8;
                            int i25 = 8 - ((~(i23 - length)) >>> 31);
                            int i26 = 0;
                            while (i26 < i25) {
                                if ((j11 & 255) < 128) {
                                    int i27 = (i23 << 3) + i26;
                                    z12 = z13;
                                    try {
                                        InterfaceC3720z interfaceC3720z = (InterfaceC3720z) objArr5[i27];
                                        i11 = i24;
                                        c0973c3.f4101a = i22 + iArr[i27];
                                        Function1 function1Mo10929f = abstractC3702h.mo10929f();
                                        if (function1Mo10929f != null) {
                                            function1Mo10929f.invoke(interfaceC3720z);
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                        int i28 = c10629dM18783x2.f42457c;
                                        if (i28 > 0) {
                                            Object[] objArr6 = c10629dM18783x2.f42455a;
                                            int i29 = 0;
                                            do {
                                                ((C3716v) objArr6[i29]).m10996a();
                                                i29++;
                                            } while (i29 < i28);
                                        }
                                        throw th;
                                    }
                                } else {
                                    z12 = z13;
                                    i11 = i24;
                                }
                                j11 >>= i11;
                                i26++;
                                i24 = i11;
                                z13 = z12;
                            }
                            z11 = z13;
                            if (i25 != i24) {
                                break;
                            }
                        } else {
                            z11 = z13;
                        }
                        if (i23 == length) {
                            break;
                        }
                        i23++;
                        z13 = z11;
                    }
                }
                c0973c3.f4101a = i22;
                int i31 = c10629dM18783x2.f42457c;
                if (i31 > 0) {
                    Object[] objArr7 = c10629dM18783x2.f42455a;
                    int i32 = 0;
                    do {
                        ((C3716v) objArr7[i32]).m10996a();
                        i32++;
                    } while (i32 < i31);
                }
            } catch (Throwable th5) {
                th = th5;
            }
        }
        return c9696z2;
    }

    @Override // p080d1.InterfaceC3720z
    /* JADX INFO: renamed from: e */
    public final AbstractC3692b0 mo10984e() {
        return this.f39744d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.k] */
    /* JADX INFO: renamed from: g */
    public final C9696z m18738g() {
        AbstractC3702h abstractC3702hM10970k = AbstractC3709o.m10970k();
        return m18737d((C9696z) AbstractC3709o.m10969j(this.f39744d, abstractC3702hM10970k), abstractC3702hM10970k, false, this.f39742b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.k] */
    @Override // p450t0.InterfaceC9698z1
    public final Object getValue() {
        Function1 function1Mo10929f = AbstractC3709o.m10970k().mo10929f();
        if (function1Mo10929f != null) {
            function1Mo10929f.invoke(this);
        }
        AbstractC3702h abstractC3702hM10970k = AbstractC3709o.m10970k();
        return m18737d((C9696z) AbstractC3709o.m10969j(this.f39744d, abstractC3702hM10970k), abstractC3702hM10970k, true, this.f39742b).f40023f;
    }

    @Override // p080d1.InterfaceC3720z
    /* JADX INFO: renamed from: h */
    public final void mo10985h(AbstractC3692b0 abstractC3692b0) {
        AbstractC6405j.m14276d(abstractC3692b0, "null cannot be cast to non-null type androidx.compose.runtime.DerivedSnapshotState.ResultRecord<T of androidx.compose.runtime.DerivedSnapshotState>");
        this.f39744d = (C9696z) abstractC3692b0;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DerivedState(value=");
        C9696z c9696z = (C9696z) AbstractC3709o.m10968i(this.f39744d);
        sb2.append(c9696z.m18969c(this, AbstractC3709o.m10970k()) ? String.valueOf(c9696z.f40023f) : "<Not calculated>");
        sb2.append(")@");
        sb2.append(hashCode());
        return sb2.toString();
    }
}
