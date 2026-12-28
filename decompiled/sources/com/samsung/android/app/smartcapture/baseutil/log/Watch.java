package com.samsung.android.app.smartcapture.baseutil.log;

import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b&\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/log/Watch;", "", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public abstract class Watch {

    /* JADX INFO: renamed from: a */
    public final Logger f13214a;

    /* JADX INFO: renamed from: b */
    public final long f13215b;

    public Watch(Logger log) {
        AbstractC6405j.m14278f(log, "log");
        this.f13214a = log;
        this.f13215b = System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: a */
    public final void m6519a(String msg) {
        AbstractC6405j.m14278f(msg, "msg");
        this.f13214a.mo6511c(msg + " " + (System.currentTimeMillis() - this.f13215b) + " " + ((MilliWatch) this).f13206c, new Object[0]);
    }
}
