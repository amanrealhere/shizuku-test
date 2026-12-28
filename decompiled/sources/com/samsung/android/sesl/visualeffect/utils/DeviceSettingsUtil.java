package com.samsung.android.sesl.visualeffect.utils;

import android.content.Context;
import android.database.ContentObserver;
import android.provider.Settings;
import android.util.Log;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/sesl/visualeffect/utils/DeviceSettingsUtil;", "", "<init>", "()V", "Companion", "sesl-visualeffect-INTERNAL-2.1.10_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class DeviceSettingsUtil {
    public static final String REDUCE_ANIMATION = "remove_animations";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "DeviceSettingsUtil";

    @Metadata(m14255d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ\u0018\u0010\u0010\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m14256d2 = {"Lcom/samsung/android/sesl/visualeffect/utils/DeviceSettingsUtil$Companion;", "", "<init>", "()V", "TAG", "", "REDUCE_ANIMATION", "isBlockedByReduceAnimations", "", "context", "Landroid/content/Context;", "isBlockedByAnimatorDurationScale", "registerSettingChangeListener", "", "listener", "Landroid/database/ContentObserver;", "unregisterAODChangeListener", "sesl-visualeffect-INTERNAL-2.1.10_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean isBlockedByAnimatorDurationScale(Context context) {
            AbstractC6405j.m14278f(context, "context");
            float f11 = Settings.System.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f);
            Log.i(DeviceSettingsUtil.TAG, "isBlockedByAnimatorDurationScale duration: " + f11);
            return Float.compare(f11, 0.0f) == 0;
        }

        public final boolean isBlockedByReduceAnimations(Context context) {
            AbstractC6405j.m14278f(context, "context");
            boolean z9 = Settings.System.getInt(context.getContentResolver(), DeviceSettingsUtil.REDUCE_ANIMATION, 0) == 1;
            Log.i(DeviceSettingsUtil.TAG, "isBlockedByReduceAnimations: " + z9);
            return z9;
        }

        public final void registerSettingChangeListener(Context context, ContentObserver listener) {
            AbstractC6405j.m14278f(context, "context");
            if (listener != null) {
                try {
                    context.getContentResolver().registerContentObserver(Settings.System.getUriFor(DeviceSettingsUtil.REDUCE_ANIMATION), false, listener);
                } catch (Exception e2) {
                    Log.w(DeviceSettingsUtil.TAG, "fail to register setting change listener: " + e2.getMessage());
                    return;
                }
            }
            if (listener != null) {
                context.getContentResolver().registerContentObserver(Settings.System.getUriFor("animator_duration_scale"), false, listener);
            }
        }

        public final void unregisterAODChangeListener(Context context, ContentObserver listener) {
            AbstractC6405j.m14278f(context, "context");
            if (listener == null) {
                return;
            }
            context.getContentResolver().unregisterContentObserver(listener);
        }

        private Companion() {
        }
    }
}
