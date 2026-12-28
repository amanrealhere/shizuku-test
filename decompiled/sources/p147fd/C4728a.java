package p147fd;

import gd.C5130a;
import java.io.IOException;
import java.sql.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.TimeZone;
import p193hd.C5412a;
import p193hd.C5414c;
import p193hd.EnumC5413b;
import p610zc.AbstractC13102g0;
import p610zc.C13107k;
import p610zc.C13117u;
import p610zc.InterfaceC13104h0;

/* JADX INFO: renamed from: fd.a */
/* JADX INFO: loaded from: classes.dex */
public final class C4728a extends AbstractC13102g0 {

    /* JADX INFO: renamed from: b */
    public static final a f23067b = new a();

    /* JADX INFO: renamed from: a */
    public final SimpleDateFormat f23068a;

    /* JADX INFO: renamed from: fd.a$a */
    public class a implements InterfaceC13104h0 {
        @Override // p610zc.InterfaceC13104h0
        /* JADX INFO: renamed from: a */
        public final AbstractC13102g0 mo2773a(C13107k c13107k, C5130a c5130a) {
            if (c5130a.getRawType() == Date.class) {
                return new C4728a(0);
            }
            return null;
        }
    }

    public /* synthetic */ C4728a(int i11) {
        this();
    }

    @Override // p610zc.AbstractC13102g0
    /* JADX INFO: renamed from: b */
    public final Object mo2771b(C5412a c5412a) throws IOException {
        Date date;
        if (c5412a.mo3509g0() == EnumC5413b.NULL) {
            c5412a.mo3505W();
            return null;
        }
        String strMo3507a0 = c5412a.mo3507a0();
        synchronized (this) {
            TimeZone timeZone = this.f23068a.getTimeZone();
            try {
                try {
                    date = new Date(this.f23068a.parse(strMo3507a0).getTime());
                    this.f23068a.setTimeZone(timeZone);
                } catch (ParseException e2) {
                    throw new C13117u("Failed parsing '" + strMo3507a0 + "' as SQL Date; at path " + c5412a.mo3520x(), e2);
                }
            } catch (Throwable th2) {
                this.f23068a.setTimeZone(timeZone);
                throw th2;
            }
        }
        return date;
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
        synchronized (this) {
            str = this.f23068a.format((java.util.Date) date);
        }
        c5414c.mo3527T(str);
    }

    private C4728a() {
        this.f23068a = new SimpleDateFormat("MMM d, yyyy");
    }
}
