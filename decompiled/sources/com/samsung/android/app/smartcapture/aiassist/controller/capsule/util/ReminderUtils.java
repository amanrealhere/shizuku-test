package com.samsung.android.app.smartcapture.aiassist.controller.capsule.util;

import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZoneOffset;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/util/ReminderUtils;", "", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ReminderUtils {

    /* JADX INFO: renamed from: a */
    public static final ReminderUtils f11285a = new ReminderUtils();

    static {
        Logger.f13199a.getClass();
        Logger.Companion.m6513b("ReminderUtils");
    }

    private ReminderUtils() {
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.time.LocalDateTime] */
    /* JADX INFO: renamed from: a */
    public static long m5812a(long j11, boolean z9) {
        return z9 ? Instant.ofEpochMilli(j11).atZone(ZoneId.systemDefault()).toLocalDate().atStartOfDay(ZoneOffset.UTC).toInstant().toEpochMilli() : Instant.ofEpochMilli(j11).atZone(ZoneOffset.UTC).toLocalDateTime().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }
}
