package com.samsung.android.aidrawing.common.rune;

import com.samsung.android.aidrawing.common.utils.DeviceUtils;
import com.samsung.android.feature.SemFloatingFeature;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/rune/AiDrawingRune;", "", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class AiDrawingRune {

    /* JADX INFO: renamed from: a */
    public static final AiDrawingRune f8676a = new AiDrawingRune();

    /* JADX INFO: renamed from: b */
    public static final boolean f8677b;

    /* JADX INFO: renamed from: c */
    public static final boolean f8678c;

    /* JADX INFO: renamed from: d */
    public static final boolean f8679d;

    /* JADX INFO: renamed from: e */
    public static final boolean f8680e;

    /* JADX INFO: renamed from: f */
    public static final boolean f8681f;

    static {
        AiDrawingRune$Build$VERSION.f8682a.getClass();
        boolean z9 = (AiDrawingRune$Build$VERSION.m4859a() >= 150500) && !SemFloatingFeature.getInstance().getBoolean("SEC_FLOATING_FEATURE_COMMON_DISABLE_NATIVE_AI");
        f8677b = z9;
        DeviceUtils.f8709a.getClass();
        f8678c = "CN".equalsIgnoreCase(DeviceUtils.f8711c);
        f8679d = z9;
        f8680e = SemFloatingFeature.getInstance().getInt("SEC_FLOATING_FEATURE_FRAMEWORK_CONFIG_SPEN_VERSION") > 0;
        f8681f = SemFloatingFeature.getInstance().getString("SEC_FLOATING_FEATURE_COMMON_CONFIG_AI_VERSION").compareTo("20251") < 0;
    }

    private AiDrawingRune() {
    }
}
