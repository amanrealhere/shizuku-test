package com.samsung.android.sdk.bixby2.data;

import com.samsung.android.sdk.bixby2.action.ActionHandler;

/* JADX INFO: loaded from: classes2.dex */
public class CapsuleAction {
    ActionHandler actionHandler;
    boolean isExported;

    public CapsuleAction(ActionHandler actionHandler, boolean z9) {
        this.actionHandler = actionHandler;
        this.isExported = z9;
    }

    public ActionHandler getActionHandler() {
        return this.actionHandler;
    }

    public boolean isExported() {
        return this.isExported;
    }
}
