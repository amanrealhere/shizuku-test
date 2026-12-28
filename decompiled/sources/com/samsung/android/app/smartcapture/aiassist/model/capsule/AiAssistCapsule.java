package com.samsung.android.app.smartcapture.aiassist.model.capsule;

import android.net.Uri;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/model/capsule/AiAssistCapsule;", "Lcom/samsung/android/app/smartcapture/aiassist/model/capsule/Capsule;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class AiAssistCapsule extends Capsule {

    /* JADX INFO: renamed from: e */
    public final String f12014e;

    /* JADX INFO: renamed from: f */
    public final Uri f12015f;

    /* JADX INFO: renamed from: g */
    public final CapsuleAction f12016g;

    /* JADX INFO: renamed from: h */
    public final Function0 f12017h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiAssistCapsule(String title, Uri uri, CapsuleAction capsuleAction, Function0 function0) {
        super(title, CapsuleType.AI_ASSIST, AbstractC7333p.m15779i(capsuleAction));
        AbstractC6405j.m14278f(title, "title");
        AbstractC6405j.m14278f(capsuleAction, "capsuleAction");
        this.f12014e = title;
        this.f12015f = uri;
        this.f12016g = capsuleAction;
        this.f12017h = function0;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.model.capsule.Capsule
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getF12014e() {
        return this.f12014e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AiAssistCapsule)) {
            return false;
        }
        AiAssistCapsule aiAssistCapsule = (AiAssistCapsule) obj;
        return AbstractC6405j.m14274b(this.f12014e, aiAssistCapsule.f12014e) && AbstractC6405j.m14274b(this.f12015f, aiAssistCapsule.f12015f) && this.f12016g == aiAssistCapsule.f12016g && AbstractC6405j.m14274b(this.f12017h, aiAssistCapsule.f12017h);
    }

    public final int hashCode() {
        return this.f12017h.hashCode() + ((this.f12016g.hashCode() + ((this.f12015f.hashCode() + (this.f12014e.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "AiAssistCapsule(title=" + this.f12014e + ", uri=" + this.f12015f + ", capsuleAction=" + this.f12016g + ", listener=" + this.f12017h + ")";
    }
}
