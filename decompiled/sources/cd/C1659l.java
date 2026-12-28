package cd;

import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.DateTimeParameter;
import gd.C5130a;
import java.io.IOException;
import java.io.Serializable;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.MonthDay;
import java.time.OffsetDateTime;
import java.time.OffsetTime;
import java.time.Period;
import java.time.Year;
import java.time.YearMonth;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import p193hd.C5412a;
import p193hd.C5414c;
import p193hd.EnumC5413b;
import p610zc.AbstractC13102g0;
import p610zc.C13100f0;
import p610zc.C13107k;
import p610zc.C13117u;
import p610zc.InterfaceC13104h0;

/* JADX INFO: renamed from: cd.l */
/* JADX INFO: loaded from: classes.dex */
public final class C1659l implements InterfaceC1676q1 {

    /* JADX INFO: renamed from: a */
    public static final C1656k f6633a = new C1656k(new String[]{"seconds", "nanos"}, 2);

    /* JADX INFO: renamed from: b */
    public static final C1656k f6634b = new C1656k(new String[]{"seconds", "nanos"}, 3);

    /* JADX INFO: renamed from: c */
    public static final C1656k f6635c = new C1656k(new String[]{DateTimeParameter.FIELD_YEAR, DateTimeParameter.FIELD_MONTH, DateTimeParameter.FIELD_DAY}, 4);

    /* JADX INFO: renamed from: d */
    public static final C1656k f6636d = new C1656k(new String[]{DateTimeParameter.FIELD_HOUR, DateTimeParameter.FIELD_MINUTE, "second", "nano"}, 5);

    /* JADX INFO: renamed from: e */
    public static final C1656k f6637e = new C1656k(new String[]{DateTimeParameter.FIELD_MONTH, DateTimeParameter.FIELD_DAY}, 6);

    /* JADX INFO: renamed from: f */
    public static final C1656k f6638f = new C1656k(new String[]{"years", "months", "days"}, 7);

    /* JADX INFO: renamed from: g */
    public static final C1656k f6639g = new C1656k(new String[]{DateTimeParameter.FIELD_YEAR}, 0);

    /* JADX INFO: renamed from: h */
    public static final C1656k f6640h = new C1656k(new String[]{DateTimeParameter.FIELD_YEAR, DateTimeParameter.FIELD_MONTH}, 1);

    /* JADX INFO: renamed from: i */
    public static final C13100f0 f6641i = new a().m22565a();

    /* JADX INFO: renamed from: j */
    public static final b f6642j = new b();

    /* JADX INFO: renamed from: cd.l$a */
    public class a extends AbstractC13102g0 {
        @Override // p610zc.AbstractC13102g0
        /* JADX INFO: renamed from: b */
        public final Object mo2771b(C5412a c5412a) throws IOException {
            c5412a.mo3508d();
            String strMo3507a0 = null;
            Integer numValueOf = null;
            while (c5412a.mo3509g0() != EnumC5413b.END_OBJECT) {
                String strMo3504T = c5412a.mo3504T();
                strMo3504T.getClass();
                if (strMo3504T.equals("totalSeconds")) {
                    numValueOf = Integer.valueOf(c5412a.mo3502M());
                } else if (strMo3504T.equals("id")) {
                    strMo3507a0 = c5412a.mo3507a0();
                } else {
                    c5412a.mo3512n0();
                }
            }
            c5412a.mo3511l();
            if (strMo3507a0 != null) {
                return ZoneId.of(strMo3507a0);
            }
            if (numValueOf != null) {
                return ZoneOffset.ofTotalSeconds(numValueOf.intValue());
            }
            throw new C13117u("Missing id or totalSeconds field; at path " + c5412a.mo3520x());
        }

        @Override // p610zc.AbstractC13102g0
        /* JADX INFO: renamed from: c */
        public final void mo2772c(C5414c c5414c, Object obj) throws IOException {
            ZoneId zoneId = (ZoneId) obj;
            if (zoneId instanceof ZoneOffset) {
                c5414c.mo3532e();
                c5414c.mo3535r("totalSeconds");
                c5414c.mo3524L(((ZoneOffset) zoneId).getTotalSeconds());
                c5414c.mo3534l();
                return;
            }
            c5414c.mo3532e();
            c5414c.mo3535r("id");
            c5414c.mo3527T(zoneId.getId());
            c5414c.mo3534l();
        }
    }

    /* JADX INFO: renamed from: cd.l$b */
    public class b implements InterfaceC13104h0 {
        @Override // p610zc.InterfaceC13104h0
        /* JADX INFO: renamed from: a */
        public final AbstractC13102g0 mo2773a(C13107k c13107k, C5130a c5130a) {
            Class rawType = c5130a.getRawType();
            if (!rawType.getName().startsWith("java.time.")) {
                return null;
            }
            if (rawType == Duration.class) {
                return C1659l.f6633a;
            }
            if (rawType == Instant.class) {
                return C1659l.f6634b;
            }
            if (rawType == LocalDate.class) {
                return C1659l.f6635c;
            }
            if (rawType == LocalTime.class) {
                return C1659l.f6636d;
            }
            if (rawType == LocalDateTime.class) {
                return C1659l.m3492b(c13107k);
            }
            if (rawType == MonthDay.class) {
                return C1659l.f6637e;
            }
            if (rawType == OffsetDateTime.class) {
                return new C1632c(1, c13107k.m22574g(ZoneOffset.class), C1659l.m3492b(c13107k)).m22565a();
            }
            if (rawType == OffsetTime.class) {
                C1656k c1656k = C1659l.f6633a;
                return new C1665n(c13107k.m22574g(LocalTime.class), c13107k.m22574g(ZoneOffset.class), 1).m22565a();
            }
            if (rawType == Period.class) {
                return C1659l.f6638f;
            }
            if (rawType == Year.class) {
                return C1659l.f6639g;
            }
            if (rawType == YearMonth.class) {
                return C1659l.f6640h;
            }
            if (rawType == ZoneId.class || rawType == ZoneOffset.class) {
                return C1659l.f6641i;
            }
            if (rawType == ZonedDateTime.class) {
                return new C1662m(C1659l.m3492b(c13107k), c13107k.m22574g(ZoneOffset.class), c13107k.m22574g(ZoneId.class), 0).m22565a();
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m3491a(Serializable serializable, String str, C5412a c5412a) {
        if (serializable != null) {
            return;
        }
        StringBuilder sbM8501r = AbstractC2834b.m8501r("Missing ", str, " field; at path ");
        sbM8501r.append(c5412a.mo3520x());
        throw new C13117u(sbM8501r.toString());
    }

    /* JADX INFO: renamed from: b */
    public static C13100f0 m3492b(C13107k c13107k) {
        return new C1665n(c13107k.m22574g(LocalDate.class), c13107k.m22574g(LocalTime.class), 0).m22565a();
    }
}
