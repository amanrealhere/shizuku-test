package com.samsung.android.app.smartcapture.aiassist.receiver;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.app.KeyguardManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.logging.SALoggingHelper;
import com.samsung.android.app.smartcapture.aiassist.p061vi.AiSelectAnimator;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.baseutil.view.ViewHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p526wg.C11450b;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/receiver/SmartSelectCloseReceiver;", "Landroid/content/BroadcastReceiver;", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class SmartSelectCloseReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    public final C11450b f12154a;

    /* JADX INFO: renamed from: b */
    public final LoggerBase f12155b;

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/receiver/SmartSelectCloseReceiver$Companion;", "", "<init>", "()V", "KEY_SHOWING", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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

    public SmartSelectCloseReceiver(C11450b c11450b) {
        this.f12154a = c11450b;
        Logger.f13199a.getClass();
        this.f12155b = Logger.Companion.m6513b("SmartSelectCloseReceiver");
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(intent, "intent");
        String action = intent.getAction();
        String stringExtra = intent.getStringExtra("reason");
        this.f12155b.mo6511c(AbstractC0073a.m162n("BroadcastReceiver onReceive() : action : ", action, ", reason : ", stringExtra), new Object[0]);
        boolean zM14274b = AbstractC6405j.m14274b(action, "android.intent.action.CLOSE_SYSTEM_DIALOGS");
        final C11450b callback = this.f12154a;
        if ((zM14274b && AbstractC6405j.m14274b(stringExtra, "homekey")) || AbstractC6405j.m14274b(action, "com.samsung.sec.android.clockpackage.alarm.ALARM_ALERT") || AbstractC6405j.m14274b(action, "com.samsung.android.app.smartcapture.SMART_SELECT_CROP_MODE_FINISHED") || AbstractC6405j.m14274b(action, "com.samsung.android.intent.action.WRITING_TOOLKIT_ACTION") || (AbstractC6405j.m14274b(action, "com.samsung.settings.action.talkback_toggled") && DeviceUtils.m6345v0(context))) {
            if (AbstractC6405j.m14274b(stringExtra, "homekey") || AbstractC6405j.m14274b(stringExtra, "recentapps")) {
                SALoggingHelper.f11980a.getClass();
                SALoggingHelper.f11982c = "Home and recent";
            }
            callback.invoke(Boolean.FALSE);
            return;
        }
        if ((AbstractC6405j.m14274b(action, "android.intent.action.CLOSE_SYSTEM_DIALOGS") && AbstractC6405j.m14274b(stringExtra, "recentapps")) || AbstractC6405j.m14274b(action, "com.samsung.android.action.START_DOCK_OR_HOME") || AbstractC6405j.m14274b(action, "com.sec.android.intent.action.AIR_BUTTON") || AbstractC6405j.m14274b(action, "android.intent.action.SCREEN_OFF") || AbstractC6405j.m14274b(action, "com.samsung.android.launcher.TASKBAR_PERFORMED")) {
            if (AbstractC6405j.m14274b(stringExtra, "homekey") || AbstractC6405j.m14274b(stringExtra, "recentapps")) {
                SALoggingHelper.f11980a.getClass();
                SALoggingHelper.f11982c = "Home and recent";
            }
            callback.invoke(Boolean.TRUE);
            return;
        }
        if (AbstractC6405j.m14274b(action, "com.samsung.keyguard.KEYGUARD_STATE_UPDATE")) {
            boolean booleanExtra = intent.getBooleanExtra("showing", false);
            Object systemService = context.getSystemService("keyguard");
            AbstractC6405j.m14276d(systemService, "null cannot be cast to non-null type android.app.KeyguardManager");
            KeyguardManager keyguardManager = (KeyguardManager) systemService;
            if (booleanExtra && keyguardManager.isDeviceLocked()) {
                if (AbstractC6405j.m14274b(stringExtra, "homekey") || AbstractC6405j.m14274b(stringExtra, "recentapps")) {
                    SALoggingHelper.f11980a.getClass();
                    SALoggingHelper.f11982c = "Home and recent";
                }
                callback.invoke(Boolean.FALSE);
                return;
            }
            return;
        }
        if (AbstractC6405j.m14274b(action, "com.samsung.android.app.smartcapture.GIF_VIEW_READY")) {
            View decorView = ((Activity) context).getWindow().getDecorView();
            AbstractC6405j.m14277e(decorView, "getDecorView(...)");
            View viewFindViewById = decorView.findViewById(R.id.toolbar_background_blur_view);
            if (viewFindViewById != null) {
                ViewHelper.m6757d(viewFindViewById);
            }
            AiSelectAnimator.f12476a.getClass();
            AbstractC6405j.m14278f(callback, "callback");
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(decorView, "alpha", 1.0f, 0.0f);
            objectAnimatorOfFloat.setDuration(100L);
            objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.samsung.android.app.smartcapture.aiassist.vi.AiSelectAnimator$finishActivityWithDisappearAnimation$1$1
                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation, boolean z9) {
                    AbstractC6405j.m14278f(animation, "animation");
                    super.onAnimationEnd(animation, z9);
                    callback.invoke(Boolean.FALSE);
                }
            });
            objectAnimatorOfFloat.start();
        }
    }
}
