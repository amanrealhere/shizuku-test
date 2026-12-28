package p041c1;

import java.util.Map;
import p450t0.InterfaceC9626c0;

/* JADX INFO: renamed from: c1.g */
/* JADX INFO: loaded from: classes.dex */
public final class C1322g implements InterfaceC9626c0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C1321f f5449a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C1323h f5450b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f5451c;

    public C1322g(C1321f c1321f, C1323h c1323h, Object obj) {
        this.f5449a = c1321f;
        this.f5450b = c1323h;
        this.f5451c = obj;
    }

    @Override // p450t0.InterfaceC9626c0
    public final void dispose() {
        C1323h c1323h = this.f5450b;
        Map map = c1323h.f5453a;
        C1321f c1321f = this.f5449a;
        Object obj = c1321f.f5446a;
        if (c1321f.f5447b) {
            Map mapM3042d = c1321f.f5448c.m3042d();
            if (mapM3042d.isEmpty()) {
                map.remove(obj);
            } else {
                map.put(obj, mapM3042d);
            }
        }
        c1323h.f5454b.remove(this.f5451c);
    }
}
