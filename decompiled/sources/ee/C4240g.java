package ee;

import com.samsung.android.lvmmanager.p065ai.direct.SCSConfiguration;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: ee.g */
/* JADX INFO: loaded from: classes.dex */
public final class C4240g extends AbstractC4251r {

    /* JADX INFO: renamed from: k */
    public static final Pattern f21426k = Pattern.compile("P(?:(\\d+)W)?(?:(\\d+)D)?(?:T(?:(\\d+)H)?(?:(\\d+)M)?(?:(\\d+)S)?)?");

    /* JADX INFO: renamed from: l */
    public static final long[] f21427l = {604800000, SCSConfiguration.LVM_SCS_ENDPOINT_READ_EXPIRED_TIME_MS, 3600000, 60000, 1000};

    /* JADX INFO: renamed from: m */
    public static final Pattern f21428m = Pattern.compile("[0-9]{8}(T[0-9]{6}Z?)?");

    /* JADX INFO: renamed from: b */
    public final String f21429b;

    /* JADX INFO: renamed from: c */
    public final long f21430c;

    /* JADX INFO: renamed from: d */
    public final boolean f21431d;

    /* JADX INFO: renamed from: e */
    public final long f21432e;

    /* JADX INFO: renamed from: f */
    public final boolean f21433f;

    /* JADX INFO: renamed from: g */
    public final String f21434g;

    /* JADX INFO: renamed from: h */
    public final String f21435h;

    /* JADX INFO: renamed from: i */
    public final String[] f21436i;

    /* JADX INFO: renamed from: j */
    public final String f21437j;

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public C4240g(String str, String str2, String str3, String str4, String str5, String str6, String[] strArr, String str7) {
        long j11;
        super(EnumC4252s.CALENDAR);
        this.f21429b = str;
        try {
            this.f21430c = m11725d(str2);
            if (str3 == null) {
                if (str4 != null) {
                    Matcher matcher = f21426k.matcher(str4);
                    if (matcher.matches()) {
                        int i11 = 0;
                        j11 = 0;
                        while (true) {
                            long[] jArr = f21427l;
                            if (i11 >= jArr.length) {
                                break;
                            }
                            int i12 = i11 + 1;
                            String strGroup = matcher.group(i12);
                            if (strGroup != null) {
                                j11 += jArr[i11] * ((long) Integer.parseInt(strGroup));
                            }
                            i11 = i12;
                        }
                    } else {
                        j11 = -1;
                    }
                } else {
                    j11 = -1;
                }
                this.f21432e = j11 >= 0 ? this.f21430c + j11 : -1L;
            } else {
                try {
                    this.f21432e = m11725d(str3);
                } catch (ParseException e2) {
                    throw new IllegalArgumentException(e2.toString());
                }
            }
            this.f21431d = str2.length() == 8;
            this.f21433f = str3 != null && str3.length() == 8;
            this.f21434g = str5;
            this.f21435h = str6;
            this.f21436i = strArr;
            this.f21437j = str7;
        } catch (ParseException e11) {
            throw new IllegalArgumentException(e11.toString());
        }
    }

    /* JADX INFO: renamed from: d */
    public static long m11725d(String str) throws ParseException {
        if (!f21428m.matcher(str).matches()) {
            throw new ParseException(str, 0);
        }
        if (str.length() == 8) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd", Locale.ENGLISH);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
            return simpleDateFormat.parse(str).getTime();
        }
        if (str.length() != 16 || str.charAt(15) != 'Z') {
            return new SimpleDateFormat("yyyyMMdd'T'HHmmss", Locale.ENGLISH).parse(str).getTime();
        }
        long time = new SimpleDateFormat("yyyyMMdd'T'HHmmss", Locale.ENGLISH).parse(str.substring(0, 15)).getTime();
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        long j11 = time + ((long) gregorianCalendar.get(15));
        gregorianCalendar.setTime(new Date(j11));
        return j11 + ((long) gregorianCalendar.get(16));
    }

    @Override // ee.AbstractC4251r
    /* JADX INFO: renamed from: a */
    public final String mo11723a() {
        String str;
        StringBuilder sb2 = new StringBuilder(100);
        AbstractC4251r.m11726b(sb2, this.f21429b);
        long j11 = this.f21430c;
        String str2 = null;
        if (j11 < 0) {
            str = null;
        } else {
            str = (this.f21431d ? DateFormat.getDateInstance(2) : DateFormat.getDateTimeInstance(2, 2)).format(Long.valueOf(j11));
        }
        AbstractC4251r.m11726b(sb2, str);
        long j12 = this.f21432e;
        if (j12 >= 0) {
            str2 = (this.f21433f ? DateFormat.getDateInstance(2) : DateFormat.getDateTimeInstance(2, 2)).format(Long.valueOf(j12));
        }
        AbstractC4251r.m11726b(sb2, str2);
        AbstractC4251r.m11726b(sb2, this.f21434g);
        AbstractC4251r.m11726b(sb2, this.f21435h);
        AbstractC4251r.m11727c(sb2, this.f21436i);
        AbstractC4251r.m11726b(sb2, this.f21437j);
        return sb2.toString();
    }
}
