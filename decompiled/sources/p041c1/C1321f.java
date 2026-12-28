package p041c1;

import java.util.Map;
import p023b0.C0960d;
import p450t0.C9620a2;

/* JADX INFO: renamed from: c1.f */
/* JADX INFO: loaded from: classes.dex */
public final class C1321f {

    /* JADX INFO: renamed from: a */
    public final Object f5446a;

    /* JADX INFO: renamed from: b */
    public boolean f5447b = true;

    /* JADX INFO: renamed from: c */
    public final C1326k f5448c;

    public C1321f(C1323h c1323h, Object obj) {
        this.f5446a = obj;
        Map map = (Map) c1323h.f5453a.get(obj);
        C0960d c0960d = new C0960d(2, c1323h);
        C9620a2 c9620a2 = AbstractC1327l.f5462a;
        this.f5448c = new C1326k(map, c0960d);
    }
}
