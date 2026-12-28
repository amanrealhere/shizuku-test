package p475ub;

import com.samsung.android.lib.episode.EternalContract;
import java.io.Serializable;
import java.util.Arrays;
import java.util.GregorianCalendar;
import java.util.TimeZone;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: ub.l */
/* JADX INFO: loaded from: classes.dex */
public final class C10351l implements Serializable {

    /* JADX INFO: renamed from: d */
    public static final TimeZone f41508d = TimeZone.getTimeZone("GMT");

    /* JADX INFO: renamed from: e */
    public static final Pattern f41509e = Pattern.compile("(\\d{4})-(\\d{2})-(\\d{2})([Tt](\\d{2}):(\\d{2}):(\\d{2})(\\.\\d{1,9})?)?([Zz]|([+-])(\\d{2}):(\\d{2}))?");

    /* JADX INFO: renamed from: a */
    public final long f41510a;

    /* JADX INFO: renamed from: b */
    public final boolean f41511b;

    /* JADX INFO: renamed from: c */
    public final int f41512c;

    public C10351l(boolean z9, long j11, Integer num) {
        this.f41511b = z9;
        this.f41510a = j11;
        this.f41512c = z9 ? 0 : num == null ? TimeZone.getDefault().getOffset(j11) / EternalContract.ONEUI_6_0_0 : num.intValue();
    }

    /* JADX INFO: renamed from: a */
    public static void m19617a(StringBuilder sb2, int i11, int i12) {
        if (i11 < 0) {
            sb2.append('-');
            i11 = -i11;
        }
        int i13 = i11;
        while (i13 > 0) {
            i13 /= 10;
            i12--;
        }
        for (int i14 = 0; i14 < i12; i14++) {
            sb2.append('0');
        }
        if (i11 != 0) {
            sb2.append(i11);
        }
    }

    /* JADX INFO: renamed from: b */
    public final String m19618b() {
        StringBuilder sb2 = new StringBuilder();
        GregorianCalendar gregorianCalendar = new GregorianCalendar(f41508d);
        int i11 = this.f41512c;
        gregorianCalendar.setTimeInMillis((((long) i11) * 60000) + this.f41510a);
        m19617a(sb2, gregorianCalendar.get(1), 4);
        sb2.append('-');
        m19617a(sb2, gregorianCalendar.get(2) + 1, 2);
        sb2.append('-');
        m19617a(sb2, gregorianCalendar.get(5), 2);
        if (!this.f41511b) {
            sb2.append('T');
            m19617a(sb2, gregorianCalendar.get(11), 2);
            sb2.append(':');
            m19617a(sb2, gregorianCalendar.get(12), 2);
            sb2.append(':');
            m19617a(sb2, gregorianCalendar.get(13), 2);
            if (gregorianCalendar.isSet(14)) {
                sb2.append('.');
                m19617a(sb2, gregorianCalendar.get(14), 3);
            }
            if (i11 == 0) {
                sb2.append('Z');
            } else {
                if (i11 > 0) {
                    sb2.append('+');
                } else {
                    sb2.append('-');
                    i11 = -i11;
                }
                m19617a(sb2, i11 / 60, 2);
                sb2.append(':');
                m19617a(sb2, i11 % 60, 2);
            }
        }
        return sb2.toString();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C10351l)) {
            return false;
        }
        C10351l c10351l = (C10351l) obj;
        return this.f41511b == c10351l.f41511b && this.f41510a == c10351l.f41510a && this.f41512c == c10351l.f41512c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new long[]{this.f41510a, this.f41511b ? 1L : 0L, this.f41512c});
    }

    public final String toString() {
        return m19618b();
    }
}
