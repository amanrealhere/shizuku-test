package cd;

import bd.AbstractC1113i;
import com.samsung.android.ocr.AbstractC2834b;
import java.io.IOException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import java.util.Objects;
import java.util.TimeZone;
import p092dd.AbstractC3989a;
import p193hd.C5412a;
import p193hd.C5414c;
import p193hd.EnumC5413b;
import p610zc.AbstractC13102g0;
import p610zc.C13117u;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: cd.h */
/* JADX INFO: loaded from: classes.dex */
public final class C1647h extends AbstractC13102g0 {

    /* JADX INFO: renamed from: c */
    public static final C1638e f6607c = new C1638e();

    /* JADX INFO: renamed from: a */
    public final AbstractC1644g f6608a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f6609b;

    public C1647h(AbstractC1644g abstractC1644g, int i11, int i12) {
        String str;
        String str2;
        ArrayList arrayList = new ArrayList();
        this.f6609b = arrayList;
        Objects.requireNonNull(abstractC1644g);
        this.f6608a = abstractC1644g;
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(i11, i12, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(i11, i12));
        }
        if (AbstractC1113i.f4954a >= 9) {
            StringBuilder sb2 = new StringBuilder();
            if (i11 == 0) {
                str = "EEEE, MMMM d, yyyy";
            } else if (i11 == 1) {
                str = "MMMM d, yyyy";
            } else if (i11 == 2) {
                str = "MMM d, yyyy";
            } else {
                if (i11 != 3) {
                    throw new IllegalArgumentException(AbstractC8471a.m17545f(i11, "Unknown DateFormat style: "));
                }
                str = "M/d/yy";
            }
            sb2.append(str);
            sb2.append(" ");
            if (i12 == 0 || i12 == 1) {
                str2 = "h:mm:ss a z";
            } else if (i12 == 2) {
                str2 = "h:mm:ss a";
            } else {
                if (i12 != 3) {
                    throw new IllegalArgumentException(AbstractC8471a.m17545f(i12, "Unknown DateFormat style: "));
                }
                str2 = "h:mm a";
            }
            sb2.append(str2);
            arrayList.add(new SimpleDateFormat(sb2.toString(), locale));
        }
    }

    @Override // p610zc.AbstractC13102g0
    /* JADX INFO: renamed from: b */
    public final Object mo2771b(C5412a c5412a) throws IOException {
        Date dateM11436b;
        if (c5412a.mo3509g0() == EnumC5413b.NULL) {
            c5412a.mo3505W();
            return null;
        }
        String strMo3507a0 = c5412a.mo3507a0();
        synchronized (this.f6609b) {
            try {
                for (DateFormat dateFormat : this.f6609b) {
                    TimeZone timeZone = dateFormat.getTimeZone();
                    try {
                        try {
                            dateM11436b = dateFormat.parse(strMo3507a0);
                            dateFormat.setTimeZone(timeZone);
                        } catch (Throwable th2) {
                            dateFormat.setTimeZone(timeZone);
                            throw th2;
                        }
                    } catch (ParseException unused) {
                        dateFormat.setTimeZone(timeZone);
                    }
                }
                try {
                    dateM11436b = AbstractC3989a.m11436b(strMo3507a0, new ParsePosition(0));
                } catch (ParseException e2) {
                    StringBuilder sbM8501r = AbstractC2834b.m8501r("Failed parsing '", strMo3507a0, "' as Date; at path ");
                    sbM8501r.append(c5412a.mo3520x());
                    throw new C13117u(sbM8501r.toString(), e2);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return this.f6608a.mo3485a(dateM11436b);
    }

    @Override // p610zc.AbstractC13102g0
    /* JADX INFO: renamed from: c */
    public final void mo2772c(C5414c c5414c, Object obj) throws IOException {
        String str;
        Date date = (Date) obj;
        if (date == null) {
            c5414c.mo3536t();
            return;
        }
        DateFormat dateFormat = (DateFormat) this.f6609b.get(0);
        synchronized (this.f6609b) {
            str = dateFormat.format(date);
        }
        c5414c.mo3527T(str);
    }

    public final String toString() {
        DateFormat dateFormat = (DateFormat) this.f6609b.get(0);
        if (dateFormat instanceof SimpleDateFormat) {
            return "DefaultDateTypeAdapter(" + ((SimpleDateFormat) dateFormat).toPattern() + ')';
        }
        return "DefaultDateTypeAdapter(" + dateFormat.getClass().getSimpleName() + ')';
    }
}
