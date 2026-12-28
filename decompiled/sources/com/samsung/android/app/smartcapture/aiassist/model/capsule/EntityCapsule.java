package com.samsung.android.app.smartcapture.aiassist.model.capsule;

import android.graphics.drawable.Icon;
import android.net.Uri;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/model/capsule/EntityCapsule;", "Lcom/samsung/android/app/smartcapture/aiassist/model/capsule/Capsule;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class EntityCapsule extends Capsule {

    /* JADX INFO: renamed from: e */
    public final String f12029e;

    /* JADX INFO: renamed from: f */
    public final ActionType f12030f;

    /* JADX INFO: renamed from: g */
    public final List f12031g;

    /* JADX INFO: renamed from: h */
    public final String f12032h;

    /* JADX INFO: renamed from: i */
    public final String f12033i;

    /* JADX INFO: renamed from: j */
    public final String f12034j;

    /* JADX INFO: renamed from: k */
    public final Uri f12035k;

    /* JADX INFO: renamed from: l */
    public final Function0 f12036l;

    /* JADX INFO: renamed from: m */
    public final Icon f12037m;

    /* JADX INFO: renamed from: n */
    public final boolean f12038n;

    public /* synthetic */ EntityCapsule(String str, ActionType actionType, List list, String str2, String str3, String str4, Uri uri, Function0 function0, Icon icon, int i11) {
        this(str, actionType, list, str2, str3, str4, uri, function0, (i11 & 256) != 0 ? null : icon, false);
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.model.capsule.Capsule
    /* JADX INFO: renamed from: a, reason: from getter */
    public final ActionType getF12030f() {
        return this.f12030f;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.model.capsule.Capsule
    /* JADX INFO: renamed from: b, reason: from getter */
    public final List getF12031g() {
        return this.f12031g;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.model.capsule.Capsule
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getF12029e() {
        return this.f12029e;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EntityCapsule(String str, ActionType capsuleActionType, List list, String subTitle, String entityType, String entityText, Uri icon, Function0 function0, Icon icon2, boolean z9) {
        super(str, CapsuleType.ENTITY, list, capsuleActionType);
        AbstractC6405j.m14278f(capsuleActionType, "capsuleActionType");
        AbstractC6405j.m14278f(subTitle, "subTitle");
        AbstractC6405j.m14278f(entityType, "entityType");
        AbstractC6405j.m14278f(entityText, "entityText");
        AbstractC6405j.m14278f(icon, "icon");
        this.f12029e = str;
        this.f12030f = capsuleActionType;
        this.f12031g = list;
        this.f12032h = subTitle;
        this.f12033i = entityType;
        this.f12034j = entityText;
        this.f12035k = icon;
        this.f12036l = function0;
        this.f12037m = icon2;
        this.f12038n = z9;
    }
}
