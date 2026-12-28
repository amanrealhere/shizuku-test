package p522w9;

import io.grpc.Metadata;
import java.util.BitSet;
import java.util.Map;
import p197ho.C5452v;
import p403qr.AbstractC8608a1;
import p403qr.C8633i;
import p403qr.C8676w0;
import p403qr.C8682y0;

/* JADX INFO: renamed from: w9.ig */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11117ig {
    /* JADX INFO: renamed from: a */
    public static Metadata m20414a(Map map) {
        Metadata metadata = new Metadata();
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                C5452v c5452v = (C5452v) entry.getValue();
                if (c5452v.m13003w()) {
                    C8633i c8633i = Metadata.f25846e;
                    BitSet bitSet = AbstractC8608a1.f36298d;
                    metadata.m13231h(new C8676w0(str, c8633i), c5452v.m13001u());
                } else if (c5452v.m13002v()) {
                    C8633i c8633i2 = Metadata.f25845d;
                    BitSet bitSet2 = AbstractC8608a1.f36298d;
                    metadata.m13231h(new C8682y0(str, c8633i2), c5452v.m13000s().m10584v());
                }
            }
        }
        return metadata;
    }
}
