package com.samsung.android.app.smartcapture.baseutil.log;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003À\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/log/Logger;", "", "Companion", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public interface Logger {

    /* JADX INFO: renamed from: a */
    public static final Companion f13199a = Companion.f13200a;

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/log/Logger$Companion;", "", "<init>", "()V", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ Companion f13200a = new Companion();

        /* JADX INFO: renamed from: b */
        public static final int f13201b = 3;

        /* JADX INFO: renamed from: c */
        public static final LoggerBase f13202c = m6513b("");

        /* JADX INFO: renamed from: d */
        public static final int f13203d = 3;

        private Companion() {
        }

        /* JADX INFO: renamed from: a */
        public static FileLogger m6512a(Companion companion, Context context, String str) {
            companion.getClass();
            AbstractC6405j.m14278f(context, "context");
            FileLogger.f13185l.getClass();
            return new FileLogger(context, f13201b, str);
        }

        /* JADX INFO: renamed from: b */
        public static LoggerBase m6513b(String tag) {
            AbstractC6405j.m14278f(tag, "tag");
            int i11 = f13203d;
            int i12 = f13201b;
            return i11 == 3 ? new HoneyLogger(i12, tag) : new PrintLogger(i12, tag);
        }
    }

    /* JADX INFO: renamed from: a */
    void mo6509a(String str, Object... objArr);

    /* JADX INFO: renamed from: b */
    void mo6510b(String str, Object... objArr);

    /* JADX INFO: renamed from: c */
    void mo6511c(String str, Object... objArr);
}
