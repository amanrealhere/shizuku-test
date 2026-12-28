package p355os;

import com.samsung.android.imagetranslation.common.Config;
import java.util.LinkedHashMap;
import java.util.List;
import mu.AbstractC7315c0;
import mu.AbstractC7333p;
import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: os.d0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7977d0 {

    /* JADX INFO: renamed from: c */
    public static final C7977d0 f33863c;

    /* JADX INFO: renamed from: d */
    public static final LinkedHashMap f33864d;

    /* JADX INFO: renamed from: a */
    public final String f33865a;

    /* JADX INFO: renamed from: b */
    public final int f33866b;

    static {
        C7977d0 c7977d0 = new C7977d0("http", 80);
        f33863c = c7977d0;
        List listM15780j = AbstractC7333p.m15780j(c7977d0, new C7977d0("https", 443), new C7977d0("ws", 80), new C7977d0("wss", 443), new C7977d0("socks", Config.MAX_UPSCALE_LENGTH));
        int iM15647a = AbstractC7315c0.m15647a(AbstractC7333p.m15774d(listM15780j, 10));
        if (iM15647a < 16) {
            iM15647a = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iM15647a);
        for (Object obj : listM15780j) {
            linkedHashMap.put(((C7977d0) obj).f33865a, obj);
        }
        f33864d = linkedHashMap;
    }

    public C7977d0(String str, int i11) {
        this.f33865a = str;
        this.f33866b = i11;
        for (int i12 = 0; i12 < str.length(); i12++) {
            char cCharAt = str.charAt(i12);
            if (Character.toLowerCase(cCharAt) != cCharAt) {
                throw new IllegalArgumentException("All characters should be lower case");
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7977d0)) {
            return false;
        }
        C7977d0 c7977d0 = (C7977d0) obj;
        return this.f33865a.equals(c7977d0.f33865a) && this.f33866b == c7977d0.f33866b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f33866b) + (this.f33865a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("URLProtocol(name=");
        sb2.append(this.f33865a);
        sb2.append(", defaultPort=");
        return AbstractC0073a.m166r(sb2, this.f33866b, ')');
    }
}
