package com.samsung.android.app.smartcapture.aiassist.model.capsule;

import androidx.fragment.app.C0459k;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/model/capsule/StickerCapsule;", "Lcom/samsung/android/app/smartcapture/aiassist/model/capsule/Capsule;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class StickerCapsule extends Capsule {

    /* JADX INFO: renamed from: e */
    public final String f12067e;

    /* JADX INFO: renamed from: f */
    public final ActionType f12068f;

    /* JADX INFO: renamed from: g */
    public final C0459k f12069g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StickerCapsule(String str, ActionType capsuleActionType, C0459k c0459k) {
        super(str, CapsuleType.STICKER, AbstractC7333p.m15779i(CapsuleAction.SAVE_AS_STICKER));
        AbstractC6405j.m14278f(capsuleActionType, "capsuleActionType");
        this.f12067e = str;
        this.f12068f = capsuleActionType;
        this.f12069g = c0459k;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.model.capsule.Capsule
    /* JADX INFO: renamed from: a, reason: from getter */
    public final ActionType getF12068f() {
        return this.f12068f;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.model.capsule.Capsule
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getF12067e() {
        return this.f12067e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StickerCapsule)) {
            return false;
        }
        StickerCapsule stickerCapsule = (StickerCapsule) obj;
        return AbstractC6405j.m14274b(this.f12067e, stickerCapsule.f12067e) && this.f12068f == stickerCapsule.f12068f && AbstractC6405j.m14274b(this.f12069g, stickerCapsule.f12069g);
    }

    public final int hashCode() {
        return this.f12069g.hashCode() + ((this.f12068f.hashCode() + (this.f12067e.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "StickerCapsule(title=" + this.f12067e + ", capsuleActionType=" + this.f12068f + ", listener=" + this.f12069g + ")";
    }
}
