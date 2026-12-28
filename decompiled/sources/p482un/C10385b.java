package p482un;

import java.util.function.Supplier;
import p004a3.AbstractC0073a;
import tn.C9811b;

/* JADX INFO: renamed from: un.b */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C10385b implements Supplier {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f41603a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9811b f41604b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f41605c;

    public /* synthetic */ C10385b(C9811b c9811b, String str, int i11) {
        this.f41603a = i11;
        this.f41604b = c9811b;
        this.f41605c = str;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        StringBuilder sb2;
        String str;
        switch (this.f41603a) {
            case 0:
                sb2 = new StringBuilder("[");
                C9811b c9811b = this.f41604b;
                sb2.append(c9811b.f40258d);
                sb2.append("][");
                sb2.append(c9811b.hashCode());
                sb2.append("][");
                str = "][redirected]";
                break;
            default:
                sb2 = new StringBuilder("[");
                C9811b c9811b2 = this.f41604b;
                sb2.append(c9811b2.f40258d);
                sb2.append("][");
                sb2.append(c9811b2.hashCode());
                sb2.append("][");
                str = "][redirected]";
                break;
        }
        return AbstractC0073a.m167s(sb2, this.f41605c, str);
    }
}
