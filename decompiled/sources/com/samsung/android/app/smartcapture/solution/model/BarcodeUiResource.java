package com.samsung.android.app.smartcapture.solution.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/model/BarcodeUiResource;", "", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class BarcodeUiResource {

    /* JADX INFO: renamed from: a */
    public final List f16655a;

    /* JADX INFO: renamed from: b */
    public final String f16656b;

    /* JADX INFO: renamed from: c */
    public final String f16657c;

    /* JADX INFO: renamed from: d */
    public final String f16658d;

    /* JADX INFO: renamed from: e */
    public final String f16659e;

    public BarcodeUiResource(String title, String body, String bodyTts, List actions, String snackBarTitle) {
        AbstractC6405j.m14278f(actions, "actions");
        AbstractC6405j.m14278f(title, "title");
        AbstractC6405j.m14278f(body, "body");
        AbstractC6405j.m14278f(bodyTts, "bodyTts");
        AbstractC6405j.m14278f(snackBarTitle, "snackBarTitle");
        this.f16655a = actions;
        this.f16656b = title;
        this.f16657c = body;
        this.f16658d = bodyTts;
        this.f16659e = snackBarTitle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BarcodeUiResource)) {
            return false;
        }
        BarcodeUiResource barcodeUiResource = (BarcodeUiResource) obj;
        return AbstractC6405j.m14274b(this.f16655a, barcodeUiResource.f16655a) && AbstractC6405j.m14274b(this.f16656b, barcodeUiResource.f16656b) && AbstractC6405j.m14274b(this.f16657c, barcodeUiResource.f16657c) && AbstractC6405j.m14274b(this.f16658d, barcodeUiResource.f16658d) && AbstractC6405j.m14274b(this.f16659e, barcodeUiResource.f16659e);
    }

    public final int hashCode() {
        return this.f16659e.hashCode() + AbstractC6317a.m14159c(AbstractC6317a.m14159c(AbstractC6317a.m14159c(this.f16655a.hashCode() * 31, 31, this.f16656b), 31, this.f16657c), 31, this.f16658d);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BarcodeUiResource(actions=");
        sb2.append(this.f16655a);
        sb2.append(", title=");
        sb2.append(this.f16656b);
        sb2.append(", body=");
        AbstractC0073a.m146B(sb2, this.f16657c, ", bodyTts=", this.f16658d, ", snackBarTitle=");
        return AbstractC0073a.m167s(sb2, this.f16659e, ")");
    }
}
