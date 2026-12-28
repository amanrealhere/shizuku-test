package p108e0;

import p517w1.C10902g;
import p517w1.C10908m;
import p517w1.C10909n;

/* JADX INFO: renamed from: e0.u */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4150u {

    /* JADX INFO: renamed from: a */
    public static final float f21192a = ((float) 0.125d) / 18;

    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Object, java.util.List] */
    /* JADX INFO: renamed from: a */
    public static final boolean m11565a(C10902g c10902g, long j11) {
        Object obj;
        ?? r11 = c10902g.f43465a;
        int size = r11.size();
        boolean z9 = false;
        int i11 = 0;
        while (true) {
            if (i11 >= size) {
                obj = null;
                break;
            }
            obj = r11.get(i11);
            if (C10908m.m20297a(((C10909n) obj).f43470a, j11)) {
                break;
            }
            i11++;
        }
        C10909n c10909n = (C10909n) obj;
        if (c10909n != null && c10909n.f43473d) {
            z9 = true;
        }
        return true ^ z9;
    }
}
