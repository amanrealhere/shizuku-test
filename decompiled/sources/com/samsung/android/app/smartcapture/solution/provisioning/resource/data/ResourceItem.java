package com.samsung.android.app.smartcapture.solution.provisioning.resource.data;

import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/provisioning/resource/data/ResourceItem;", "", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class ResourceItem {

    /* JADX INFO: renamed from: a */
    public final String f16926a;

    /* JADX INFO: renamed from: b */
    public final String f16927b;

    /* JADX INFO: renamed from: c */
    public final String f16928c;

    /* JADX INFO: renamed from: d */
    public final String f16929d;

    /* JADX INFO: renamed from: e */
    public final String f16930e;

    public ResourceItem(String str, String str2, String str3, String str4, String str5) {
        this.f16926a = str;
        this.f16927b = str2;
        this.f16928c = str3;
        this.f16929d = str4;
        this.f16930e = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ResourceItem)) {
            return false;
        }
        ResourceItem resourceItem = (ResourceItem) obj;
        return AbstractC6405j.m14274b(this.f16926a, resourceItem.f16926a) && AbstractC6405j.m14274b(this.f16927b, resourceItem.f16927b) && AbstractC6405j.m14274b(this.f16928c, resourceItem.f16928c) && AbstractC6405j.m14274b(this.f16929d, resourceItem.f16929d) && AbstractC6405j.m14274b(this.f16930e, resourceItem.f16930e);
    }

    public final int hashCode() {
        return this.f16930e.hashCode() + AbstractC6317a.m14159c(AbstractC6317a.m14159c(AbstractC6317a.m14159c(this.f16926a.hashCode() * 31, 31, this.f16927b), 31, this.f16928c), 31, this.f16929d);
    }

    public final String toString() {
        StringBuilder sbM17555p = AbstractC8471a.m17555p("ResourceItem(resourceKey=", this.f16926a, ", keyETag=", this.f16927b, ", directoryName=");
        AbstractC0073a.m146B(sbM17555p, this.f16928c, ", localResourceVersion=", this.f16929d, ", keyVersion=");
        return AbstractC0073a.m167s(sbM17555p, this.f16930e, ")");
    }
}
