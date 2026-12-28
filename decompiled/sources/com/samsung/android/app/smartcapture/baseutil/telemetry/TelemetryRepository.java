package com.samsung.android.app.smartcapture.baseutil.telemetry;

import com.samsung.android.app.smartcapture.baseutil.developermenu.ConfigurationRepository;
import kotlin.Metadata;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p131ey.AbstractC4374e1;
import p131ey.C4371d1;
import p203hy.C5518c;
import p252jy.C6237f;
import p252jy.ExecutorC6236e;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/telemetry/TelemetryRepository;", "", "<init>", "()V", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class TelemetryRepository {

    /* JADX INFO: renamed from: a */
    public static final TelemetryRepository f13428a = new TelemetryRepository();

    /* JADX INFO: renamed from: b */
    public static final C4371d1 f13429b = AbstractC4374e1.m11835b(50, 0, null, 6);

    /* JADX INFO: renamed from: c */
    public static final C5518c f13430c;

    static {
        C6237f c6237f = AbstractC0899k0.f3948a;
        f13430c = AbstractC0878d0.m2361c(ExecutorC6236e.f27668c);
    }

    private TelemetryRepository() {
    }

    /* JADX INFO: renamed from: a */
    public static void m6702a(TelemetryData telemetryData) {
        ConfigurationRepository.f12930a.getClass();
        if (ConfigurationRepository.m6266d().m6776Q().m6888F0()) {
            AbstractC0878d0.m2345C(f13430c, null, null, new TelemetryRepository$sendData$1(telemetryData, null), 3);
        }
    }
}
