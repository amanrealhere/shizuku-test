package p225iw;

import bz.C1234h;
import cx.C3576b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7313b0;
import mu.AbstractC7333p;
import mu.C7339v;
import p201hw.C5480a;
import p328nw.C7668g;
import p359ow.EnumC8053b;
import p522w9.AbstractC11190md;
import p532wv.C11524b;

/* JADX INFO: renamed from: iw.o */
/* JADX INFO: loaded from: classes2.dex */
public final class C5883o implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f26452a;

    /* JADX INFO: renamed from: b */
    public final C5885q f26453b;

    public /* synthetic */ C5883o(C5885q c5885q, int i11) {
        this.f26452a = i11;
        this.f26453b = c5885q;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f26452a) {
            case 0:
                C5885q c5885q = this.f26453b;
                C7668g c7668g = ((C5480a) c5885q.f26457L.f3519b).f25241l;
                String packageFqName = c5885q.f41696f.f41884a.f41887a;
                c7668g.getClass();
                AbstractC6405j.m14278f(packageFqName, "packageFqName");
                return AbstractC7313b0.m15645l(new ArrayList());
            case 1:
                this.f26453b.f26456H.getClass();
                return new ArrayList(AbstractC7333p.m15774d(C7339v.f30921a, 10));
            default:
                HashMap map = new HashMap();
                for (Map.Entry entry : ((Map) AbstractC11190md.m20489a(this.f26453b.f26458M, C5885q.f26455Z[0])).entrySet()) {
                    String str = (String) entry.getKey();
                    C11524b c11524b = (C11524b) entry.getValue();
                    C3576b c3576bM10790c = C3576b.m10790c(str);
                    C1234h c1234h = c11524b.f44557b;
                    EnumC8053b enumC8053b = (EnumC8053b) c1234h.f5163c;
                    int i11 = AbstractC5884p.f26454a[enumC8053b.ordinal()];
                    if (i11 == 1) {
                        String str2 = (String) c1234h.f5168h;
                        if (enumC8053b != EnumC8053b.MULTIFILE_CLASS_PART) {
                            str2 = null;
                        }
                        if (str2 != null) {
                            map.put(c3576bM10790c, C3576b.m10790c(str2));
                        }
                    } else if (i11 == 2) {
                        map.put(c3576bM10790c, c3576bM10790c);
                    }
                }
                return map;
        }
    }
}
