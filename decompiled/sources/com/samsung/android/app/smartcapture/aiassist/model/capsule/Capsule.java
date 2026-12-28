package com.samsung.android.app.smartcapture.aiassist.model.capsule;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b&\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/model/capsule/Capsule;", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public abstract class Capsule {

    /* JADX INFO: renamed from: a */
    public final CapsuleType f12024a;

    /* JADX INFO: renamed from: b */
    public final List f12025b;

    /* JADX INFO: renamed from: c */
    public final ActionType f12026c;

    /* JADX INFO: renamed from: d */
    public long f12027d;

    public Capsule(String title, CapsuleType capsuleType, List capsuleActions, ActionType capsuleActionType) {
        AbstractC6405j.m14278f(title, "title");
        AbstractC6405j.m14278f(capsuleType, "capsuleType");
        AbstractC6405j.m14278f(capsuleActions, "capsuleActions");
        AbstractC6405j.m14278f(capsuleActionType, "capsuleActionType");
        this.f12024a = capsuleType;
        this.f12025b = capsuleActions;
        this.f12026c = capsuleActionType;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public ActionType getF12026c() {
        return this.f12026c;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public List getF12025b() {
        return this.f12025b;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public CapsuleType getF12024a() {
        return this.f12024a;
    }

    /* JADX INFO: renamed from: d */
    public abstract String getF12019e();

    public /* synthetic */ Capsule(String str, CapsuleType capsuleType, List list) {
        this(str, capsuleType, list, ActionType.OTHER);
    }
}
