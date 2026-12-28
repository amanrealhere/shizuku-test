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
@Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\r\b\u0087\b\u0018\u0000 \r2\u00020\u0001:\u0002\u000e\rR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0016X\u0097\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\n\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001a\u0010\f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006¨\u0006\u000f"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/model/OpenGraphCommunication;", "Lcom/samsung/android/app/smartcapture/solution/model/StructuredData;", "", "a", "Ljava/lang/String;", "getRawData", "()Ljava/lang/String;", "rawData", "b", "getPackageName", ScpmApiContract.Key.PACKAGE_NAME, "c", "globalBrandName", "Companion", "$serializer", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC7702g
public final /* data */ class OpenGraphCommunication implements StructuredData {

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

    @Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/model/OpenGraphCommunication$Companion;", "", "<init>", "()V", "Lny/a;", "Lcom/samsung/android/app/smartcapture/solution/model/OpenGraphCommunication;", "serializer", "()Lny/a;", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        public final InterfaceC7696a serializer() {
            return OpenGraphCommunication$$serializer.f16706a;
        }

        private Companion() {
        }
    }

    public OpenGraphCommunication(String str, String globalBrandName) {
        AbstractC6405j.m14278f(globalBrandName, "globalBrandName");
        this.rawData = null;
        this.packageName = str;
        this.globalBrandName = globalBrandName;
    }

    /* JADX INFO: renamed from: b */
    public static final void m7888b(OpenGraphCommunication openGraphCommunication, InterfaceC8732b interfaceC8732b, InterfaceC8354g interfaceC8354g) {
        if (interfaceC8732b.mo17903v(interfaceC8354g) || openGraphCommunication.rawData != null) {
            interfaceC8732b.mo17900s(interfaceC8354g, 0, C9325p1.f38324a, openGraphCommunication.rawData);
        }
        interfaceC8732b.mo17893B(interfaceC8354g, 1, openGraphCommunication.packageName);
        interfaceC8732b.mo17893B(interfaceC8354g, 2, openGraphCommunication.globalBrandName);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getGlobalBrandName() {
        return this.globalBrandName;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OpenGraphCommunication)) {
            return false;
        }
        OpenGraphCommunication openGraphCommunication = (OpenGraphCommunication) obj;
        return AbstractC6405j.m14274b(this.rawData, openGraphCommunication.rawData) && AbstractC6405j.m14274b(this.packageName, openGraphCommunication.packageName) && AbstractC6405j.m14274b(this.globalBrandName, openGraphCommunication.globalBrandName);
    }

    public final int hashCode() {
        String str = this.rawData;
        return this.globalBrandName.hashCode() + AbstractC6317a.m14159c((str == null ? 0 : str.hashCode()) * 31, 31, this.packageName);
    }

    public final String toString() {
        String str = this.rawData;
        String str2 = this.packageName;
        return AbstractC0073a.m167s(AbstractC8471a.m17555p("OpenGraphCommunication(rawData=", str, ", packageName=", str2, ", globalBrandName="), this.globalBrandName, ")");
    }

    public /* synthetic */ OpenGraphCommunication(int i11, String str, String str2, String str3) {
        if (6 != (i11 & 6)) {
            AbstractC9354z0.m18522i(i11, 6, OpenGraphCommunication$$serializer.f16706a.getDescriptor());
            throw null;
        }
        if ((i11 & 1) == 0) {
            this.rawData = null;
        } else {
            this.rawData = str;
        }
        this.packageName = str2;
        this.globalBrandName = str3;
    }
}
