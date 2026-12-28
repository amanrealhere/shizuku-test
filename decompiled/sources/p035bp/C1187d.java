package p035bp;

import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: bp.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C1187d {

    /* JADX INFO: renamed from: a */
    public final String f5049a;

    /* JADX INFO: renamed from: b */
    public final String f5050b;

    /* JADX INFO: renamed from: c */
    public final List f5051c;

    /* JADX INFO: renamed from: d */
    public final EnumC1185b f5052d;

    /* JADX INFO: renamed from: e */
    public final C1188e f5053e;

    /* JADX INFO: renamed from: f */
    public final C1184a f5054f;

    /* JADX INFO: renamed from: g */
    public final C1189f f5055g;

    /* JADX INFO: renamed from: h */
    public final List f5056h;

    public C1187d(String appName, String appId, List policyEndpoints, EnumC1185b logLevel, C1188e timeout, C1184a certificateContents, C1189f transparencyReportConfig, List models) {
        AbstractC6405j.m14278f(appName, "appName");
        AbstractC6405j.m14278f(appId, "appId");
        AbstractC6405j.m14278f(policyEndpoints, "policyEndpoints");
        AbstractC6405j.m14278f(logLevel, "logLevel");
        AbstractC6405j.m14278f(timeout, "timeout");
        AbstractC6405j.m14278f(certificateContents, "certificateContents");
        AbstractC6405j.m14278f(transparencyReportConfig, "transparencyReportConfig");
        AbstractC6405j.m14278f(models, "models");
        this.f5049a = appName;
        this.f5050b = appId;
        this.f5051c = policyEndpoints;
        this.f5052d = logLevel;
        this.f5053e = timeout;
        this.f5054f = certificateContents;
        this.f5055g = transparencyReportConfig;
        this.f5056h = models;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1187d)) {
            return false;
        }
        C1187d c1187d = (C1187d) obj;
        return AbstractC6405j.m14274b(this.f5049a, c1187d.f5049a) && AbstractC6405j.m14274b(this.f5050b, c1187d.f5050b) && AbstractC6405j.m14274b(this.f5051c, c1187d.f5051c) && this.f5052d == c1187d.f5052d && AbstractC6405j.m14274b(this.f5053e, c1187d.f5053e) && AbstractC6405j.m14274b(this.f5054f, c1187d.f5054f) && AbstractC6405j.m14274b(this.f5055g, c1187d.f5055g) && AbstractC6405j.m14274b(this.f5056h, c1187d.f5056h);
    }

    public final int hashCode() {
        int iHashCode = this.f5053e.hashCode() + ((this.f5052d.hashCode() + AbstractC8471a.m17541b(AbstractC6317a.m14159c(this.f5049a.hashCode() * 31, 31, this.f5050b), 31, this.f5051c)) * 31);
        this.f5054f.getClass();
        return this.f5056h.hashCode() + AbstractC0073a.m151c((this.f5055g.hashCode() + (iHashCode * 961)) * 31, 31, false);
    }

    public final String toString() {
        StringBuilder sbM17555p = AbstractC8471a.m17555p("SpacConfig(appName=", this.f5049a, ", appId=", this.f5050b, ", policyEndpoints=");
        sbM17555p.append(this.f5051c);
        sbM17555p.append(", logLevel=");
        sbM17555p.append(this.f5052d);
        sbM17555p.append(", timeout=");
        sbM17555p.append(this.f5053e);
        sbM17555p.append(", certificateContents=[REDACTED], transparencyReportConfig=");
        sbM17555p.append(this.f5055g);
        sbM17555p.append(", hasExplicitTransparencyReportConfig=false, models=");
        sbM17555p.append(this.f5056h);
        sbM17555p.append(")");
        return sbM17555p.toString();
    }
}
