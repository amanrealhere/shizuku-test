package com.samsung.android.app.smartcapture.solution.model;

import ad.InterfaceC0241b;
import com.samsung.android.scloud.lib.platform.api.ScpmApiContract;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;
import p330ny.InterfaceC7696a;
import p330ny.InterfaceC7702g;
import p409qy.InterfaceC8732b;
import p434ry.AbstractC9354z0;
import p434ry.C9325p1;
import py.InterfaceC8354g;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0087\b\u0018\u0000 \u00102\u00020\u0001:\u0002\u0011\u0010R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0016X\u0097\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\n\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001a\u0010\f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006¨\u0006\u0012"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/model/OpenGraphSocialMedia;", "Lcom/samsung/android/app/smartcapture/solution/model/StructuredData;", "", "a", "Ljava/lang/String;", "getRawData", "()Ljava/lang/String;", "rawData", "b", "getPackageName", ScpmApiContract.Key.PACKAGE_NAME, "c", "globalBrandName", "d", "getUrl", "url", "Companion", "$serializer", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC7702g
public final /* data */ class OpenGraphSocialMedia implements StructuredData {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @InterfaceC0241b("RawData")
    private final String rawData;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @InterfaceC0241b("PackageName")
    private final String packageName;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @InterfaceC0241b("GlobalBrandName")
    private final String globalBrandName;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @InterfaceC0241b("Url")
    private final String url;

    @Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/model/OpenGraphSocialMedia$Companion;", "", "<init>", "()V", "Lny/a;", "Lcom/samsung/android/app/smartcapture/solution/model/OpenGraphSocialMedia;", "serializer", "()Lny/a;", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        public final InterfaceC7696a serializer() {
            return OpenGraphSocialMedia$$serializer.f16711a;
        }

        private Companion() {
        }
    }

    public OpenGraphSocialMedia(String str, String globalBrandName, String str2) {
        AbstractC6405j.m14278f(globalBrandName, "globalBrandName");
        this.rawData = null;
        this.packageName = str;
        this.globalBrandName = globalBrandName;
        this.url = str2;
    }

    /* JADX INFO: renamed from: b */
    public static final void m7890b(OpenGraphSocialMedia openGraphSocialMedia, InterfaceC8732b interfaceC8732b, InterfaceC8354g interfaceC8354g) {
        if (interfaceC8732b.mo17903v(interfaceC8354g) || openGraphSocialMedia.rawData != null) {
            interfaceC8732b.mo17900s(interfaceC8354g, 0, C9325p1.f38324a, openGraphSocialMedia.rawData);
        }
        interfaceC8732b.mo17893B(interfaceC8354g, 1, openGraphSocialMedia.packageName);
        interfaceC8732b.mo17893B(interfaceC8354g, 2, openGraphSocialMedia.globalBrandName);
        if (!interfaceC8732b.mo17903v(interfaceC8354g) && openGraphSocialMedia.url == null) {
            return;
        }
        interfaceC8732b.mo17900s(interfaceC8354g, 3, C9325p1.f38324a, openGraphSocialMedia.url);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getGlobalBrandName() {
        return this.globalBrandName;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OpenGraphSocialMedia)) {
            return false;
        }
        OpenGraphSocialMedia openGraphSocialMedia = (OpenGraphSocialMedia) obj;
        return AbstractC6405j.m14274b(this.rawData, openGraphSocialMedia.rawData) && AbstractC6405j.m14274b(this.packageName, openGraphSocialMedia.packageName) && AbstractC6405j.m14274b(this.globalBrandName, openGraphSocialMedia.globalBrandName) && AbstractC6405j.m14274b(this.url, openGraphSocialMedia.url);
    }

    public final int hashCode() {
        String str = this.rawData;
        int iM14159c = AbstractC6317a.m14159c(AbstractC6317a.m14159c((str == null ? 0 : str.hashCode()) * 31, 31, this.packageName), 31, this.globalBrandName);
        String str2 = this.url;
        return iM14159c + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        String str = this.rawData;
        String str2 = this.packageName;
        return AbstractC0073a.m168t(AbstractC8471a.m17555p("OpenGraphSocialMedia(rawData=", str, ", packageName=", str2, ", globalBrandName="), this.globalBrandName, ", url=", this.url, ")");
    }

    public /* synthetic */ OpenGraphSocialMedia(String str, int i11, String str2, String str3, String str4) {
        if (6 != (i11 & 6)) {
            AbstractC9354z0.m18522i(i11, 6, OpenGraphSocialMedia$$serializer.f16711a.getDescriptor());
            throw null;
        }
        if ((i11 & 1) == 0) {
            this.rawData = null;
        } else {
            this.rawData = str;
        }
        this.packageName = str2;
        this.globalBrandName = str3;
        if ((i11 & 8) == 0) {
            this.url = null;
        } else {
            this.url = str4;
        }
    }
}
