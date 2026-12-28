package com.samsung.android.app.smartcapture.baseutil.log;

import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/log/MilliWatch;", "Lcom/samsung/android/app/smartcapture/baseutil/log/Watch;", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class MilliWatch extends Watch {

    /* JADX INFO: renamed from: c */
    public final String f13206c;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MilliWatch() {
        this(Logger.Companion.f13202c);
        Logger.f13199a.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MilliWatch(Logger log) {
        super(log);
        AbstractC6405j.m14278f(log, "log");
        this.f13206c = "ms";
    }
}
