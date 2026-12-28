package com.samsung.android.aidrawing.common.utils;

import com.samsung.android.aidrawing.common.logging.Logger;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b&\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/utils/Watch;", "", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public abstract class Watch {

    /* JADX INFO: renamed from: a */
    public final Logger f8746a;

    /* JADX INFO: renamed from: b */
    public final long f8747b;

    public Watch(Logger log) {
        AbstractC6405j.m14278f(log, "log");
        this.f8746a = log;
        this.f8747b = System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: a */
    public final void m4904a(String msg) {
        AbstractC6405j.m14278f(msg, "msg");
        ((LoggerBase) this.f8746a).m4853d(msg + " " + (System.currentTimeMillis() - this.f8747b) + " " + ((MilliWatch) this).f8738c, new Object[0]);
    }
}
