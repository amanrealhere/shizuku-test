package com.samsung.android.app.sdk.deepsky.textextraction.util;

import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p083d4.C3861b;
import p111e4.C4179e;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\r¨\u0006\u000e"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/util/RoleDescriptionAccessibilityDelegate;", "Ld4/b;", "", "roleDescription", "<init>", "(Ljava/lang/String;)V", "Landroid/view/View;", "host", "Le4/e;", "info", "", "onInitializeAccessibilityNodeInfo", "(Landroid/view/View;Le4/e;)V", "Ljava/lang/String;", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class RoleDescriptionAccessibilityDelegate extends C3861b {
    private final String roleDescription;

    public RoleDescriptionAccessibilityDelegate(String roleDescription) {
        AbstractC6405j.m14278f(roleDescription, "roleDescription");
        this.roleDescription = roleDescription;
    }

    @Override // p083d4.C3861b
    public void onInitializeAccessibilityNodeInfo(View host, C4179e info) {
        AbstractC6405j.m14278f(host, "host");
        AbstractC6405j.m14278f(info, "info");
        super.onInitializeAccessibilityNodeInfo(host, info);
        info.m11585h(this.roleDescription);
    }
}
