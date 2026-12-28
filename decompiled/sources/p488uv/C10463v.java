package p488uv;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.KProperty;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p130ex.C4353n;
import p271kx.C6449i;
import p432rv.AbstractC9231w;
import p432rv.InterfaceC9197f0;
import p474u9.AbstractC10075b8;
import p489uw.C10470c;
import p522w9.AbstractC11190md;

/* JADX INFO: renamed from: uv.v */
/* JADX INFO: loaded from: classes2.dex */
public final class C10463v implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f41855a;

    /* JADX INFO: renamed from: b */
    public final C10464w f41856b;

    public /* synthetic */ C10463v(C10464w c10464w, int i11) {
        this.f41855a = i11;
        this.f41856b = c10464w;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f41855a) {
            case 0:
                C10464w c10464w = this.f41856b;
                C10467z c10467z = c10464w.f41859d;
                c10467z.m19752Y0();
                return AbstractC9231w.m18482i((C10445l) c10467z.f41873X.getValue(), c10464w.f41860e);
            case 1:
                C10464w c10464w2 = this.f41856b;
                C10467z c10467z2 = c10464w2.f41859d;
                c10467z2.m19752Y0();
                return Boolean.valueOf(AbstractC9231w.m18481h((C10445l) c10467z2.f41873X.getValue(), c10464w2.f41860e));
            default:
                C10464w c10464w3 = this.f41856b;
                C6449i c6449i = c10464w3.f41862s;
                KProperty[] kPropertyArr = C10464w.f41857L;
                boolean zBooleanValue = ((Boolean) AbstractC11190md.m20489a(c6449i, kPropertyArr[1])).booleanValue();
                C10470c c10470c = c10464w3.f41860e;
                C10467z c10467z3 = c10464w3.f41859d;
                if (zBooleanValue) {
                    return C4353n.f21720b;
                }
                List list = (List) AbstractC11190md.m20489a(c10464w3.f41861f, kPropertyArr[0]);
                ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((InterfaceC9197f0) it.next()).mo13477O());
                }
                return AbstractC10075b8.m19331a("package view scope for " + c10470c + " in " + c10467z3.getName(), AbstractC7332o.m15745g0(arrayList, new C10446l0(c10467z3, c10470c)));
        }
    }
}
