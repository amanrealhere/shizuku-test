package com.samsung.android.app.smartcapture.aiassist.model.capsule;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/model/capsule/QrCapsule;", "Lcom/samsung/android/app/smartcapture/aiassist/model/capsule/Capsule;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class QrCapsule extends Capsule {

    /* JADX INFO: renamed from: e */
    public final String f12063e;

    /* JADX INFO: renamed from: f */
    public final ActionType f12064f;

    /* JADX INFO: renamed from: g */
    public final CapsuleAction f12065g;

    /* JADX INFO: renamed from: h */
    public final Function0 f12066h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QrCapsule(String title, ActionType capsuleActionType, CapsuleAction capsuleAction, Function0 function0) {
        super(title, CapsuleType.f12028QR, AbstractC7333p.m15779i(capsuleAction));
        AbstractC6405j.m14278f(title, "title");
        AbstractC6405j.m14278f(capsuleActionType, "capsuleActionType");
        AbstractC6405j.m14278f(capsuleAction, "capsuleAction");
        this.f12063e = title;
        this.f12064f = capsuleActionType;
        this.f12065g = capsuleAction;
        this.f12066h = function0;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.model.capsule.Capsule
    /* JADX INFO: renamed from: a, reason: from getter */
    public final ActionType getF12064f() {
        return this.f12064f;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.model.capsule.Capsule
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getF12063e() {
        return this.f12063e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QrCapsule)) {
            return false;
        }
        QrCapsule qrCapsule = (QrCapsule) obj;
        return AbstractC6405j.m14274b(this.f12063e, qrCapsule.f12063e) && this.f12064f == qrCapsule.f12064f && this.f12065g == qrCapsule.f12065g && AbstractC6405j.m14274b(this.f12066h, qrCapsule.f12066h);
    }

    public final int hashCode() {
        return this.f12066h.hashCode() + ((this.f12065g.hashCode() + ((this.f12064f.hashCode() + (this.f12063e.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "QrCapsule(title=" + this.f12063e + ", capsuleActionType=" + this.f12064f + ", capsuleAction=" + this.f12065g + ", listener=" + this.f12066h + ")";
    }
}
