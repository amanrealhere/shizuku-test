package p430rr;

import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.Logger;
import p403qr.AbstractC8618d;
import p403qr.C8615c0;
import p403qr.C8628g0;
import p403qr.EnumC8611b0;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: rr.q */
/* JADX INFO: loaded from: classes2.dex */
public final class C9084q {

    /* JADX INFO: renamed from: c */
    public static final Logger f37664c = Logger.getLogger(AbstractC8618d.class.getName());

    /* JADX INFO: renamed from: a */
    public final Object f37665a = new Object();

    /* JADX INFO: renamed from: b */
    public final C8628g0 f37666b;

    public C9084q(C8628g0 c8628g0, long j11, String str) {
        AbstractC12580pf.m22112i(str, "description");
        this.f37666b = c8628g0;
        String strConcat = str.concat(" created");
        EnumC8611b0 enumC8611b0 = EnumC8611b0.CT_INFO;
        AbstractC12580pf.m22112i(strConcat, "description");
        AbstractC12580pf.m22112i(enumC8611b0, "severity");
        m18395b(new C8615c0(strConcat, enumC8611b0, j11, null));
    }

    /* JADX INFO: renamed from: a */
    public static void m18394a(C8628g0 c8628g0, Level level, String str) {
        Logger logger = f37664c;
        if (logger.isLoggable(level)) {
            LogRecord logRecord = new LogRecord(level, "[" + c8628g0 + "] " + str);
            logRecord.setLoggerName(logger.getName());
            logRecord.setSourceClassName(logger.getName());
            logRecord.setSourceMethodName("log");
            logger.log(logRecord);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m18395b(C8615c0 c8615c0) {
        Level level;
        int i11 = AbstractC9077p.f37651a[c8615c0.f36314b.ordinal()];
        if (i11 != 1) {
            level = i11 != 2 ? Level.FINEST : Level.FINER;
        } else {
            level = Level.FINE;
        }
        synchronized (this.f37665a) {
        }
        m18394a(this.f37666b, level, c8615c0.f36313a);
    }
}
