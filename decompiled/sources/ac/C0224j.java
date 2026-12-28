package ac;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import java.util.ArrayList;
import java.util.Iterator;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: ac.j */
/* JADX INFO: loaded from: classes.dex */
public final class C0224j implements Iterable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f681a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ArrayList f682b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f683c;

    public /* synthetic */ C0224j(ArrayList arrayList, int i11, int i12) {
        this.f681a = i12;
        this.f682b = arrayList;
        this.f683c = i11;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f681a) {
            case 0:
                ArrayList arrayList = this.f682b;
                return arrayList.subList(Math.min(arrayList.size(), this.f683c), arrayList.size()).iterator();
            default:
                Iterator it = this.f682b.iterator();
                it.getClass();
                int i11 = this.f683c;
                AbstractC12580pf.m22108e(i11 >= 0, "limit is negative");
                return new C0225k(i11, it);
        }
    }

    public final String toString() {
        Iterator it = iterator();
        StringBuilder sb2 = new StringBuilder("[");
        boolean z9 = true;
        while (it.hasNext()) {
            if (!z9) {
                sb2.append(ArcCommonLog.TAG_COMMA);
            }
            sb2.append(it.next());
            z9 = false;
        }
        sb2.append(']');
        return sb2.toString();
    }
}
