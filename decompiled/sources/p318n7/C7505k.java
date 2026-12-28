package p318n7;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p008a7.C0120a0;
import p008a7.C0155s;
import p606z6.EnumC13048m;

/* JADX INFO: renamed from: n7.k */
/* JADX INFO: loaded from: classes.dex */
public final class C7505k {

    /* JADX INFO: renamed from: a */
    public final String f31362a;

    /* JADX INFO: renamed from: b */
    public final EnumC13048m f31363b;

    /* JADX INFO: renamed from: c */
    public final List f31364c;

    /* JADX INFO: renamed from: d */
    public final List f31365d;

    public C7505k(C0155s c0155s) {
        this.f31362a = c0155s.f432b;
        this.f31363b = c0155s.f433c;
        this.f31364c = c0155s.f434d;
        List list = c0155s.f437g;
        this.f31365d = null;
        if (list != null) {
            this.f31365d = new ArrayList(list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                this.f31365d.add(new C7505k((C0155s) it.next()));
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static ArrayList m16045a(C0120a0 c0120a0, List list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C7505k c7505k = (C7505k) it.next();
            arrayList.add(new C0155s(c0120a0, c7505k.f31362a, c7505k.f31363b, c7505k.f31364c, m16045a(c0120a0, c7505k.f31365d)));
        }
        return arrayList;
    }

    public C7505k(String str, EnumC13048m enumC13048m, ArrayList arrayList, ArrayList arrayList2) {
        this.f31362a = str;
        this.f31363b = enumC13048m;
        this.f31364c = arrayList;
        this.f31365d = arrayList2;
    }
}
