package cd;

import com.samsung.android.visual.p074ai.sdkcommon.image.ImageConst;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.OffsetTime;
import java.time.ZoneOffset;
import p193hd.C5412a;
import p193hd.C5414c;
import p193hd.EnumC5413b;
import p610zc.AbstractC13102g0;

/* JADX INFO: renamed from: cd.n */
/* JADX INFO: loaded from: classes.dex */
public final class C1665n extends AbstractC13102g0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6655a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC13102g0 f6656b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC13102g0 f6657c;

    public /* synthetic */ C1665n(AbstractC13102g0 abstractC13102g0, AbstractC13102g0 abstractC13102g1, int i11) {
        this.f6655a = i11;
        this.f6656b = abstractC13102g0;
        this.f6657c = abstractC13102g1;
    }

    @Override // p610zc.AbstractC13102g0
    /* JADX INFO: renamed from: b */
    public final Object mo2771b(C5412a c5412a) throws IOException {
        int i11 = this.f6655a;
        AbstractC13102g0 abstractC13102g0 = this.f6657c;
        AbstractC13102g0 abstractC13102g1 = this.f6656b;
        LocalDate localDate = null;
        LocalTime localTime = null;
        switch (i11) {
            case 0:
                c5412a.mo3508d();
                LocalTime localTime2 = null;
                while (c5412a.mo3509g0() != EnumC5413b.END_OBJECT) {
                    String strMo3504T = c5412a.mo3504T();
                    strMo3504T.getClass();
                    if (strMo3504T.equals("date")) {
                        localDate = (LocalDate) abstractC13102g1.mo2771b(c5412a);
                    } else if (strMo3504T.equals(ImageConst.KEY_PARAM_TIME)) {
                        localTime2 = (LocalTime) abstractC13102g0.mo2771b(c5412a);
                    } else {
                        c5412a.mo3512n0();
                    }
                }
                c5412a.mo3511l();
                C1659l.m3491a(localDate, "date", c5412a);
                C1659l.m3491a(localTime2, ImageConst.KEY_PARAM_TIME, c5412a);
                return LocalDateTime.of(localDate, localTime2);
            default:
                c5412a.mo3508d();
                ZoneOffset zoneOffset = null;
                while (c5412a.mo3509g0() != EnumC5413b.END_OBJECT) {
                    String strMo3504T2 = c5412a.mo3504T();
                    strMo3504T2.getClass();
                    if (strMo3504T2.equals("offset")) {
                        zoneOffset = (ZoneOffset) abstractC13102g0.mo2771b(c5412a);
                    } else if (strMo3504T2.equals(ImageConst.KEY_PARAM_TIME)) {
                        localTime = (LocalTime) abstractC13102g1.mo2771b(c5412a);
                    } else {
                        c5412a.mo3512n0();
                    }
                }
                c5412a.mo3511l();
                C1659l.m3491a(localTime, ImageConst.KEY_PARAM_TIME, c5412a);
                C1659l.m3491a(zoneOffset, "offset", c5412a);
                return OffsetTime.of(localTime, zoneOffset);
        }
    }

    @Override // p610zc.AbstractC13102g0
    /* JADX INFO: renamed from: c */
    public final void mo2772c(C5414c c5414c, Object obj) throws IOException {
        switch (this.f6655a) {
            case 0:
                LocalDateTime localDateTime = (LocalDateTime) obj;
                c5414c.mo3532e();
                c5414c.mo3535r("date");
                this.f6656b.mo2772c(c5414c, localDateTime.toLocalDate());
                c5414c.mo3535r(ImageConst.KEY_PARAM_TIME);
                this.f6657c.mo2772c(c5414c, localDateTime.toLocalTime());
                c5414c.mo3534l();
                break;
            default:
                OffsetTime offsetTime = (OffsetTime) obj;
                c5414c.mo3532e();
                c5414c.mo3535r(ImageConst.KEY_PARAM_TIME);
                this.f6656b.mo2772c(c5414c, offsetTime.toLocalTime());
                c5414c.mo3535r("offset");
                this.f6657c.mo2772c(c5414c, offsetTime.getOffset());
                c5414c.mo3534l();
                break;
        }
    }
}
