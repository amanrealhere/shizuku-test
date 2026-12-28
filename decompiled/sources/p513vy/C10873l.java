package p513vy;

import az.AbstractC0949d;
import java.text.DateFormat;
import java.util.Date;
import java.util.regex.Pattern;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;

/* JADX INFO: renamed from: vy.l */
/* JADX INFO: loaded from: classes2.dex */
public final class C10873l {

    /* JADX INFO: renamed from: j */
    public static final Pattern f43291j = Pattern.compile("(\\d{2,4})[^\\d]*");

    /* JADX INFO: renamed from: k */
    public static final Pattern f43292k = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");

    /* JADX INFO: renamed from: l */
    public static final Pattern f43293l = Pattern.compile("(\\d{1,2})[^\\d]*");

    /* JADX INFO: renamed from: m */
    public static final Pattern f43294m = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");

    /* JADX INFO: renamed from: a */
    public final String f43295a;

    /* JADX INFO: renamed from: b */
    public final String f43296b;

    /* JADX INFO: renamed from: c */
    public final long f43297c;

    /* JADX INFO: renamed from: d */
    public final String f43298d;

    /* JADX INFO: renamed from: e */
    public final String f43299e;

    /* JADX INFO: renamed from: f */
    public final boolean f43300f;

    /* JADX INFO: renamed from: g */
    public final boolean f43301g;

    /* JADX INFO: renamed from: h */
    public final boolean f43302h;

    /* JADX INFO: renamed from: i */
    public final boolean f43303i;

    public C10873l(String str, String str2, long j11, String str3, String str4, boolean z9, boolean z11, boolean z12, boolean z13) {
        this.f43295a = str;
        this.f43296b = str2;
        this.f43297c = j11;
        this.f43298d = str3;
        this.f43299e = str4;
        this.f43300f = z9;
        this.f43301g = z11;
        this.f43302h = z12;
        this.f43303i = z13;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C10873l)) {
            return false;
        }
        C10873l c10873l = (C10873l) obj;
        return AbstractC6405j.m14274b(c10873l.f43295a, this.f43295a) && AbstractC6405j.m14274b(c10873l.f43296b, this.f43296b) && c10873l.f43297c == this.f43297c && AbstractC6405j.m14274b(c10873l.f43298d, this.f43298d) && AbstractC6405j.m14274b(c10873l.f43299e, this.f43299e) && c10873l.f43300f == this.f43300f && c10873l.f43301g == this.f43301g && c10873l.f43302h == this.f43302h && c10873l.f43303i == this.f43303i;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f43303i) + AbstractC0073a.m151c(AbstractC0073a.m151c(AbstractC0073a.m151c(AbstractC6317a.m14159c(AbstractC6317a.m14159c(AbstractC0073a.m153e(AbstractC6317a.m14159c(AbstractC6317a.m14159c(527, 31, this.f43295a), 31, this.f43296b), this.f43297c, 31), 31, this.f43298d), 31, this.f43299e), 31, this.f43300f), 31, this.f43301g), 31, this.f43302h);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f43295a);
        sb2.append('=');
        sb2.append(this.f43296b);
        if (this.f43302h) {
            long j11 = this.f43297c;
            if (j11 == Long.MIN_VALUE) {
                sb2.append("; max-age=0");
            } else {
                sb2.append("; expires=");
                String str = ((DateFormat) AbstractC0949d.f4008a.get()).format(new Date(j11));
                AbstractC6405j.m14277e(str, "STANDARD_DATE_FORMAT.get().format(this)");
                sb2.append(str);
            }
        }
        if (!this.f43303i) {
            sb2.append("; domain=");
            sb2.append(this.f43298d);
        }
        sb2.append("; path=");
        sb2.append(this.f43299e);
        if (this.f43300f) {
            sb2.append("; secure");
        }
        if (this.f43301g) {
            sb2.append("; httponly");
        }
        String string = sb2.toString();
        AbstractC6405j.m14277e(string, "toString()");
        return string;
    }
}
