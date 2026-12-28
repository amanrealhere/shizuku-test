package com.samsung.android.app.smartcapture.solution.model;

import android.content.Intent;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;
import p434ry.C9275a1;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/model/BarcodeAction;", "", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class BarcodeAction {

    /* JADX INFO: renamed from: a */
    public final C9275a1 f16642a;

    /* JADX INFO: renamed from: b */
    public final Intent f16643b;

    /* JADX INFO: renamed from: c */
    public final String f16644c;

    /* JADX INFO: renamed from: d */
    public final String f16645d;

    /* JADX INFO: renamed from: e */
    public final int f16646e;

    public BarcodeAction(C9275a1 c9275a1, Intent intent, String actionId, String tag, int i11) {
        AbstractC6405j.m14278f(intent, "intent");
        AbstractC6405j.m14278f(actionId, "actionId");
        AbstractC6405j.m14278f(tag, "tag");
        this.f16642a = c9275a1;
        this.f16643b = intent;
        this.f16644c = actionId;
        this.f16645d = tag;
        this.f16646e = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BarcodeAction)) {
            return false;
        }
        BarcodeAction barcodeAction = (BarcodeAction) obj;
        return this.f16642a.equals(barcodeAction.f16642a) && AbstractC6405j.m14274b(this.f16643b, barcodeAction.f16643b) && AbstractC6405j.m14274b(this.f16644c, barcodeAction.f16644c) && AbstractC6405j.m14274b(this.f16645d, barcodeAction.f16645d) && this.f16646e == barcodeAction.f16646e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f16646e) + AbstractC6317a.m14159c(AbstractC6317a.m14159c((this.f16643b.hashCode() + (this.f16642a.hashCode() * 31)) * 31, 31, this.f16644c), 31, this.f16645d);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BarcodeAction(execute=");
        sb2.append(this.f16642a);
        sb2.append(", intent=");
        sb2.append(this.f16643b);
        sb2.append(", actionId=");
        AbstractC0073a.m146B(sb2, this.f16644c, ", tag=", this.f16645d, ", titleId=");
        return AbstractC6317a.m14169m(sb2, this.f16646e, ")");
    }
}
