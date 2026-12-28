package com.samsung.android.app.smartcapture.aiassist.controller.capsule.layout;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/layout/LayoutStatusProvider;", "", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class LayoutStatusProvider {

    /* JADX INFO: renamed from: a */
    public final ActionLayoutInfo f11080a;

    @Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/layout/LayoutStatusProvider$Companion;", "", "<init>", "()V", "TOOLBAR_OUTSIDE_BOTTOM", "", "TOOLBAR_OUTSIDE_TOP", "TOOLBAR_OUTSIDE_BOTTOM_WITH_CAPSULE", "TOOLBAR_INSIDE", "CAPSULE_OUTSIDE_TOP", "CAPSULE_OUTSIDE_BOTTOM", "CAPSULE_OUTSIDE_TOP_WITH_TOOLBAR", "CAPSULE_INSIDE", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
    }

    public LayoutStatusProvider(ActionLayoutInfo actionLayoutInfo) {
        this.f11080a = actionLayoutInfo;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m5777a() {
        ActionLayoutInfo actionLayoutInfo = this.f11080a;
        float fM5978h = actionLayoutInfo.f11054d.top - actionLayoutInfo.f11055e.m5978h();
        int i11 = actionLayoutInfo.f11053c;
        return fM5978h - ((float) i11) >= ((float) (actionLayoutInfo.f11052b - i11));
    }

    /* JADX INFO: renamed from: b */
    public final boolean m5778b() {
        ActionLayoutInfo actionLayoutInfo = this.f11080a;
        return actionLayoutInfo.m5773a() >= ((float) actionLayoutInfo.f11057g);
    }
}
