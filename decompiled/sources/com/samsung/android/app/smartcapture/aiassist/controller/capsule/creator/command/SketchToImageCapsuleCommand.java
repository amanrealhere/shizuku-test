package com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator.command;

import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/creator/command/SketchToImageCapsuleCommand;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/creator/command/BasicCapsuleCommand;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class SketchToImageCapsuleCommand extends BasicCapsuleCommand {

    /* JADX INFO: renamed from: i */
    public final LoggerBase f11019i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SketchToImageCapsuleCommand(BasicCapsuleCommand prototype) {
        super(prototype);
        AbstractC6405j.m14278f(prototype, "prototype");
        Logger.f13199a.getClass();
        this.f11019i = Logger.Companion.m6513b("SketchToImageCapsuleCommand");
    }
}
