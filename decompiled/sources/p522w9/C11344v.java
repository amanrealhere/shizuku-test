package p522w9;

import java.util.Map;
import p578y9.AbstractC12558ob;

/* JADX INFO: renamed from: w9.v */
/* JADX INFO: loaded from: classes.dex */
public final class C11344v extends AbstractC11214o {

    /* JADX INFO: renamed from: b */
    public final Object f44218b;

    /* JADX INFO: renamed from: c */
    public int f44219c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C11380x f44220d;

    public C11344v(C11380x c11380x, int i11) {
        super(0, false);
        this.f44220d = c11380x;
        Object obj = C11380x.f44253M;
        this.f44218b = c11380x.m20641b()[i11];
        this.f44219c = i11;
    }

    /* JADX INFO: renamed from: a */
    public final void m20591a() {
        int i11 = this.f44219c;
        Object obj = this.f44218b;
        C11380x c11380x = this.f44220d;
        if (i11 != -1 && i11 < c11380x.size()) {
            if (AbstractC12558ob.m22080a(obj, c11380x.m20641b()[this.f44219c])) {
                return;
            }
        }
        Object obj2 = C11380x.f44253M;
        this.f44219c = c11380x.m20647h(obj);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f44218b;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        C11380x c11380x = this.f44220d;
        Map mapM20643d = c11380x.m20643d();
        if (mapM20643d != null) {
            return mapM20643d.get(this.f44218b);
        }
        m20591a();
        int i11 = this.f44219c;
        if (i11 == -1) {
            return null;
        }
        return c11380x.m20642c()[i11];
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        C11380x c11380x = this.f44220d;
        Map mapM20643d = c11380x.m20643d();
        Object obj2 = this.f44218b;
        if (mapM20643d != null) {
            return mapM20643d.put(obj2, obj);
        }
        m20591a();
        int i11 = this.f44219c;
        if (i11 == -1) {
            c11380x.put(obj2, obj);
            return null;
        }
        Object obj3 = c11380x.m20642c()[i11];
        c11380x.m20642c()[this.f44219c] = obj;
        return obj3;
    }
}
