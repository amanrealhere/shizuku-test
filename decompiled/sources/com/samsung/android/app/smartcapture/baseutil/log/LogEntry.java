package com.samsung.android.app.smartcapture.baseutil.log;

import com.samsung.android.ocr.AbstractC2834b;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/log/LogEntry;", "", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class LogEntry {

    /* JADX INFO: renamed from: a */
    public final long f13194a;

    /* JADX INFO: renamed from: b */
    public final int f13195b;

    /* JADX INFO: renamed from: c */
    public final String f13196c;

    /* JADX INFO: renamed from: d */
    public final String f13197d;

    /* JADX INFO: renamed from: e */
    public final Throwable f13198e;

    public LogEntry(long j11, int i11, String tag, String message, Throwable th2) {
        AbstractC6405j.m14278f(tag, "tag");
        AbstractC6405j.m14278f(message, "message");
        this.f13194a = j11;
        this.f13195b = i11;
        this.f13196c = tag;
        this.f13197d = message;
        this.f13198e = th2;
    }

    /* JADX INFO: renamed from: a */
    public final String m6508a() {
        String str;
        String strM8492i;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.getDefault());
        int i11 = this.f13195b;
        if (i11 == 1) {
            str = "ERROR";
        } else if (i11 == 2) {
            str = "WARN";
        } else if (i11 != 3) {
            str = i11 != 4 ? "UNKNOWN" : "DEBUG";
        } else {
            str = "INFO";
        }
        Throwable th2 = this.f13198e;
        if (th2 == null || (strM8492i = AbstractC2834b.m8492i("\n", android.util.Log.getStackTraceString(th2))) == null) {
            strM8492i = "";
        }
        return simpleDateFormat.format(new Date(this.f13194a)) + " [" + str + "] " + this.f13197d + strM8492i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LogEntry)) {
            return false;
        }
        LogEntry logEntry = (LogEntry) obj;
        return this.f13194a == logEntry.f13194a && this.f13195b == logEntry.f13195b && AbstractC6405j.m14274b(this.f13196c, logEntry.f13196c) && AbstractC6405j.m14274b(this.f13197d, logEntry.f13197d) && AbstractC6405j.m14274b(this.f13198e, logEntry.f13198e);
    }

    public final int hashCode() {
        int iM14159c = AbstractC6317a.m14159c(AbstractC6317a.m14159c(AbstractC2834b.m8485b(this.f13195b, Long.hashCode(this.f13194a) * 31, 31), 31, this.f13196c), 31, this.f13197d);
        Throwable th2 = this.f13198e;
        return iM14159c + (th2 == null ? 0 : th2.hashCode());
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("LogEntry(timestamp=");
        sb2.append(this.f13194a);
        sb2.append(", level=");
        sb2.append(this.f13195b);
        AbstractC0073a.m146B(sb2, ", tag=", this.f13196c, ", message=", this.f13197d);
        sb2.append(", throwable=");
        sb2.append(this.f13198e);
        sb2.append(")");
        return sb2.toString();
    }
}
