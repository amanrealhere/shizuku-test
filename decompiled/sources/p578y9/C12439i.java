package p578y9;

import java.util.Map;
import p522w9.AbstractC11214o;

/* JADX INFO: renamed from: y9.i */
/* JADX INFO: loaded from: classes.dex */
public final class C12439i extends AbstractC11214o {

    /* JADX INFO: renamed from: b */
    public final Object f46737b;

    /* JADX INFO: renamed from: c */
    public int f46738c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C12456j f46739d;

    public C12439i(C12456j c12456j, int i11) {
        super(1, false);
        this.f46739d = c12456j;
        Object obj = C12456j.f46748M;
        this.f46737b = c12456j.m21969b()[i11];
        this.f46738c = i11;
    }

    /* JADX INFO: renamed from: a */
    public final void m21951a() {
        int i11 = this.f46738c;
        Object obj = this.f46737b;
        C12456j c12456j = this.f46739d;
        if (i11 != -1 && i11 < c12456j.size()) {
            if (AbstractC12364de.m21889a(obj, c12456j.m21969b()[this.f46738c])) {
                return;
            }
        }
        Object obj2 = C12456j.f46748M;
        this.f46738c = c12456j.m21975h(obj);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f46737b;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        C12456j c12456j = this.f46739d;
        Map mapM21971d = c12456j.m21971d();
        if (mapM21971d != null) {
            return mapM21971d.get(this.f46737b);
        }
        m21951a();
        int i11 = this.f46738c;
        if (i11 == -1) {
            return null;
        }
        return c12456j.m21970c()[i11];
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        C12456j c12456j = this.f46739d;
        Map mapM21971d = c12456j.m21971d();
        Object obj2 = this.f46737b;
        if (mapM21971d != null) {
            return mapM21971d.put(obj2, obj);
        }
        m21951a();
        int i11 = this.f46738c;
        if (i11 == -1) {
            c12456j.put(obj2, obj);
            return null;
        }
        Object obj3 = c12456j.m21970c()[i11];
        c12456j.m21970c()[this.f46738c] = obj;
        return obj3;
    }
}
