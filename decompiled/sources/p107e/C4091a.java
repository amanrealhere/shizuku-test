package p107e;

import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import java.util.Iterator;
import p403qr.EnumC8645m;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: e.a */
/* JADX INFO: loaded from: classes.dex */
public final class C4091a {

    /* JADX INFO: renamed from: a */
    public Object f20988a;

    /* JADX INFO: renamed from: b */
    public volatile Object f20989b;

    /* JADX INFO: renamed from: a */
    public void m11532a(EnumC8645m enumC8645m) {
        AbstractC12580pf.m22112i(enumC8645m, "newState");
        if (((EnumC8645m) this.f20989b) == enumC8645m || ((EnumC8645m) this.f20989b) == EnumC8645m.SHUTDOWN) {
            return;
        }
        this.f20989b = enumC8645m;
        if (((ArrayList) this.f20988a).isEmpty()) {
            return;
        }
        ArrayList arrayList = (ArrayList) this.f20988a;
        this.f20988a = new ArrayList();
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            throw AbstractC2834b.m8490g(it);
        }
    }
}
