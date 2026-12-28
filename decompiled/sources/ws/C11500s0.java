package ws;

import androidx.datastore.preferences.protobuf.C0374l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import lt.C6846d;
import mu.AbstractC7337t;
import p474u9.AbstractC10177l0;
import p522w9.AbstractC11116ie;
import p595ys.AbstractC12886k;
import p595ys.C12878c;
import p595ys.C12887l;

/* JADX INFO: renamed from: ws.s0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C11500s0 {

    /* JADX INFO: renamed from: a */
    public final byte[] f44496a;

    /* JADX INFO: renamed from: b */
    public final List f44497b;

    /* JADX INFO: renamed from: c */
    public final C11467c f44498c;

    /* JADX INFO: renamed from: d */
    public final ArrayList f44499d;

    public C11500s0(EnumC11514z0 version, byte[] bArr, byte[] bArr2, short s5, List extensions) throws C0374l {
        Object next;
        AbstractC6405j.m14278f(version, "version");
        AbstractC6405j.m14278f(extensions, "extensions");
        this.f44496a = bArr;
        this.f44497b = extensions;
        Iterator it = AbstractC11463a.f44395a.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((C11467c) next).f44406a != s5);
        C11467c c11467c = (C11467c) next;
        if (c11467c == null) {
            throw new IllegalStateException(("Server cipher suite is not supported: " + ((int) s5)).toString());
        }
        this.f44498c = c11467c;
        ArrayList arrayList = new ArrayList();
        for (C12887l c12887l : this.f44497b) {
            if (AbstractC11498r0.f44495a[c12887l.f47650a.ordinal()] == 1) {
                C6846d c6846d = c12887l.f47651b;
                List list = AbstractC12886k.f47649a;
                AbstractC6405j.m14278f(c6846d, "<this>");
                int iM20413a = AbstractC11116ie.m20413a(c6846d) & 65535;
                ArrayList arrayList2 = new ArrayList();
                while (c6846d.m15046l() > 0) {
                    C12878c c12878cM22375a = AbstractC12886k.m22375a(c6846d.readByte(), c6846d.readByte());
                    if (c12878cM22375a != null) {
                        arrayList2.add(c12878cM22375a);
                    }
                }
                if (((int) c6846d.m15046l()) != iM20413a) {
                    StringBuilder sbM19444j = AbstractC10177l0.m19444j(iM20413a, "Invalid hash and sign packet size: expected ", ", actual ");
                    sbM19444j.append(arrayList2.size());
                    throw new C0374l(sbM19444j.toString(), 0);
                }
                AbstractC7337t.m15788r(arrayList, arrayList2);
            }
        }
        this.f44499d = arrayList;
    }
}
