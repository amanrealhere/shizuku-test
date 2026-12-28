package p595ys;

import androidx.datastore.preferences.protobuf.C0374l;
import java.util.Iterator;
import java.util.List;
import mu.AbstractC7333p;
import q00.AbstractC8471a;
import ws.C11477h;

/* JADX INFO: renamed from: ys.k */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC12886k {

    /* JADX INFO: renamed from: a */
    public static final List f47649a;

    static {
        EnumC12877b enumC12877b = EnumC12877b.SHA384;
        EnumC12885j enumC12885j = EnumC12885j.ECDSA;
        C11477h c11477h = C11477h.f44446b;
        C12878c c12878c = new C12878c(enumC12877b, enumC12885j, C11477h.f44446b);
        EnumC12877b enumC12877b2 = EnumC12877b.SHA256;
        C12878c c12878c2 = new C12878c(enumC12877b2, enumC12885j, C11477h.f44447c);
        EnumC12877b enumC12877b3 = EnumC12877b.SHA512;
        EnumC12885j enumC12885j2 = EnumC12885j.RSA;
        f47649a = AbstractC7333p.m15780j(c12878c, c12878c2, new C12878c(enumC12877b3, enumC12885j2, C11477h.f44448d), new C12878c(enumC12877b, enumC12885j2, C11477h.f44449e), new C12878c(enumC12877b2, enumC12885j2, C11477h.f44450f), new C12878c(EnumC12877b.SHA1, enumC12885j2, C11477h.f44451g));
    }

    /* JADX WARN: Code duplicated, block: B:31:0x006a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x006b  */
    /* JADX INFO: renamed from: a */
    public static final C12878c m22375a(byte b9, byte b11) throws C0374l {
        Object next;
        EnumC12877b enumC12877b;
        if (b11 == EnumC12885j.ANON.m22374a()) {
            throw new IllegalStateException("Anonymous signature not allowed.");
        }
        Iterator it = f47649a.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            C12878c c12878c = (C12878c) next;
            if (c12878c.f47643a.m22368a() == b9 && c12878c.f47644b.m22374a() == b11) {
                break;
            }
        }
        C12878c c12878c2 = (C12878c) next;
        if (c12878c2 != null) {
            return c12878c2;
        }
        EnumC12877b.Companion.getClass();
        EnumC12877b[] enumC12877bArrValues = EnumC12877b.values();
        int length = enumC12877bArrValues.length;
        int i11 = 0;
        while (true) {
            if (i11 >= length) {
                enumC12877b = null;
                break;
            }
            enumC12877b = enumC12877bArrValues[i11];
            if (enumC12877b.m22368a() == b9) {
                break;
            }
            i11++;
        }
        if (enumC12877b == null) {
            throw new C0374l(AbstractC8471a.m17545f(b9, "Unknown hash algorithm: "), 0);
        }
        EnumC12885j.Companion.getClass();
        for (EnumC12885j enumC12885j : EnumC12885j.values()) {
            if (enumC12885j.m22374a() == b11) {
                if (enumC12885j == null) {
                    return null;
                }
                return new C12878c(enumC12877b, enumC12885j, null);
            }
        }
        enumC12885j = null;
        if (enumC12885j == null) {
            return null;
        }
        return new C12878c(enumC12877b, enumC12885j, null);
    }
}
