package cd;

import java.io.IOException;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.MonthDay;
import java.time.Period;
import java.time.Year;
import java.time.YearMonth;
import java.util.Arrays;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.List;
import p193hd.C5412a;
import p193hd.C5414c;
import p193hd.EnumC5413b;
import p610zc.AbstractC13102g0;

/* JADX INFO: renamed from: cd.k */
/* JADX INFO: loaded from: classes.dex */
public final class C1656k extends AbstractC13102g0 {

    /* JADX INFO: renamed from: a */
    public final List f6627a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f6628b;

    public C1656k(String[] strArr, int i11) {
        this.f6628b = i11;
        this.f6627a = Arrays.asList(strArr);
    }

    @Override // p610zc.AbstractC13102g0
    /* JADX INFO: renamed from: b */
    public final Object mo2771b(C5412a c5412a) throws IOException {
        if (c5412a.mo3509g0() == EnumC5413b.NULL) {
            c5412a.mo3505W();
            return null;
        }
        c5412a.mo3508d();
        List list = this.f6627a;
        long[] jArr = new long[list.size()];
        while (c5412a.mo3509g0() != EnumC5413b.END_OBJECT) {
            int iIndexOf = list.indexOf(c5412a.mo3504T());
            if (iIndexOf >= 0) {
                jArr[iIndexOf] = c5412a.mo3503P();
            } else {
                c5412a.mo3512n0();
            }
        }
        c5412a.mo3511l();
        switch (this.f6628b) {
            case 0:
                return Year.of(Math.toIntExact(jArr[0]));
            case 1:
                return YearMonth.of(Math.toIntExact(jArr[0]), Math.toIntExact(jArr[1]));
            case 2:
                return Duration.ofSeconds(jArr[0], jArr[1]);
            case 3:
                return Instant.ofEpochSecond(jArr[0], jArr[1]);
            case 4:
                return LocalDate.of(Math.toIntExact(jArr[0]), Math.toIntExact(jArr[1]), Math.toIntExact(jArr[2]));
            case 5:
                return LocalTime.of(Math.toIntExact(jArr[0]), Math.toIntExact(jArr[1]), Math.toIntExact(jArr[2]), Math.toIntExact(jArr[3]));
            case 6:
                return MonthDay.of(Math.toIntExact(jArr[0]), Math.toIntExact(jArr[1]));
            case 7:
                return Period.of(Math.toIntExact(jArr[0]), Math.toIntExact(jArr[1]), Math.toIntExact(jArr[2]));
            default:
                return new GregorianCalendar(AbstractC1679r1.m3499b(jArr[0]), AbstractC1679r1.m3499b(jArr[1]), AbstractC1679r1.m3499b(jArr[2]), AbstractC1679r1.m3499b(jArr[3]), AbstractC1679r1.m3499b(jArr[4]), AbstractC1679r1.m3499b(jArr[5]));
        }
    }

    @Override // p610zc.AbstractC13102g0
    /* JADX INFO: renamed from: c */
    public final void mo2772c(C5414c c5414c, Object obj) throws IOException {
        int i11;
        long[] jArr;
        long[] jArr2;
        if (obj == null) {
            c5414c.mo3536t();
            return;
        }
        c5414c.mo3532e();
        switch (this.f6628b) {
            case 0:
                i11 = 0;
                jArr = new long[]{((Year) obj).getValue()};
                jArr2 = jArr;
                break;
            case 1:
                i11 = 0;
                YearMonth yearMonth = (YearMonth) obj;
                jArr2 = new long[]{yearMonth.getYear(), yearMonth.getMonthValue()};
                break;
            case 2:
                i11 = 0;
                Duration duration = (Duration) obj;
                jArr2 = new long[]{duration.getSeconds(), duration.getNano()};
                break;
            case 3:
                i11 = 0;
                Instant instant = (Instant) obj;
                jArr2 = new long[]{instant.getEpochSecond(), instant.getNano()};
                break;
            case 4:
                i11 = 0;
                LocalDate localDate = (LocalDate) obj;
                jArr = new long[]{localDate.getYear(), localDate.getMonthValue(), localDate.getDayOfMonth()};
                jArr2 = jArr;
                break;
            case 5:
                i11 = 0;
                LocalTime localTime = (LocalTime) obj;
                jArr2 = new long[]{localTime.getHour(), localTime.getMinute(), localTime.getSecond(), localTime.getNano()};
                break;
            case 6:
                i11 = 0;
                MonthDay monthDay = (MonthDay) obj;
                jArr2 = new long[]{monthDay.getMonthValue(), monthDay.getDayOfMonth()};
                break;
            case 7:
                i11 = 0;
                Period period = (Period) obj;
                jArr = new long[]{period.getYears(), period.getMonths(), period.getDays()};
                jArr2 = jArr;
                break;
            default:
                Calendar calendar = (Calendar) obj;
                i11 = 0;
                jArr2 = new long[]{calendar.get(1), calendar.get(2), calendar.get(5), calendar.get(11), calendar.get(12), calendar.get(13)};
                break;
        }
        int i12 = i11;
        while (true) {
            List list = this.f6627a;
            if (i12 >= list.size()) {
                c5414c.mo3534l();
                return;
            } else {
                c5414c.mo3535r((String) list.get(i12));
                c5414c.mo3524L(jArr2[i12]);
                i12++;
            }
        }
    }
}
