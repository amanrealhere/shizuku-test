package com.samsung.android.aidrawing.common.utils;

import com.samsung.android.aidrawing.common.logging.Logger;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.app.smartcapture.baseutil.kotlin.CoroutineSwitcher;
import im.C5685a;
import kotlin.Metadata;
import p021ay.C0915p1;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/utils/AiDrawingKiller;", "", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class AiDrawingKiller {

    /* JADX INFO: renamed from: a */
    public static final AiDrawingKiller f8685a = new AiDrawingKiller();

    /* JADX INFO: renamed from: b */
    public static final LoggerBase f8686b;

    /* JADX INFO: renamed from: c */
    public static C0915p1 f8687c;

    static {
        Logger.f8663a.getClass();
        f8686b = Logger.Companion.m4849a("AiDrawingKiller");
    }

    private AiDrawingKiller() {
    }

    /* JADX INFO: renamed from: a */
    public static void m4867a() {
        if (f8687c == null) {
            f8687c = CoroutineSwitcher.Chain.m6489e(CoroutineSwitcher.m6487a(CoroutineSwitcher.f13150a).m6492d(new AiDrawingKiller$startEventCollector$1(2, null)), null, new C5685a(29), 7);
        }
    }
}
