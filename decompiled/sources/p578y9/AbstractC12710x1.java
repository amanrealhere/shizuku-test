package p578y9;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import mu.AbstractC7315c0;
import mu.AbstractC7333p;
import p489uw.C10469b;
import p489uw.C10470c;
import p489uw.C10473f;
import p489uw.C10476i;

/* JADX INFO: renamed from: y9.x1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12710x1 {
    /* JADX INFO: renamed from: a */
    public static final C10469b m22223a(String str) {
        C10470c c10470c = C10476i.f41904a;
        return new C10469b(C10476i.f41911h, C10473f.m19773e(str));
    }

    /* JADX INFO: renamed from: b */
    public static final C10469b m22224b(String str) {
        C10470c c10470c = C10476i.f41904a;
        return new C10469b(C10476i.f41904a, C10473f.m19773e(str));
    }

    /* JADX INFO: renamed from: c */
    public static final C10469b m22225c(String str) {
        C10470c c10470c = C10476i.f41904a;
        return new C10469b(C10476i.f41906c, C10473f.m19773e(str));
    }

    /* JADX INFO: renamed from: d */
    public static final void m22226d(LinkedHashMap linkedHashMap) {
        Set<Map.Entry> setEntrySet = linkedHashMap.entrySet();
        int iM15647a = AbstractC7315c0.m15647a(AbstractC7333p.m15774d(setEntrySet, 10));
        if (iM15647a < 16) {
            iM15647a = 16;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iM15647a);
        for (Map.Entry entry : setEntrySet) {
            linkedHashMap2.put(entry.getValue(), entry.getKey());
        }
    }

    /* JADX INFO: renamed from: e */
    public static final C10469b m22227e(C10473f c10473f) {
        C10470c c10470c = C10476i.f41904a;
        C10469b c10469b = C10476i.f41915l;
        return new C10469b(c10469b.f41880a, C10473f.m19773e(c10473f.m19777c().concat(c10469b.m19758f().m19777c())));
    }

    /* JADX INFO: renamed from: f */
    public static final C10469b m22228f(String str) {
        C10470c c10470c = C10476i.f41904a;
        return new C10469b(C10476i.f41905b, C10473f.m19773e(str));
    }

    /* JADX INFO: renamed from: g */
    public static final C10469b m22229g(C10469b c10469b) {
        C10470c c10470c = C10476i.f41904a;
        return new C10469b(C10476i.f41904a, C10473f.m19773e("U".concat(c10469b.m19758f().m19777c())));
    }
}
