package com.samsung.android.app.smartcapture.solution.feature.context;

import java.net.URL;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/feature/context/ScreenMetaData;", "", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class ScreenMetaData {

    /* JADX INFO: renamed from: a */
    public final String f16492a;

    /* JADX INFO: renamed from: b */
    public final String f16493b;

    /* JADX INFO: renamed from: c */
    public final String f16494c;

    /* JADX INFO: renamed from: d */
    public final URL f16495d;

    public ScreenMetaData(String str, String str2, String str3, URL url) {
        this.f16492a = str;
        this.f16493b = str2;
        this.f16494c = str3;
        this.f16495d = url;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScreenMetaData)) {
            return false;
        }
        ScreenMetaData screenMetaData = (ScreenMetaData) obj;
        return AbstractC6405j.m14274b(this.f16492a, screenMetaData.f16492a) && AbstractC6405j.m14274b(this.f16493b, screenMetaData.f16493b) && AbstractC6405j.m14274b(this.f16494c, screenMetaData.f16494c) && AbstractC6405j.m14274b(this.f16495d, screenMetaData.f16495d);
    }

    public final int hashCode() {
        String str = this.f16492a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f16493b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f16494c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        URL url = this.f16495d;
        return (iHashCode3 + (url != null ? url.hashCode() : 0)) * 31;
    }

    public final String toString() {
        StringBuilder sbM17555p = AbstractC8471a.m17555p("ScreenMetaData(packageName=", this.f16492a, ", componentName=", this.f16493b, ", appName=");
        sbM17555p.append(this.f16494c);
        sbM17555p.append(", url=");
        sbM17555p.append(this.f16495d);
        sbM17555p.append(", debugEntity=null)");
        return sbM17555p.toString();
    }
}
