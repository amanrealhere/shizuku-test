package com.samsung.android.app.smartcapture.aiassist.model.capsule;

import android.net.Uri;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import p613zg.C13133a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/model/capsule/OtherCategoryCustomCapsule;", "Lcom/samsung/android/app/smartcapture/aiassist/model/capsule/Capsule;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class OtherCategoryCustomCapsule extends Capsule {

    /* JADX INFO: renamed from: e */
    public final String f12054e;

    /* JADX INFO: renamed from: f */
    public final CapsuleType f12055f;

    /* JADX INFO: renamed from: g */
    public final Uri f12056g;

    /* JADX INFO: renamed from: h */
    public final C13133a f12057h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OtherCategoryCustomCapsule(String str, CapsuleType capsuleType, CapsuleAction capsuleAction, Uri uri, C13133a c13133a) {
        super(str, capsuleType, AbstractC7333p.m15779i(capsuleAction));
        AbstractC6405j.m14278f(capsuleType, "capsuleType");
        AbstractC6405j.m14278f(capsuleAction, "capsuleAction");
        this.f12054e = str;
        this.f12055f = capsuleType;
        this.f12056g = uri;
        this.f12057h = c13133a;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.model.capsule.Capsule
    /* JADX INFO: renamed from: c, reason: from getter */
    public final CapsuleType getF12055f() {
        return this.f12055f;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.model.capsule.Capsule
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getF12054e() {
        return this.f12054e;
    }
}
