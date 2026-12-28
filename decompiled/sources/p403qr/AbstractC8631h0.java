package p403qr;

import cc.C1623e;
import io.grpc.Metadata;
import java.nio.charset.Charset;
import java.util.BitSet;
import p430rr.C9035j;

/* JADX INFO: renamed from: qr.h0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC8631h0 {

    /* JADX INFO: renamed from: a */
    public static final Charset f36367a = Charset.forName("US-ASCII");

    /* JADX INFO: renamed from: b */
    public static final C1623e f36368b = Metadata.f25847f;

    /* JADX INFO: renamed from: a */
    public static C8612b1 m17766a(String str, C9035j c9035j) {
        boolean z9 = false;
        if (!str.isEmpty() && str.charAt(0) == ':') {
            z9 = true;
        }
        BitSet bitSet = AbstractC8608a1.f36298d;
        return new C8612b1(str, z9, c9035j);
    }
}
