package com.samsung.android.app.smartcapture.aiassist.translate;

import com.samsung.android.app.sdk.deepsky.textextraction.capsule.TranslateCapsuleListener;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.TranslateListener;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/translate/TranslateCapsuleListenerImpl;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/TranslateCapsuleListener;", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class TranslateCapsuleListenerImpl implements TranslateCapsuleListener {

    /* JADX INFO: renamed from: b */
    public static final LoggerBase f12256b;

    /* JADX INFO: renamed from: a */
    public final TranslateListener f12257a;

    @Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/translate/TranslateCapsuleListenerImpl$Companion;", "", "<init>", "()V", "TAG", "", "log", "Lcom/samsung/android/app/smartcapture/baseutil/log/Logger;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
        Logger.f13199a.getClass();
        f12256b = Logger.Companion.m6513b("TranslateCapsuleListenerImpl");
    }

    public TranslateCapsuleListenerImpl(TranslateListener translateListener) {
        this.f12257a = translateListener;
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.capsule.TranslateCapsuleListener
    public final void onTranslateOff() {
        f12256b.m6514d("onTranslateOff", new Object[0]);
        this.f12257a.onTranslateOff();
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.capsule.TranslateCapsuleListener
    public final void onTranslateOn() {
        f12256b.m6514d("onTranslateOn", new Object[0]);
        this.f12257a.onTranslateOn();
    }
}
