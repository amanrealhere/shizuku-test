package com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator.command;

import android.graphics.Bitmap;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/creator/command/DecoratePhoneCapsuleCommand;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/creator/command/BasicCapsuleCommand;", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class DecoratePhoneCapsuleCommand extends BasicCapsuleCommand {

    /* JADX INFO: renamed from: k */
    public static final int f11005k;

    /* JADX INFO: renamed from: i */
    public final Bitmap f11006i;

    /* JADX INFO: renamed from: j */
    public final LoggerBase f11007j;

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/creator/command/DecoratePhoneCapsuleCommand$Companion;", "", "<init>", "()V", "MIN_SIZE_FOR_WALLPAPER", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
        f11005k = 30;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DecoratePhoneCapsuleCommand(BasicCapsuleCommand prototypeCommand, Bitmap bitmap) {
        super(prototypeCommand);
        AbstractC6405j.m14278f(prototypeCommand, "prototypeCommand");
        AbstractC6405j.m14278f(bitmap, "bitmap");
        this.f11006i = bitmap;
        Logger.f13199a.getClass();
        this.f11007j = Logger.Companion.m6513b("DecoratePhoneCapsuleCommand");
    }
}
