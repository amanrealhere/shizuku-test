package com.samsung.android.app.smartcapture.baseutil.cloud.scsp.control;

import android.content.Context;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/cloud/scsp/control/ScspResourceDownloadChecker;", "", "Companion", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ScspResourceDownloadChecker {

    /* JADX INFO: renamed from: a */
    public final Context f12917a;

    /* JADX INFO: renamed from: b */
    public final long f12918b;

    @Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/cloud/scsp/control/ScspResourceDownloadChecker$Companion;", "", "<init>", "()V", "TAG", "", "KEY_LAST_SCSP_SERVICE_REQUEST_TIME", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
    }

    public ScspResourceDownloadChecker(Context context) {
        AbstractC6405j.m14278f(context, "context");
        this.f12917a = context;
        this.f12918b = TimeUnit.DAYS.toMillis(1L);
    }
}
