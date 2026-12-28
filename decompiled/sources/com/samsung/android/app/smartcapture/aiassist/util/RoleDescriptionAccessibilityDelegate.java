package com.samsung.android.app.smartcapture.aiassist.util;

import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p083d4.C3861b;
import p111e4.C4179e;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/util/RoleDescriptionAccessibilityDelegate;", "Ld4/b;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class RoleDescriptionAccessibilityDelegate extends C3861b {

    /* JADX INFO: renamed from: a */
    public final String f12452a;

    public RoleDescriptionAccessibilityDelegate(String str) {
        this.f12452a = str;
    }

    @Override // p083d4.C3861b
    public final void onInitializeAccessibilityNodeInfo(View host, C4179e c4179e) {
        AbstractC6405j.m14278f(host, "host");
        super.onInitializeAccessibilityNodeInfo(host, c4179e);
        c4179e.m11585h(this.f12452a);
    }
}
