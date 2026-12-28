package p404qs;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: qs.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C8689c {

    /* JADX INFO: renamed from: a */
    public final char f36500a;

    /* JADX INFO: renamed from: b */
    public final Object f36501b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f36502c;

    /* JADX INFO: renamed from: d */
    public final C8689c[] f36503d;

    /* JADX WARN: Multi-variable type inference failed */
    public C8689c(char c11, List list, ArrayList arrayList) {
        this.f36500a = c11;
        this.f36501b = list;
        this.f36502c = arrayList;
        C8689c[] c8689cArr = new C8689c[256];
        for (int i11 = 0; i11 < 256; i11++) {
            Iterator it = this.f36502c.iterator();
            Object obj = null;
            boolean z9 = false;
            Object obj2 = null;
            while (true) {
                if (!it.hasNext()) {
                    if (!z9) {
                        break;
                    }
                    obj = obj2;
                    break;
                } else {
                    Object next = it.next();
                    if (((C8689c) next).f36500a == i11) {
                        if (z9) {
                            break;
                        }
                        z9 = true;
                        obj2 = next;
                    }
                }
            }
            c8689cArr[i11] = obj;
        }
        this.f36503d = c8689cArr;
    }
}
