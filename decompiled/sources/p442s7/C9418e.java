package p442s7;

import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;
import p545x9.AbstractC11830o8;

/* JADX INFO: renamed from: s7.e */
/* JADX INFO: loaded from: classes.dex */
public final class C9418e implements Comparable {

    /* JADX INFO: renamed from: H */
    public int f38783H;

    /* JADX INFO: renamed from: L */
    public boolean f38784L;

    /* JADX INFO: renamed from: M */
    public boolean f38785M;

    /* JADX INFO: renamed from: Q */
    public boolean f38786Q;

    /* JADX INFO: renamed from: a */
    public int f38787a;

    /* JADX INFO: renamed from: b */
    public int f38788b;

    /* JADX INFO: renamed from: c */
    public int f38789c;

    /* JADX INFO: renamed from: d */
    public int f38790d;

    /* JADX INFO: renamed from: e */
    public int f38791e;

    /* JADX INFO: renamed from: f */
    public int f38792f;

    /* JADX INFO: renamed from: s */
    public TimeZone f38793s;

    public C9418e(GregorianCalendar gregorianCalendar) {
        this.f38787a = 0;
        this.f38788b = 0;
        this.f38789c = 0;
        this.f38790d = 0;
        this.f38791e = 0;
        this.f38792f = 0;
        this.f38793s = null;
        this.f38784L = false;
        this.f38785M = false;
        this.f38786Q = false;
        Date time = gregorianCalendar.getTime();
        TimeZone timeZone = gregorianCalendar.getTimeZone();
        GregorianCalendar gregorianCalendar2 = (GregorianCalendar) Calendar.getInstance(Locale.US);
        gregorianCalendar2.setGregorianChange(new Date(Long.MIN_VALUE));
        gregorianCalendar2.setTimeZone(timeZone);
        gregorianCalendar2.setTime(time);
        this.f38787a = gregorianCalendar2.get(1);
        this.f38788b = gregorianCalendar2.get(2) + 1;
        this.f38789c = gregorianCalendar2.get(5);
        this.f38790d = gregorianCalendar2.get(11);
        this.f38791e = gregorianCalendar2.get(12);
        this.f38792f = gregorianCalendar2.get(13);
        this.f38783H = gregorianCalendar2.get(14) * 1000000;
        this.f38793s = gregorianCalendar2.getTimeZone();
        this.f38786Q = true;
        this.f38785M = true;
        this.f38784L = true;
    }

    /* JADX INFO: renamed from: a */
    public final GregorianCalendar m18540a() {
        GregorianCalendar gregorianCalendar = (GregorianCalendar) Calendar.getInstance(Locale.US);
        gregorianCalendar.setGregorianChange(new Date(Long.MIN_VALUE));
        if (this.f38786Q) {
            gregorianCalendar.setTimeZone(this.f38793s);
        }
        gregorianCalendar.set(1, this.f38787a);
        gregorianCalendar.set(2, this.f38788b - 1);
        gregorianCalendar.set(5, this.f38789c);
        gregorianCalendar.set(11, this.f38790d);
        gregorianCalendar.set(12, this.f38791e);
        gregorianCalendar.set(13, this.f38792f);
        gregorianCalendar.set(14, this.f38783H / 1000000);
        return gregorianCalendar;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        C9418e c9418e = (C9418e) obj;
        long timeInMillis = m18540a().getTimeInMillis() - c9418e.m18540a().getTimeInMillis();
        return (int) (timeInMillis != 0 ? Math.signum(timeInMillis) : Math.signum(this.f38783H - c9418e.f38783H));
    }

    public final String toString() {
        return AbstractC11830o8.m21148a(this);
    }
}
