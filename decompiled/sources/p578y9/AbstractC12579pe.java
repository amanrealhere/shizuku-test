package p578y9;

import java.util.Arrays;
import p004a3.AbstractC0073a;
import p598yy.AbstractC12899a;
import p598yy.C12900b;
import p598yy.C12901c;

/* JADX INFO: renamed from: y9.pe */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12579pe {
    /* JADX INFO: renamed from: a */
    public static final void m22102a(AbstractC12899a abstractC12899a, C12900b c12900b, String str) {
        C12901c.f47676i.fine(c12900b.f47670b + ' ' + String.format("%-22s", Arrays.copyOf(new Object[]{str}, 1)) + ": " + abstractC12899a.f47665a);
    }

    /* JADX INFO: renamed from: b */
    public static final String m22103b(long j11) {
        String strM157i;
        if (j11 <= -999500000) {
            strM157i = AbstractC0073a.m157i((j11 - ((long) 500000000)) / ((long) 1000000000), " s ", new StringBuilder());
        } else if (j11 <= -999500) {
            strM157i = AbstractC0073a.m157i((j11 - ((long) 500000)) / ((long) 1000000), " ms", new StringBuilder());
        } else if (j11 <= 0) {
            strM157i = AbstractC0073a.m157i((j11 - ((long) 500)) / ((long) 1000), " µs", new StringBuilder());
        } else if (j11 < 999500) {
            strM157i = AbstractC0073a.m157i((j11 + ((long) 500)) / ((long) 1000), " µs", new StringBuilder());
        } else if (j11 < 999500000) {
            strM157i = AbstractC0073a.m157i((j11 + ((long) 500000)) / ((long) 1000000), " ms", new StringBuilder());
        } else {
            strM157i = AbstractC0073a.m157i((j11 + ((long) 500000000)) / ((long) 1000000000), " s ", new StringBuilder());
        }
        return String.format("%6s", Arrays.copyOf(new Object[]{strM157i}, 1));
    }
}
