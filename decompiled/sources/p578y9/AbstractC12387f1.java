package p578y9;

import java.nio.ByteBuffer;
import kotlin.jvm.internal.C6413r;
import mu.AbstractC7329l;
import p257k3.AbstractC6317a;
import p376pp.C8251j;

/* JADX INFO: renamed from: y9.f1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12387f1 {
    /* JADX INFO: renamed from: a */
    public static final int m21907a(ByteBuffer byteBuffer, C6413r c6413r) {
        int i11 = byteBuffer.getShort(c6413r.f28153a) & 65535;
        c6413r.f28153a += 2;
        return i11;
    }

    /* JADX INFO: renamed from: b */
    public static final byte[] m21908b(C6413r c6413r, byte[] bArr, int i11) throws C8251j {
        int i12 = c6413r.f28153a;
        int i13 = i12 + i11;
        if (i13 > bArr.length) {
            throw new C8251j(null, AbstractC6317a.m14167k("quote truncated at ", " (+", ")", c6413r.f28153a, i11));
        }
        byte[] bArrM15697n = AbstractC7329l.m15697n(i12, i13, bArr);
        c6413r.f28153a += i11;
        return bArrM15697n;
    }
}
