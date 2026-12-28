package com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator.command;

import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/creator/command/TableCapsuleCommand;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/creator/command/BasicCapsuleCommand;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class TableCapsuleCommand extends BasicCapsuleCommand {

    /* JADX INFO: renamed from: i */
    public final ArrayList f11020i;

    /* JADX INFO: renamed from: j */
    public final LoggerBase f11021j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TableCapsuleCommand(ArrayList arrayList, BasicCapsuleCommand prototypeCommand) {
        super(prototypeCommand);
        AbstractC6405j.m14278f(prototypeCommand, "prototypeCommand");
        this.f11020i = arrayList;
        Logger.f13199a.getClass();
        this.f11021j = Logger.Companion.m6513b("TableCapsuleCommand");
    }
}
