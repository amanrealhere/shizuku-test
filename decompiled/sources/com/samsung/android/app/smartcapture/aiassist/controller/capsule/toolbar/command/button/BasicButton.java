package com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button;

import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.CapsuleAction;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/toolbar/command/button/BasicButton;", "", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public abstract class BasicButton {

    /* JADX INFO: renamed from: a */
    public boolean f11102a;

    /* JADX INFO: renamed from: a */
    public abstract Integer mo5783a(boolean z9);

    /* JADX INFO: renamed from: b */
    public int mo5784b(boolean z9) {
        return R.drawable.ai_select_toolbar_icon_background;
    }

    /* JADX INFO: renamed from: c */
    public Integer mo5785c() {
        return null;
    }

    /* JADX INFO: renamed from: d */
    public CapsuleAction mo5786d() {
        return null;
    }

    /* JADX INFO: renamed from: e */
    public boolean mo5787e() {
        return false;
    }

    /* JADX INFO: renamed from: f */
    public abstract int mo5788f();

    /* JADX INFO: renamed from: g */
    public abstract int mo5789g();

    /* JADX INFO: renamed from: h */
    public abstract void mo5790h();
}
