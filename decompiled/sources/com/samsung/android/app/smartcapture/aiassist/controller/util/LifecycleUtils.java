package com.samsung.android.app.smartcapture.aiassist.controller.util;

import androidx.lifecycle.AbstractC0568v0;
import androidx.lifecycle.LifecycleOwner;
import com.samsung.android.app.smartcapture.aiassist.controller.AiAssistSmartSelectActivity;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import p021ay.AbstractC0878d0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/util/LifecycleUtils;", "", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class LifecycleUtils {

    /* JADX INFO: renamed from: a */
    public static final LifecycleUtils f11909a = new LifecycleUtils();

    private LifecycleUtils() {
    }

    /* JADX INFO: renamed from: a */
    public static void m5953a(AiAssistSmartSelectActivity aiAssistSmartSelectActivity, Function2 function2) {
        AbstractC0878d0.m2345C(AbstractC0568v0.m1521f(aiAssistSmartSelectActivity), null, null, new LifecycleUtils$repeatOnCreated$1(aiAssistSmartSelectActivity, function2, null), 3);
    }

    /* JADX INFO: renamed from: b */
    public static void m5954b(LifecycleOwner lifecycleOwner, Function2 function2) {
        AbstractC6405j.m14278f(lifecycleOwner, "<this>");
        AbstractC0878d0.m2345C(AbstractC0568v0.m1521f(lifecycleOwner), null, null, new LifecycleUtils$repeatOnStarted$1(lifecycleOwner, function2, null), 3);
    }
}
