package tr;

import java.io.IOException;
import java.util.Locale;
import java.util.logging.Logger;
import md.C7247b;
import p227iz.C5909j;
import p227iz.C5918s;

/* JADX INFO: renamed from: tr.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C9885j {

    /* JADX INFO: renamed from: a */
    public static final Logger f40544a = Logger.getLogger(AbstractC9882g.class.getName());

    /* JADX INFO: renamed from: b */
    public static final C5909j f40545b;

    static {
        C5909j c5909j = C5909j.f26513d;
        f40545b = C7247b.m15586B("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");
    }

    /* JADX INFO: renamed from: a */
    public static int m19123a(C5918s c5918s) {
        return (c5918s.readByte() & 255) | ((c5918s.readByte() & 255) << 16) | ((c5918s.readByte() & 255) << 8);
    }

    /* JADX INFO: renamed from: b */
    public static int m19124b(int i11, byte b9, short s5) throws IOException {
        if ((b9 & 8) != 0) {
            i11--;
        }
        if (s5 <= i11) {
            return (short) (i11 - s5);
        }
        m19125c("PROTOCOL_ERROR padding %s > remaining length %s", Short.valueOf(s5), Integer.valueOf(i11));
        throw null;
    }

    /* JADX INFO: renamed from: c */
    public static void m19125c(String str, Object... objArr) throws IOException {
        throw new IOException(String.format(Locale.US, str, objArr));
    }
}
