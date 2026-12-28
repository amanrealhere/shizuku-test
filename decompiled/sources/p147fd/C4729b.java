package p147fd;

import gd.C5130a;
import java.io.IOException;
import java.sql.Time;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;
import p193hd.C5412a;
import p193hd.C5414c;
import p193hd.EnumC5413b;
import p610zc.AbstractC13102g0;
import p610zc.C13107k;
import p610zc.C13117u;
import p610zc.InterfaceC13104h0;

/* JADX INFO: renamed from: fd.b */
/* JADX INFO: loaded from: classes.dex */
public final class C4729b extends AbstractC13102g0 {

    /* JADX INFO: renamed from: b */
    public static final a f23069b = new a();

    /* JADX INFO: renamed from: a */
    public final SimpleDateFormat f23070a;

    /* JADX INFO: renamed from: fd.b$a */
    public class a implements InterfaceC13104h0 {
        @Override // p610zc.InterfaceC13104h0
        /* JADX INFO: renamed from: a */
        public final AbstractC13102g0 mo2773a(C13107k c13107k, C5130a c5130a) {
            if (c5130a.getRawType() == Time.class) {
                return new C4729b(0);
            }
            return null;
        }
    }

    public /* synthetic */ C4729b(int i11) {
        this();
    }

    @Override // p610zc.AbstractC13102g0
    /* JADX INFO: renamed from: b */
    public final Object mo2771b(C5412a c5412a) throws IOException {
        Time time;
        if (c5412a.mo3509g0() == EnumC5413b.NULL) {
            c5412a.mo3505W();
            return null;
        }
        String strMo3507a0 = c5412a.mo3507a0();
        synchronized (this) {
            TimeZone timeZone = this.f23070a.getTimeZone();
            try {
                try {
                    time = new Time(this.f23070a.parse(strMo3507a0).getTime());
                    this.f23070a.setTimeZone(timeZone);
                } catch (ParseException e2) {
                    throw new C13117u("Failed parsing '" + strMo3507a0 + "' as SQL Time; at path " + c5412a.mo3520x(), e2);
                }
            } catch (Throwable th2) {
                this.f23070a.setTimeZone(timeZone);
                throw th2;
            }
        }
        return time;
    }

    @Override // p610zc.AbstractC13102g0
    /* JADX INFO: renamed from: c */
    public final void mo2772c(C5414c c5414c, Object obj) throws IOException {
        String str;
        Time time = (Time) obj;
        if (time == null) {
            c5414c.mo3536t();
            return;
        }
        synchronized (this) {
            str = this.f23070a.format((Date) time);
        }
        c5414c.mo3527T(str);
    }

    private C4729b() {
        this.f23070a = new SimpleDateFormat("hh:mm:ss a");
    }
}
