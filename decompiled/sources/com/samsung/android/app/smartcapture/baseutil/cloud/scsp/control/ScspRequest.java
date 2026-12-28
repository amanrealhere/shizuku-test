package com.samsung.android.app.smartcapture.baseutil.cloud.scsp.control;

import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/cloud/scsp/control/ScspRequest;", "", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class ScspRequest {

    /* JADX INFO: renamed from: a */
    public final String f12911a;

    /* JADX INFO: renamed from: b */
    public final String f12912b;

    /* JADX INFO: renamed from: c */
    public final String f12913c;

    /* JADX INFO: renamed from: d */
    public final String f12914d;

    /* JADX INFO: renamed from: e */
    public final String f12915e;

    /* JADX INFO: renamed from: f */
    public final String f12916f;

    public ScspRequest(String str, String str2, String str3, String str4, String str5, String fileName) {
        AbstractC6405j.m14278f(fileName, "fileName");
        this.f12911a = str;
        this.f12912b = str2;
        this.f12913c = str3;
        this.f12914d = str4;
        this.f12915e = str5;
        this.f12916f = fileName;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScspRequest)) {
            return false;
        }
        ScspRequest scspRequest = (ScspRequest) obj;
        return AbstractC6405j.m14274b(this.f12911a, scspRequest.f12911a) && AbstractC6405j.m14274b(this.f12912b, scspRequest.f12912b) && AbstractC6405j.m14274b(this.f12913c, scspRequest.f12913c) && AbstractC6405j.m14274b(this.f12914d, scspRequest.f12914d) && AbstractC6405j.m14274b(this.f12915e, scspRequest.f12915e) && AbstractC6405j.m14274b(this.f12916f, scspRequest.f12916f);
    }

    public final int hashCode() {
        return this.f12916f.hashCode() + AbstractC6317a.m14159c(AbstractC6317a.m14159c(AbstractC6317a.m14159c(AbstractC6317a.m14159c(this.f12911a.hashCode() * 31, 31, this.f12912b), 31, this.f12913c), 31, this.f12914d), 31, this.f12915e);
    }

    public final String toString() {
        StringBuilder sbM17555p = AbstractC8471a.m17555p("ScspRequest(contentKey=", this.f12911a, ", directoryName=", this.f12912b, ", localResourceVersion=");
        AbstractC0073a.m146B(sbM17555p, this.f12913c, ", keyETag=", this.f12914d, ", keyVersion=");
        return AbstractC0073a.m168t(sbM17555p, this.f12915e, ", fileName=", this.f12916f, ")");
    }
}
