package c20;

import b50.AbstractC1064d;
import com.samsung.android.ocr.AbstractC2834b;
import java.security.spec.AlgorithmParameterSpec;
import java.util.HashMap;
import o00.C7746p;
import p410qz.C8783q;
import tz.InterfaceC9928a;
import x10.InterfaceC11602a;

/* JADX INFO: renamed from: c20.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C1495g implements AlgorithmParameterSpec {

    /* JADX INFO: renamed from: c */
    public static final HashMap f6021c;

    /* JADX INFO: renamed from: a */
    public byte[] f6022a;

    /* JADX INFO: renamed from: b */
    public byte[] f6023b;

    static {
        HashMap map = new HashMap();
        f6021c = map;
        map.put(InterfaceC9928a.f40639g, "E-A");
        map.put(InterfaceC9928a.f40640h, "E-B");
        map.put(InterfaceC9928a.f40641i, "E-C");
        map.put(InterfaceC9928a.f40642j, "E-D");
        map.put(InterfaceC11602a.f44935r, "Param-Z");
    }

    public C1495g(C8783q c8783q, byte[] bArr) {
        String str = (String) f6021c.get(c8783q);
        if (str == null) {
            throw new IllegalArgumentException(AbstractC2834b.m8495l("unknown OID: ", c8783q));
        }
        this.f6022a = null;
        this.f6023b = null;
        this.f6023b = C7746p.m16384f(str);
        this.f6022a = AbstractC1064d.m2647h(bArr);
    }
}
