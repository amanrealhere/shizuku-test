package com.samsung.android.app.smartcapture.aiassist.model.capsule;

import android.net.Uri;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/model/capsule/MultimodalEntityCapsule;", "Lcom/samsung/android/app/smartcapture/aiassist/model/capsule/Capsule;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class MultimodalEntityCapsule extends Capsule {

    /* JADX INFO: renamed from: e */
    public final String f12049e;

    /* JADX INFO: renamed from: f */
    public final ActionType f12050f;

    /* JADX INFO: renamed from: g */
    public final Uri f12051g;

    /* JADX INFO: renamed from: h */
    public final CapsuleAction f12052h;

    /* JADX INFO: renamed from: i */
    public final Function0 f12053i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultimodalEntityCapsule(String title, ActionType capsuleActionType, Uri uri, CapsuleAction capsuleAction, Function0 function0) {
        super(title, CapsuleType.SCREEN_CATEGORY, AbstractC7333p.m15779i(capsuleAction), capsuleActionType);
        AbstractC6405j.m14278f(title, "title");
        AbstractC6405j.m14278f(capsuleActionType, "capsuleActionType");
        AbstractC6405j.m14278f(capsuleAction, "capsuleAction");
        this.f12049e = title;
        this.f12050f = capsuleActionType;
        this.f12051g = uri;
        this.f12052h = capsuleAction;
        this.f12053i = function0;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.model.capsule.Capsule
    /* JADX INFO: renamed from: a, reason: from getter */
    public final ActionType getF12050f() {
        return this.f12050f;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.model.capsule.Capsule
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getF12049e() {
        return this.f12049e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MultimodalEntityCapsule)) {
            return false;
        }
        MultimodalEntityCapsule multimodalEntityCapsule = (MultimodalEntityCapsule) obj;
        return AbstractC6405j.m14274b(this.f12049e, multimodalEntityCapsule.f12049e) && this.f12050f == multimodalEntityCapsule.f12050f && AbstractC6405j.m14274b(this.f12051g, multimodalEntityCapsule.f12051g) && this.f12052h == multimodalEntityCapsule.f12052h && AbstractC6405j.m14274b(this.f12053i, multimodalEntityCapsule.f12053i);
    }

    public final int hashCode() {
        return this.f12053i.hashCode() + ((this.f12052h.hashCode() + ((this.f12051g.hashCode() + ((this.f12050f.hashCode() + (this.f12049e.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "MultimodalEntityCapsule(title=" + this.f12049e + ", capsuleActionType=" + this.f12050f + ", uri=" + this.f12051g + ", capsuleAction=" + this.f12052h + ", listener=" + this.f12053i + ")";
    }
}
