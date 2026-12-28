package com.samsung.android.aidrawing.common.logging;

import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/logging/LoggerBase;", "Lcom/samsung/android/aidrawing/common/logging/Logger;", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public abstract class LoggerBase implements Logger {

    /* JADX INFO: renamed from: b */
    public final int f8667b;

    /* JADX INFO: renamed from: c */
    public final String f8668c;

    public LoggerBase(int i11, String str) {
        this.f8667b = i11;
        this.f8668c = str;
    }

    /* JADX INFO: renamed from: a */
    public final void m4850a(String msg, Object... objArr) throws IOException {
        AbstractC6405j.m14278f(msg, "msg");
        if (this.f8667b >= 4) {
            mo4848e(4, this.f8668c + " " + msg + " " + AbstractC7329l.m15671E(objArr, " ", null, null, null, 54), null);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m4851b(Exception throwable, String msg, Object... objArr) {
        AbstractC6405j.m14278f(throwable, "throwable");
        AbstractC6405j.m14278f(msg, "msg");
        if (this.f8667b >= 1) {
            mo4848e(1, this.f8668c + " " + msg + " " + AbstractC7329l.m15671E(objArr, " ", null, null, null, 54), throwable);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m4852c(String msg, Object... objArr) throws IOException {
        AbstractC6405j.m14278f(msg, "msg");
        if (this.f8667b >= 1) {
            mo4848e(1, this.f8668c + " " + msg + " " + AbstractC7329l.m15671E(objArr, " ", null, null, null, 54), null);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m4853d(String msg, Object... objArr) {
        AbstractC6405j.m14278f(msg, "msg");
        if (this.f8667b >= 3) {
            mo4848e(3, this.f8668c + " " + msg + " " + AbstractC7329l.m15671E(objArr, " ", null, null, null, 54), null);
        }
    }

    /* JADX INFO: renamed from: e */
    public abstract void mo4848e(int i11, String str, Throwable th2);

    /* JADX INFO: renamed from: f */
    public final void m4854f(String msg, Object... objArr) throws IOException {
        AbstractC6405j.m14278f(msg, "msg");
        if (this.f8667b >= 2) {
            mo4848e(2, this.f8668c + " " + msg + " " + AbstractC7329l.m15671E(objArr, " ", null, null, null, 54), null);
        }
    }
}
