package v30;

import androidx.datastore.preferences.protobuf.C0371k;
import h00.InterfaceC5263v;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p410qz.C8783q;
import p536wz.InterfaceC11575d;

/* JADX INFO: renamed from: v30.s */
/* JADX INFO: loaded from: classes2.dex */
public final class C10678s {

    /* JADX INFO: renamed from: i */
    public static final Map f42635i;

    /* JADX INFO: renamed from: a */
    public final C10664e f42636a;

    /* JADX INFO: renamed from: b */
    public final int f42637b;

    /* JADX INFO: renamed from: c */
    public final int f42638c;

    /* JADX INFO: renamed from: d */
    public final C8783q f42639d;

    /* JADX INFO: renamed from: e */
    public final int f42640e;

    /* JADX INFO: renamed from: f */
    public final String f42641f;

    /* JADX INFO: renamed from: g */
    public final int f42642g;

    /* JADX INFO: renamed from: h */
    public final C0371k f42643h;

    static {
        HashMap map = new HashMap();
        C8783q c8783q = InterfaceC11575d.f44751a;
        map.put(1, new C10678s(10, c8783q, -1));
        map.put(2, new C10678s(16, c8783q, -1));
        map.put(3, new C10678s(20, c8783q, -1));
        C8783q c8783q2 = InterfaceC11575d.f44755c;
        map.put(4, new C10678s(10, c8783q2, -1));
        map.put(5, new C10678s(16, c8783q2, -1));
        map.put(6, new C10678s(20, c8783q2, -1));
        C8783q c8783q3 = InterfaceC11575d.f44771k;
        map.put(7, new C10678s(10, c8783q3, -1));
        map.put(8, new C10678s(16, c8783q3, -1));
        map.put(9, new C10678s(20, c8783q3, -1));
        C8783q c8783q4 = InterfaceC11575d.f44773l;
        map.put(10, new C10678s(10, c8783q4, -1));
        map.put(11, new C10678s(16, c8783q4, -1));
        map.put(12, new C10678s(20, c8783q4, -1));
        map.put(13, new C10678s(10, c8783q, 24));
        map.put(14, new C10678s(16, c8783q, 24));
        map.put(15, new C10678s(20, c8783q, 24));
        C8783q c8783q5 = InterfaceC11575d.f44783q;
        map.put(16, new C10678s(10, c8783q5, 32));
        map.put(17, new C10678s(16, c8783q5, 32));
        map.put(18, new C10678s(20, c8783q5, 32));
        map.put(19, new C10678s(10, c8783q5, 24));
        map.put(20, new C10678s(16, c8783q5, 24));
        map.put(21, new C10678s(20, c8783q5, 24));
        f42635i = Collections.unmodifiableMap(map);
    }

    public C10678s(int i11, InterfaceC5263v interfaceC5263v) {
        this(i11, AbstractC10665f.m20013c(interfaceC5263v.mo11224b()), -1);
    }

    public C10678s(int i11, C8783q c8783q, int i12) {
        if (i11 < 2) {
            throw new IllegalArgumentException("height must be >= 2");
        }
        if (c8783q == null) {
            throw new NullPointerException("digest == null");
        }
        this.f42637b = i11;
        int i13 = 2;
        while (true) {
            int i14 = this.f42637b;
            if (i13 > i14) {
                throw new IllegalStateException("should never happen...");
            }
            if ((i14 - i13) % 2 == 0) {
                this.f42638c = i13;
                String strM20012b = AbstractC10665f.m20012b(c8783q);
                this.f42641f = strM20012b;
                this.f42639d = c8783q;
                if (i12 > 0) {
                    this.f42643h = new C0371k(i12, c8783q);
                } else {
                    this.f42643h = new C0371k(c8783q);
                }
                C0371k c0371k = this.f42643h;
                int i15 = c0371k.f1675b;
                this.f42642g = i15;
                int i16 = c0371k.f1676c;
                this.f42640e = i16;
                this.f42636a = (C10664e) C10664e.f42583c.get(C10664e.m20010a(i15, i16, c0371k.f1677d, i11, strM20012b));
                return;
            }
            i13++;
        }
    }
}
