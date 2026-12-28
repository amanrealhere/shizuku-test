package com.samsung.android.app.smartcapture.aiassist.model.capsule;

import android.net.Uri;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/model/capsule/BasicCapsule;", "Lcom/samsung/android/app/smartcapture/aiassist/model/capsule/Capsule;", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public class BasicCapsule extends Capsule {

    /* JADX INFO: renamed from: j */
    public static final Companion f12018j = new Companion(0);

    /* JADX INFO: renamed from: e */
    public final String f12019e;

    /* JADX INFO: renamed from: f */
    public final CapsuleType f12020f;

    /* JADX INFO: renamed from: g */
    public final List f12021g;

    /* JADX INFO: renamed from: h */
    public final Uri f12022h;

    /* JADX INFO: renamed from: i */
    public final Function0 f12023i;

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/model/capsule/BasicCapsule$Companion;", "", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasicCapsule(String title, CapsuleType capsuleType, List capsuleActions, Uri icon, Function0 listener) {
        super(title, capsuleType, capsuleActions);
        AbstractC6405j.m14278f(title, "title");
        AbstractC6405j.m14278f(capsuleType, "capsuleType");
        AbstractC6405j.m14278f(capsuleActions, "capsuleActions");
        AbstractC6405j.m14278f(icon, "icon");
        AbstractC6405j.m14278f(listener, "listener");
        this.f12019e = title;
        this.f12020f = capsuleType;
        this.f12021g = capsuleActions;
        this.f12022h = icon;
        this.f12023i = listener;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.model.capsule.Capsule
    /* JADX INFO: renamed from: b, reason: from getter */
    public final List getF12025b() {
        return this.f12021g;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.model.capsule.Capsule
    /* JADX INFO: renamed from: c, reason: from getter */
    public final CapsuleType getF12024a() {
        return this.f12020f;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.model.capsule.Capsule
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getF12019e() {
        return this.f12019e;
    }
}
