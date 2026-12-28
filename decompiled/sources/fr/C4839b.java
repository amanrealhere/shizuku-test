package fr;

import com.sec.spac.shaded.google.protobuf.AbstractC3426a;
import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.AbstractC3474m;
import com.sec.spac.shaded.google.protobuf.C3447f0;
import com.sec.spac.shaded.google.protobuf.C3466k;
import com.sec.spac.shaded.google.protobuf.C3499s0;
import com.sec.spac.shaded.google.protobuf.EnumC3451g0;
import com.sec.spac.shaded.google.protobuf.EnumC3470l;
import com.sec.spac.shaded.google.protobuf.InterfaceC3456h1;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import p403qr.C8668t1;
import p403qr.InterfaceC8620d1;
import p403qr.InterfaceC8637j0;
import p578y9.AbstractC12580pf;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: fr.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C4839b implements InterfaceC8620d1 {

    /* JADX INFO: renamed from: d */
    public static final ThreadLocal f23194d = new ThreadLocal();

    /* JADX INFO: renamed from: a */
    public final InterfaceC3456h1 f23195a;

    /* JADX INFO: renamed from: b */
    public final AbstractC3426a f23196b;

    /* JADX INFO: renamed from: c */
    public final int f23197c;

    public C4839b(AbstractC3426a abstractC3426a) {
        AbstractC12580pf.m22112i(abstractC3426a, "defaultInstance cannot be null");
        this.f23196b = abstractC3426a;
        this.f23195a = (InterfaceC3456h1) ((AbstractC3455h0) abstractC3426a).mo2151g(EnumC3451g0.GET_PARSER);
        this.f23197c = -1;
    }

    @Override // p403qr.InterfaceC8620d1
    /* JADX INFO: renamed from: a */
    public final Object mo12325a(InputStream inputStream) {
        AbstractC3474m c3466k;
        byte[] bArr;
        if ((inputStream instanceof C4838a) && ((C4838a) inputStream).f23192b == this.f23195a) {
            try {
                AbstractC3426a abstractC3426a = ((C4838a) inputStream).f23191a;
                if (abstractC3426a != null) {
                    return abstractC3426a;
                }
                throw new IllegalStateException("message not available");
            } catch (IllegalStateException unused) {
            }
        }
        try {
            if (inputStream instanceof InterfaceC8637j0) {
                int iAvailable = inputStream.available();
                if (iAvailable <= 0 || iAvailable > 4194304) {
                    if (iAvailable == 0) {
                        return this.f23196b;
                    }
                    c3466k = null;
                } else {
                    ThreadLocal threadLocal = f23194d;
                    Reference reference = (Reference) threadLocal.get();
                    if (reference == null || (bArr = (byte[]) reference.get()) == null || bArr.length < iAvailable) {
                        bArr = new byte[iAvailable];
                        threadLocal.set(new WeakReference(bArr));
                    }
                    int i11 = iAvailable;
                    while (i11 > 0) {
                        int i12 = inputStream.read(bArr, iAvailable - i11, i11);
                        if (i12 == -1) {
                            break;
                        }
                        i11 -= i12;
                    }
                    if (i11 != 0) {
                        throw new RuntimeException("size inaccurate: " + iAvailable + " != " + (iAvailable - i11));
                    }
                    c3466k = AbstractC3474m.m10642f(bArr, 0, iAvailable, false);
                }
            } else {
                c3466k = null;
            }
            if (c3466k == null) {
                EnumC3470l enumC3470l = AbstractC3474m.f19242e;
                c3466k = new C3466k(inputStream);
            }
            int i13 = this.f23197c;
            if (i13 >= 0) {
                if (i13 < 0) {
                    throw new IllegalArgumentException(AbstractC8471a.m17545f(i13, "Recursion limit cannot be negative: "));
                }
                c3466k.f19245c = i13;
            }
            try {
                AbstractC3455h0 abstractC3455h0M10572o = AbstractC3455h0.m10572o(((C3447f0) this.f23195a).f19198a, c3466k, AbstractC4840c.f23198a);
                C3447f0.m10531a(abstractC3455h0M10572o);
                c3466k.mo10600a(0);
                return abstractC3455h0M10572o;
            } catch (C3499s0 e2) {
                throw C8668t1.f36456l.m17841h("Invalid protobuf byte sequence").m17840g(e2).m17837a();
            }
        } catch (IOException e11) {
            throw new RuntimeException(e11);
        }
    }

    @Override // p403qr.InterfaceC8620d1
    /* JADX INFO: renamed from: b */
    public final InputStream mo12326b(Object obj) {
        return new C4838a((AbstractC3426a) obj, this.f23195a);
    }
}
