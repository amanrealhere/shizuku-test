package p147fd;

import java.sql.Date;
import java.sql.Timestamp;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: fd.f */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4733f {

    /* JADX INFO: renamed from: a */
    public static final boolean f23074a;

    /* JADX INFO: renamed from: b */
    public static final C4732e f23075b;

    /* JADX INFO: renamed from: c */
    public static final C4732e f23076c;

    /* JADX INFO: renamed from: d */
    public static final List f23077d;

    static {
        boolean z9;
        try {
            Class.forName("java.sql.Date");
            z9 = true;
        } catch (ClassNotFoundException unused) {
            z9 = false;
        }
        f23074a = z9;
        if (!z9) {
            f23075b = null;
            f23076c = null;
            f23077d = Collections.EMPTY_LIST;
        } else {
            f23075b = new C4732e(0, Date.class);
            f23076c = new C4732e(1, Timestamp.class);
            f23077d = Collections.unmodifiableList(Arrays.asList(C4729b.f23069b, C4728a.f23067b, C4731d.f23071b));
        }
    }
}
