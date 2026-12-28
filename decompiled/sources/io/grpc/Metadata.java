package io.grpc;

import cc.C1623e;
import com.samsung.android.ocr.AbstractC2834b;
import dz.AbstractC4088k;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.logging.Logger;
import p004a3.AbstractC0073a;
import p403qr.AbstractC8608a1;
import p403qr.C8633i;
import p403qr.C8676w0;
import p578y9.AbstractC12580pf;

/* JADX INFO: loaded from: classes2.dex */
public final class Metadata {

    /* JADX INFO: renamed from: c */
    public static final Logger f25844c = Logger.getLogger(Metadata.class.getName());

    /* JADX INFO: renamed from: d */
    public static final C8633i f25845d = new C8633i(8);

    /* JADX INFO: renamed from: e */
    public static final C8633i f25846e = new C8633i(9);

    /* JADX INFO: renamed from: f */
    public static final C1623e f25847f;

    /* JADX INFO: renamed from: a */
    public Object[] f25848a;

    /* JADX INFO: renamed from: b */
    public int f25849b;

    static {
        C1623e c1623eMo3471g = C1623e.f6569d;
        if (c1623eMo3471g.f6573b != null) {
            c1623eMo3471g = c1623eMo3471g.mo3471g(c1623eMo3471g.f6572a, null);
        }
        f25847f = c1623eMo3471g;
    }

    /* JADX INFO: renamed from: a */
    public final void m13224a(AbstractC8608a1 abstractC8608a1) {
        if (m13227d()) {
            return;
        }
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int i13 = this.f25849b;
            if (i11 >= i13) {
                Arrays.fill(this.f25848a, i12 * 2, i13 * 2, (Object) null);
                this.f25849b = i12;
                return;
            }
            if (!Arrays.equals(abstractC8608a1.f36300b, m13230g(i11))) {
                byte[] bArrM13230g = m13230g(i11);
                Object[] objArr = this.f25848a;
                int i14 = i12 * 2;
                objArr[i14] = bArrM13230g;
                Object obj = objArr[(i11 * 2) + 1];
                if (objArr instanceof byte[][]) {
                    m13225b(objArr.length);
                }
                this.f25848a[i14 + 1] = obj;
                i12++;
            }
            i11++;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m13225b(int i11) {
        Object[] objArr = new Object[i11];
        if (!m13227d()) {
            System.arraycopy(this.f25848a, 0, objArr, 0, this.f25849b * 2);
        }
        this.f25848a = objArr;
    }

    /* JADX INFO: renamed from: c */
    public final Object m13226c(AbstractC8608a1 abstractC8608a1) {
        for (int i11 = this.f25849b - 1; i11 >= 0; i11--) {
            if (Arrays.equals(abstractC8608a1.f36300b, m13230g(i11))) {
                Object obj = this.f25848a[(i11 * 2) + 1];
                if (obj instanceof byte[]) {
                    return abstractC8608a1.mo17681a((byte[]) obj);
                }
                throw AbstractC0073a.m154f(obj);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m13227d() {
        return this.f25849b == 0;
    }

    /* JADX INFO: renamed from: e */
    public final Set m13228e() {
        if (m13227d()) {
            return Collections.EMPTY_SET;
        }
        HashSet hashSet = new HashSet(AbstractC4088k.m11529a(this.f25849b));
        for (int i11 = 0; i11 < this.f25849b; i11++) {
            hashSet.add(new String(m13230g(i11), 0));
        }
        return Collections.unmodifiableSet(hashSet);
    }

    /* JADX INFO: renamed from: f */
    public final void m13229f(Metadata metadata) {
        if (metadata.m13227d()) {
            return;
        }
        Object[] objArr = this.f25848a;
        int length = (objArr != null ? objArr.length : 0) - (this.f25849b * 2);
        if (m13227d() || length < metadata.f25849b * 2) {
            m13225b((metadata.f25849b * 2) + (this.f25849b * 2));
        }
        System.arraycopy(metadata.f25848a, 0, this.f25848a, this.f25849b * 2, metadata.f25849b * 2);
        this.f25849b += metadata.f25849b;
    }

    /* JADX INFO: renamed from: g */
    public final byte[] m13230g(int i11) {
        return (byte[]) this.f25848a[i11 * 2];
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0019  */
    /* JADX INFO: renamed from: h */
    public final void m13231h(AbstractC8608a1 abstractC8608a1, Object obj) {
        AbstractC12580pf.m22112i(abstractC8608a1, "key");
        AbstractC12580pf.m22112i(obj, "value");
        int i11 = this.f25849b;
        int i12 = i11 * 2;
        if (i12 == 0) {
            m13225b(Math.max(i11 * 4, 8));
        } else {
            Object[] objArr = this.f25848a;
            if (i12 == (objArr != null ? objArr.length : 0)) {
                m13225b(Math.max(i11 * 4, 8));
            }
        }
        int i13 = this.f25849b;
        this.f25848a[i13 * 2] = abstractC8608a1.f36300b;
        this.f25848a[(i13 * 2) + 1] = abstractC8608a1.mo17682b(obj);
        this.f25849b++;
    }

    /* JADX INFO: renamed from: i */
    public final void m13232i(C8676w0 c8676w0) {
        if (m13227d()) {
            return;
        }
        int i11 = 0;
        int i12 = 0;
        ArrayList arrayList = null;
        while (true) {
            int i13 = this.f25849b;
            if (i11 >= i13) {
                Arrays.fill(this.f25848a, i12 * 2, i13 * 2, (Object) null);
                this.f25849b = i12;
                return;
            }
            if (Arrays.equals(c8676w0.f36300b, m13230g(i11))) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                Object obj = this.f25848a[(i11 * 2) + 1];
                if (!(obj instanceof byte[])) {
                    throw AbstractC0073a.m154f(obj);
                }
                arrayList.add(c8676w0.mo17681a((byte[]) obj));
            } else {
                byte[] bArrM13230g = m13230g(i11);
                Object[] objArr = this.f25848a;
                int i14 = i12 * 2;
                objArr[i14] = bArrM13230g;
                Object obj2 = objArr[(i11 * 2) + 1];
                if (objArr instanceof byte[][]) {
                    m13225b(objArr.length);
                }
                this.f25848a[i14 + 1] = obj2;
                i12++;
            }
            i11++;
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Metadata(");
        for (int i11 = 0; i11 < this.f25849b; i11++) {
            if (i11 != 0) {
                sb2.append(',');
            }
            byte[] bArrM13230g = m13230g(i11);
            Charset charset = StandardCharsets.US_ASCII;
            String str = new String(bArrM13230g, charset);
            sb2.append(str);
            sb2.append('=');
            if (str.endsWith("-bin")) {
                Object obj = this.f25848a[(i11 * 2) + 1];
                if (!(obj instanceof byte[])) {
                    AbstractC2834b.m8509z(obj);
                    throw null;
                }
                sb2.append(f25847f.m3473c((byte[]) obj));
            } else {
                Object obj2 = this.f25848a[(i11 * 2) + 1];
                if (!(obj2 instanceof byte[])) {
                    AbstractC2834b.m8509z(obj2);
                    throw null;
                }
                sb2.append(new String((byte[]) obj2, charset));
            }
        }
        sb2.append(')');
        return sb2.toString();
    }
}
