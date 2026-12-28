package p357ou;

import java.util.Comparator;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: ou.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C8030a implements Comparator {

    /* JADX INFO: renamed from: b */
    public static final C8030a f33998b = new C8030a(0);

    /* JADX INFO: renamed from: c */
    public static final C8030a f33999c = new C8030a(1);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f34000a;

    public /* synthetic */ C8030a(int i11) {
        this.f34000a = i11;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f34000a) {
            case 0:
                Comparable a11 = (Comparable) obj;
                Comparable b9 = (Comparable) obj2;
                AbstractC6405j.m14278f(a11, "a");
                AbstractC6405j.m14278f(b9, "b");
                return a11.compareTo(b9);
            default:
                Comparable a12 = (Comparable) obj;
                Comparable b11 = (Comparable) obj2;
                AbstractC6405j.m14278f(a12, "a");
                AbstractC6405j.m14278f(b11, "b");
                return b11.compareTo(a12);
        }
    }

    @Override // java.util.Comparator
    public final Comparator reversed() {
        switch (this.f34000a) {
            case 0:
                return f33999c;
            default:
                return f33998b;
        }
    }
}
