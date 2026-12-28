package p474u9;

import io.grpc.Metadata;
import java.util.BitSet;
import kotlin.jvm.internal.AbstractC6405j;
import p403qr.AbstractC8608a1;
import p403qr.C8633i;
import p403qr.C8676w0;

/* JADX INFO: renamed from: u9.s7 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10257s7 {
    /* JADX INFO: renamed from: a */
    public static void m19527a(Metadata metadata, String str, String value) {
        AbstractC6405j.m14278f(metadata, "metadata");
        AbstractC6405j.m14278f(value, "value");
        C8633i c8633i = Metadata.f25846e;
        BitSet bitSet = AbstractC8608a1.f36298d;
        metadata.m13231h(new C8676w0(str, c8633i), value);
    }
}
