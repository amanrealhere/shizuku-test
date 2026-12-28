package com.samsung.android.app.smartcapture.aiassist.sticker;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.WindowManager;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.ocr.AbstractC2834b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import p083d4.C3899n1;
import p191hb.C5374f;
import p522w9.AbstractC11267qe;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/sticker/StickerCenterPopOverActivity;", "Landroid/app/Activity;", "<init>", "()V", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class StickerCenterPopOverActivity extends Activity {

    /* JADX INFO: renamed from: c */
    public static final Companion f12252c = new Companion(0);

    /* JADX INFO: renamed from: d */
    public static Bitmap f12253d;

    /* JADX INFO: renamed from: a */
    public final LoggerBase f12254a;

    /* JADX INFO: renamed from: b */
    public boolean f12255b;

    @Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/sticker/StickerCenterPopOverActivity$Companion;", "", "<init>", "()V", "", "REQUEST_CODE_STICKER_CENTER", "I", "", "EXTRA_TARGET_INTENT", "Ljava/lang/String;", "EXTRA_POP_OVER_OPTIONS", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    public StickerCenterPopOverActivity() {
        Logger.f13199a.getClass();
        this.f12254a = Logger.Companion.m6513b("StickerCenterPopOverActivity");
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i11 == 1001) {
            this.f12254a.mo6511c("sticker center closed", new Object[0]);
            finish();
        }
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        Object objM20541a;
        super.onCreate(bundle);
        overrideActivityTransition(0, 0, 0);
        overrideActivityTransition(1, 0, 0);
        getWindow().setDecorFitsSystemWindows(false);
        getWindow().setStatusBarColor(0);
        getWindow().setNavigationBarColor(0);
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.flags |= 768;
        attributes.layoutInDisplayCutoutMode = 3;
        attributes.setFitInsetsTypes(0);
        getWindow().setAttributes(attributes);
        new C3899n1(getWindow(), new C5374f(getWindow().getDecorView())).f20465a.setSystemBarsBehavior(2);
        Bitmap bitmap = f12253d;
        if (bitmap != null) {
            if (bitmap.isRecycled()) {
                bitmap = null;
            }
            if (bitmap != null) {
                getWindow().setBackgroundDrawable(new BitmapDrawable(getResources(), bitmap));
            }
        }
        Intent intent = (Intent) getIntent().getParcelableExtra("extra_target_intent");
        LoggerBase loggerBase = this.f12254a;
        if (intent == null) {
            loggerBase.mo6510b("no target intent, finish", new Object[0]);
            finish();
            return;
        }
        try {
            startActivityForResult(intent, 1001, getIntent().getBundleExtra("extra_pop_over_options"));
            objM20541a = Unit.f28134a;
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a != null) {
            loggerBase.mo6510b(AbstractC2834b.m8492i("failed to start sticker center: ", thM14262a.getMessage()), new Object[0]);
            finish();
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        f12253d = null;
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        if (this.f12255b) {
            finish();
        }
    }

    @Override // android.app.Activity
    public final boolean onTouchEvent(MotionEvent event) {
        AbstractC6405j.m14278f(event, "event");
        if (event.getAction() != 0) {
            return super.onTouchEvent(event);
        }
        finish();
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z9) {
        super.onWindowFocusChanged(z9);
        if (!z9) {
            this.f12255b = true;
        } else if (this.f12255b) {
            finish();
        }
    }
}
