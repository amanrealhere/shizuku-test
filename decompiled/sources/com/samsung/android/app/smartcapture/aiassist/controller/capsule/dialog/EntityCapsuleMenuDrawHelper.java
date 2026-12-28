package com.samsung.android.app.smartcapture.aiassist.controller.capsule.dialog;

import com.samsung.android.app.smartcapture.aiassist.model.capsule.Capsule;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.EntityCapsule;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/dialog/EntityCapsuleMenuDrawHelper;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/dialog/BasicCapsuleMenuDrawHelper;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class EntityCapsuleMenuDrawHelper extends BasicCapsuleMenuDrawHelper {

    /* JADX INFO: renamed from: b */
    public final int f11036b;

    public EntityCapsuleMenuDrawHelper(int i11) {
        this.f11036b = i11;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.dialog.BasicCapsuleMenuDrawHelper
    /* JADX INFO: renamed from: c */
    public final String mo5758c(Capsule capsule) {
        return (Rune.f12992A0 && (capsule instanceof EntityCapsule)) ? ((EntityCapsule) capsule).f12032h : capsule.getF12045e();
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.dialog.BasicCapsuleMenuDrawHelper
    /* JADX INFO: renamed from: d */
    public final String mo5759d(Capsule capsule) {
        if (!Rune.f12992A0 || !(capsule instanceof EntityCapsule)) {
            return capsule.getF12045e();
        }
        EntityCapsule entityCapsule = (EntityCapsule) capsule;
        return this.f11036b == 1 ? entityCapsule.f12029e : entityCapsule.f12032h;
    }
}
