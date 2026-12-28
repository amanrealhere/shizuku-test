package com.samsung.android.app.smartcapture.aiassist.p061vi.renderer;

import android.graphics.PointF;
import com.samsung.android.app.sdk.deepsky.textextraction.result.EntityData;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/vi/renderer/UnderLineDrawInfo;", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class UnderLineDrawInfo {

    /* JADX INFO: renamed from: a */
    public final String f12654a;

    /* JADX INFO: renamed from: b */
    public final PointF f12655b;

    /* JADX INFO: renamed from: c */
    public final PointF f12656c;

    public UnderLineDrawInfo(String entityType, EntityData.UnderlineInfo underlineInfo) {
        AbstractC6405j.m14278f(entityType, "entityType");
        AbstractC6405j.m14278f(underlineInfo, "underlineInfo");
        this.f12654a = entityType;
        this.f12655b = underlineInfo.getStart();
        this.f12656c = underlineInfo.getEnd();
    }
}
