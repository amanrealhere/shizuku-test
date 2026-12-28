package com.samsung.android.app.smartcapture.baseutil.log;

import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/log/LoggerBase;", "Lcom/samsung/android/app/smartcapture/baseutil/log/Logger;", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public abstract class LoggerBase implements Logger {

    /* JADX INFO: renamed from: b */
    public final int f13204b;

    /* JADX INFO: renamed from: c */
    public final String f13205c;

    public LoggerBase(int i11, String tag) {
        AbstractC6405j.m14278f(tag, "tag");
        this.f13204b = i11;
        this.f13205c = tag;
    }

    @Override // com.samsung.android.app.smartcapture.baseutil.log.Logger
    /* JADX INFO: renamed from: a */
    public final void mo6509a(String msg, Object... objArr) {
        AbstractC6405j.m14278f(msg, "msg");
        if (this.f13204b >= 2) {
            mo6496f(2, null, this.f13205c + " " + msg + " " + AbstractC7329l.m15671E(objArr, " ", null, null, null, 54));
        }
    }

    @Override // com.samsung.android.app.smartcapture.baseutil.log.Logger
    /* JADX INFO: renamed from: b */
    public final void mo6510b(String msg, Object... objArr) {
        AbstractC6405j.m14278f(msg, "msg");
        if (this.f13204b >= 1) {
            mo6496f(1, null, this.f13205c + " " + msg + " " + AbstractC7329l.m15671E(objArr, " ", null, null, null, 54));
        }
    }

    @Override // com.samsung.android.app.smartcapture.baseutil.log.Logger
    /* JADX INFO: renamed from: c */
    public final void mo6511c(String msg, Object... objArr) {
        AbstractC6405j.m14278f(msg, "msg");
        if (this.f13204b >= 3) {
            mo6496f(3, null, this.f13205c + " " + msg + " " + AbstractC7329l.m15671E(objArr, " ", null, null, null, 54));
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m6514d(String msg, Object... objArr) {
        AbstractC6405j.m14278f(msg, "msg");
        if (this.f13204b >= 4) {
            mo6496f(4, null, this.f13205c + " " + msg + " " + AbstractC7329l.m15671E(objArr, " ", null, null, null, 54));
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m6515e(Exception exc, String msg, Object... objArr) throws IOException {
        AbstractC6405j.m14278f(msg, "msg");
        if (this.f13204b >= 1) {
            mo6496f(1, exc, this.f13205c + " " + msg + " " + AbstractC7329l.m15671E(objArr, " ", null, null, null, 54));
        }
    }

    /* JADX INFO: renamed from: f */
    public abstract void mo6496f(int i11, Exception exc, String str);
}
