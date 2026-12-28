package p403qr;

import io.grpc.Metadata;
import java.nio.charset.StandardCharsets;
import java.util.BitSet;
import java.util.Locale;
import java.util.logging.Level;
import p004a3.AbstractC0073a;
import p578y9.AbstractC12580pf;
import p578y9.AbstractC12598qf;

/* JADX INFO: renamed from: qr.a1 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC8608a1 {

    /* JADX INFO: renamed from: d */
    public static final BitSet f36298d;

    /* JADX INFO: renamed from: a */
    public final String f36299a;

    /* JADX INFO: renamed from: b */
    public final byte[] f36300b;

    /* JADX INFO: renamed from: c */
    public final Object f36301c;

    static {
        BitSet bitSet = new BitSet(127);
        bitSet.set(45);
        bitSet.set(95);
        bitSet.set(46);
        for (char c11 = '0'; c11 <= '9'; c11 = (char) (c11 + 1)) {
            bitSet.set(c11);
        }
        for (char c12 = 'a'; c12 <= 'z'; c12 = (char) (c12 + 1)) {
            bitSet.set(c12);
        }
        f36298d = bitSet;
    }

    public AbstractC8608a1(String str, Object obj, boolean z9) {
        AbstractC12580pf.m22112i(str, "name");
        String lowerCase = str.toLowerCase(Locale.ROOT);
        AbstractC12580pf.m22112i(lowerCase, "name");
        AbstractC12580pf.m22108e(!lowerCase.isEmpty(), "token must have at least 1 tchar");
        if (lowerCase.equals("connection")) {
            Metadata.f25844c.log(Level.WARNING, "Metadata key is 'Connection', which should not be used. That is used by HTTP/1 for connection-specific headers which are not to be forwarded. There is probably an HTTP/1 conversion bug. Simply removing the Connection header is not enough; you should remove all headers it references as well. See RFC 7230 section 6.1", (Throwable) new RuntimeException("exception to show backtrace"));
        }
        for (int i11 = 0; i11 < lowerCase.length(); i11++) {
            char cCharAt = lowerCase.charAt(i11);
            if ((!z9 || cCharAt != ':' || i11 != 0) && !f36298d.get(cCharAt)) {
                throw new IllegalArgumentException(AbstractC12598qf.m22132a("Invalid character '%s' in key name '%s'", Character.valueOf(cCharAt), lowerCase));
            }
        }
        this.f36299a = lowerCase;
        this.f36300b = lowerCase.getBytes(StandardCharsets.US_ASCII);
        this.f36301c = obj;
    }

    /* JADX INFO: renamed from: a */
    public abstract Object mo17681a(byte[] bArr);

    /* JADX INFO: renamed from: b */
    public abstract byte[] mo17682b(Object obj);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.f36299a.equals(((AbstractC8608a1) obj).f36299a);
    }

    public final int hashCode() {
        return this.f36299a.hashCode();
    }

    public final String toString() {
        return AbstractC0073a.m167s(new StringBuilder("Key{name='"), this.f36299a, "'}");
    }
}
