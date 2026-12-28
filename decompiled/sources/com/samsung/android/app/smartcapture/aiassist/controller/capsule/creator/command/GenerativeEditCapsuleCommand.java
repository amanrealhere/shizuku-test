package com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator.command;

import android.graphics.Bitmap;
import com.samsung.android.app.sdk.deepsky.objectcapture.utils.ServiceManagerUtil;
import com.samsung.android.app.smartcapture.baseutil.kotlin.CoroutineSwitcher;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/creator/command/GenerativeEditCapsuleCommand;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/creator/command/BasicCapsuleCommand;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class GenerativeEditCapsuleCommand extends BasicCapsuleCommand {

    /* JADX INFO: renamed from: i */
    public final Bitmap f11010i;

    /* JADX INFO: renamed from: j */
    public final String f11011j;

    /* JADX INFO: renamed from: k */
    public final LoggerBase f11012k;

    /* JADX INFO: renamed from: l */
    public final String f11013l;

    /* JADX INFO: renamed from: m */
    public final String f11014m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GenerativeEditCapsuleCommand(BasicCapsuleCommand prototypeCommand, Bitmap bitmap) {
        super(prototypeCommand);
        AbstractC6405j.m14278f(prototypeCommand, "prototypeCommand");
        AbstractC6405j.m14278f(bitmap, "bitmap");
        this.f11010i = bitmap;
        this.f11011j = "GenerativeEditCapsuleCommand";
        Logger.f13199a.getClass();
        this.f11012k = Logger.Companion.m6513b("GenerativeEditCapsuleCommand");
        this.f11013l = ServiceManagerUtil.PHOTO_EDIT_PACKAGE_NAME;
        this.f11014m = ServiceManagerUtil.PHOTO_EDIT_ACTIVITY_CLASS_NAME;
    }

    /* JADX INFO: renamed from: e */
    public final void m5753e() {
        CoroutineSwitcher.Chain.m6489e(CoroutineSwitcher.m6487a(CoroutineSwitcher.f13150a).m6491c(new GenerativeEditCapsuleCommand$invoke$1(this, null)).m6492d(new GenerativeEditCapsuleCommand$invoke$2(this, null)), null, null, 15);
    }
}
