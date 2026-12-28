package com.samsung.android.app.smartcapture.aiassist.model.capsule;

import android.net.Uri;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p613zg.C13133a;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/model/capsule/ExternalSearchCapsule;", "Lcom/samsung/android/app/smartcapture/aiassist/model/capsule/Capsule;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class ExternalSearchCapsule extends Capsule {

    /* JADX INFO: renamed from: e */
    public final String f12039e;

    /* JADX INFO: renamed from: f */
    public final ActionType f12040f;

    /* JADX INFO: renamed from: g */
    public final List f12041g;

    /* JADX INFO: renamed from: h */
    public final Uri f12042h;

    /* JADX INFO: renamed from: i */
    public final CapsuleType f12043i;

    /* JADX INFO: renamed from: j */
    public final C13133a f12044j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExternalSearchCapsule(String str, ActionType capsuleActionType, List list, Uri uri, CapsuleType capsuleType, C13133a c13133a) {
        super(str, capsuleType, list);
        AbstractC6405j.m14278f(capsuleActionType, "capsuleActionType");
        AbstractC6405j.m14278f(capsuleType, "capsuleType");
        this.f12039e = str;
        this.f12040f = capsuleActionType;
        this.f12041g = list;
        this.f12042h = uri;
        this.f12043i = capsuleType;
        this.f12044j = c13133a;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.model.capsule.Capsule
    /* JADX INFO: renamed from: a, reason: from getter */
    public final ActionType getF12050f() {
        return this.f12040f;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.model.capsule.Capsule
    /* JADX INFO: renamed from: b, reason: from getter */
    public final List getF12021g() {
        return this.f12041g;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.model.capsule.Capsule
    /* JADX INFO: renamed from: c, reason: from getter */
    public final CapsuleType getF12020f() {
        return this.f12043i;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.model.capsule.Capsule
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getF12019e() {
        return this.f12039e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ExternalSearchCapsule)) {
            return false;
        }
        ExternalSearchCapsule externalSearchCapsule = (ExternalSearchCapsule) obj;
        return AbstractC6405j.m14274b(this.f12039e, externalSearchCapsule.f12039e) && this.f12040f == externalSearchCapsule.f12040f && AbstractC6405j.m14274b(this.f12041g, externalSearchCapsule.f12041g) && AbstractC6405j.m14274b(this.f12042h, externalSearchCapsule.f12042h) && this.f12043i == externalSearchCapsule.f12043i && AbstractC6405j.m14274b(this.f12044j, externalSearchCapsule.f12044j);
    }

    public final int hashCode() {
        return this.f12044j.hashCode() + AbstractC0073a.m151c((this.f12043i.hashCode() + ((this.f12042h.hashCode() + AbstractC8471a.m17541b((this.f12040f.hashCode() + (this.f12039e.hashCode() * 31)) * 31, 31, this.f12041g)) * 31)) * 31, 31, false);
    }

    public final String toString() {
        return "ExternalSearchCapsule(title=" + this.f12039e + ", capsuleActionType=" + this.f12040f + ", capsuleActions=" + this.f12041g + ", uri=" + this.f12042h + ", capsuleType=" + this.f12043i + ", needToImageTint=false, listener=" + this.f12044j + ")";
    }
}
