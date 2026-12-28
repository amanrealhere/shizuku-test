package v30;

import h00.InterfaceC5263v;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p410qz.C8783q;
import p536wz.InterfaceC11575d;

/* JADX INFO: renamed from: v30.n */
/* JADX INFO: loaded from: classes2.dex */
public final class C10673n {

    /* JADX INFO: renamed from: e */
    public static final Map f42607e;

    /* JADX INFO: renamed from: a */
    public final C10663d f42608a;

    /* JADX INFO: renamed from: b */
    public final C10678s f42609b;

    /* JADX INFO: renamed from: c */
    public final int f42610c;

    /* JADX INFO: renamed from: d */
    public final int f42611d;

    static {
        HashMap map = new HashMap();
        C8783q c8783q = InterfaceC11575d.f44751a;
        map.put(1, new C10673n(20, 2, -1, c8783q));
        map.put(2, new C10673n(20, 4, -1, c8783q));
        map.put(3, new C10673n(40, 2, -1, c8783q));
        map.put(4, new C10673n(40, 4, -1, c8783q));
        map.put(5, new C10673n(40, 8, -1, c8783q));
        map.put(6, new C10673n(60, 3, -1, c8783q));
        map.put(7, new C10673n(60, 6, -1, c8783q));
        map.put(8, new C10673n(60, 12, -1, c8783q));
        C8783q c8783q2 = InterfaceC11575d.f44755c;
        map.put(9, new C10673n(20, 2, -1, c8783q2));
        map.put(10, new C10673n(20, 4, -1, c8783q2));
        map.put(11, new C10673n(40, 2, -1, c8783q2));
        map.put(12, new C10673n(40, 4, -1, c8783q2));
        map.put(13, new C10673n(40, 8, -1, c8783q2));
        map.put(14, new C10673n(60, 3, -1, c8783q2));
        map.put(15, new C10673n(60, 6, -1, c8783q2));
        map.put(16, new C10673n(60, 12, -1, c8783q2));
        C8783q c8783q3 = InterfaceC11575d.f44771k;
        map.put(17, new C10673n(20, 2, -1, c8783q3));
        map.put(18, new C10673n(20, 4, -1, c8783q3));
        map.put(19, new C10673n(40, 2, -1, c8783q3));
        map.put(20, new C10673n(40, 4, -1, c8783q3));
        map.put(21, new C10673n(40, 8, -1, c8783q3));
        map.put(22, new C10673n(60, 3, -1, c8783q3));
        map.put(23, new C10673n(60, 6, -1, c8783q3));
        map.put(24, new C10673n(60, 12, -1, c8783q3));
        C8783q c8783q4 = InterfaceC11575d.f44773l;
        map.put(25, new C10673n(20, 2, -1, c8783q4));
        map.put(26, new C10673n(20, 4, -1, c8783q4));
        map.put(27, new C10673n(40, 2, -1, c8783q4));
        map.put(28, new C10673n(40, 4, -1, c8783q4));
        map.put(29, new C10673n(40, 8, -1, c8783q4));
        map.put(30, new C10673n(60, 3, -1, c8783q4));
        map.put(31, new C10673n(60, 6, -1, c8783q4));
        map.put(32, new C10673n(60, 12, -1, c8783q4));
        map.put(33, new C10673n(20, 2, 24, c8783q));
        map.put(34, new C10673n(20, 4, 24, c8783q));
        map.put(35, new C10673n(40, 2, 24, c8783q));
        map.put(36, new C10673n(40, 4, 24, c8783q));
        map.put(37, new C10673n(40, 8, 24, c8783q));
        map.put(38, new C10673n(60, 3, 24, c8783q));
        map.put(39, new C10673n(60, 6, 24, c8783q));
        map.put(40, new C10673n(60, 12, 24, c8783q));
        C8783q c8783q5 = InterfaceC11575d.f44783q;
        map.put(41, new C10673n(20, 2, 32, c8783q5));
        map.put(42, new C10673n(20, 4, 32, c8783q5));
        map.put(43, new C10673n(40, 2, 32, c8783q5));
        map.put(44, new C10673n(40, 4, 32, c8783q5));
        map.put(45, new C10673n(40, 8, 32, c8783q5));
        map.put(46, new C10673n(60, 3, 32, c8783q5));
        map.put(47, new C10673n(60, 6, 32, c8783q5));
        map.put(48, new C10673n(60, 12, 32, c8783q5));
        map.put(49, new C10673n(20, 2, 24, c8783q5));
        map.put(50, new C10673n(20, 4, 24, c8783q5));
        map.put(51, new C10673n(40, 2, 24, c8783q5));
        map.put(52, new C10673n(40, 4, 24, c8783q5));
        map.put(53, new C10673n(40, 8, 24, c8783q5));
        map.put(54, new C10673n(60, 3, 24, c8783q5));
        map.put(55, new C10673n(60, 6, 24, c8783q5));
        map.put(56, new C10673n(60, 12, 24, c8783q5));
        f42607e = Collections.unmodifiableMap(map);
    }

    public C10673n(int i11, int i12, int i13, C8783q c8783q) {
        this.f42610c = i11;
        this.f42611d = i12;
        if (i11 < 2) {
            throw new IllegalArgumentException("totalHeight must be > 1");
        }
        if (i11 % i12 != 0) {
            throw new IllegalArgumentException("layers must divide totalHeight without remainder");
        }
        int i14 = i11 / i12;
        if (i14 == 1) {
            throw new IllegalArgumentException("height / layers must be greater than 1");
        }
        C10678s c10678s = new C10678s(i14, c8783q, i13);
        this.f42609b = c10678s;
        int i15 = c10678s.f42643h.f1677d;
        String str = c10678s.f42641f;
        if (str != null) {
            this.f42608a = (C10663d) C10663d.f42580c.get(C10663d.m20009a(c10678s.f42642g, c10678s.f42640e, i15, i11, i12, str));
        } else {
            Map map = C10663d.f42580c;
            throw new NullPointerException("algorithmName == null");
        }
    }

    public C10673n(int i11, int i12, InterfaceC5263v interfaceC5263v) {
        this(i11, i12, -1, AbstractC10665f.m20013c(interfaceC5263v.mo11224b()));
    }
}
