package p529wr;

import com.google.protobuf.AbstractC1777c;
import com.google.protobuf.AbstractC1957r;
import com.google.protobuf.C1760a7;
import com.google.protobuf.C1945q;
import com.google.protobuf.InterfaceC1870j8;
import com.google.protobuf.InterfaceC2026w8;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import p403qr.C8668t1;
import p403qr.InterfaceC8620d1;
import p403qr.InterfaceC8637j0;
import p578y9.AbstractC12580pf;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: wr.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C11461b implements InterfaceC8620d1 {

    /* JADX INFO: renamed from: d */
    public static final ThreadLocal f44390d = new ThreadLocal();

    /* JADX INFO: renamed from: a */
    public final InterfaceC2026w8 f44391a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC1870j8 f44392b;

    /* JADX INFO: renamed from: c */
    public final int f44393c;

    public C11461b(AbstractC1777c abstractC1777c) {
        AbstractC12580pf.m22112i(abstractC1777c, "defaultInstance cannot be null");
        this.f44392b = abstractC1777c;
        this.f44391a = abstractC1777c.mo3887v();
        this.f44393c = -1;
    }

    @Override // p403qr.InterfaceC8620d1
    /* JADX INFO: renamed from: a */
    public final Object mo12325a(InputStream inputStream) {
        AbstractC1957r c1945q;
        byte[] bArr;
        if ((inputStream instanceof C11460a) && ((C11460a) inputStream).f44388b == this.f44391a) {
            try {
                InterfaceC1870j8 interfaceC1870j8 = ((C11460a) inputStream).f44387a;
                if (interfaceC1870j8 != null) {
                    return interfaceC1870j8;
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
                        return this.f44392b;
                    }
                    c1945q = null;
                } else {
                    ThreadLocal threadLocal = f44390d;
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
                    c1945q = AbstractC1957r.m4544h(bArr, 0, iAvailable, false);
                }
            } else {
                c1945q = null;
            }
            if (c1945q == null) {
                c1945q = new C1945q(inputStream);
            }
            int i13 = this.f44393c;
            if (i13 >= 0) {
                if (i13 < 0) {
                    throw new IllegalArgumentException(AbstractC8471a.m17545f(i13, "Recursion limit cannot be negative: "));
                }
                c1945q.f8022b = i13;
            }
            try {
                InterfaceC1870j8 interfaceC1870j8Mo3896b = this.f44391a.mo3896b(c1945q, AbstractC11462c.f44394a);
                c1945q.mo4368a(0);
                return interfaceC1870j8Mo3896b;
            } catch (C1760a7 e2) {
                throw C8668t1.f36456l.m17841h("Invalid protobuf byte sequence").m17840g(e2).m17837a();
            }
        } catch (IOException e11) {
            throw new RuntimeException(e11);
        }
    }

    @Override // p403qr.InterfaceC8620d1
    /* JADX INFO: renamed from: b */
    public final InputStream mo12326b(Object obj) {
        return new C11460a((InterfaceC1870j8) obj, this.f44391a);
    }
}
