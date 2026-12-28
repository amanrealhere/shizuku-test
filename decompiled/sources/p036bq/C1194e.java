package p036bq;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.jvm.internal.AbstractC6405j;
import p513vy.C10867i;
import p513vy.C10871k;
import p513vy.EnumC10872k0;

/* JADX INFO: renamed from: bq.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C1194e {

    /* JADX INFO: renamed from: a */
    public boolean f5078a;

    /* JADX INFO: renamed from: b */
    public boolean f5079b;

    /* JADX INFO: renamed from: c */
    public Object f5080c;

    /* JADX INFO: renamed from: d */
    public Serializable f5081d;

    public C1194e(int i11) {
        switch (i11) {
            case 2:
                this.f5078a = true;
                break;
            default:
                this.f5080c = new C1192c();
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    public C10871k m2894a() {
        return new C10871k(this.f5078a, this.f5079b, (String[]) this.f5080c, (String[]) this.f5081d);
    }

    /* JADX INFO: renamed from: b */
    public void m2895b(String... cipherSuites) {
        AbstractC6405j.m14278f(cipherSuites, "cipherSuites");
        if (!this.f5078a) {
            throw new IllegalArgumentException("no cipher suites for cleartext connections");
        }
        if (cipherSuites.length == 0) {
            throw new IllegalArgumentException("At least one cipher suite is required");
        }
        this.f5080c = (String[]) cipherSuites.clone();
    }

    /* JADX INFO: renamed from: c */
    public void m2896c(C10867i... cipherSuites) {
        AbstractC6405j.m14278f(cipherSuites, "cipherSuites");
        if (!this.f5078a) {
            throw new IllegalArgumentException("no cipher suites for cleartext connections");
        }
        ArrayList arrayList = new ArrayList(cipherSuites.length);
        for (C10867i c10867i : cipherSuites) {
            arrayList.add(c10867i.f43280a);
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        m2895b((String[]) Arrays.copyOf(strArr, strArr.length));
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [java.io.Serializable, java.lang.String[]] */
    /* JADX INFO: renamed from: d */
    public void m2897d(String... tlsVersions) {
        AbstractC6405j.m14278f(tlsVersions, "tlsVersions");
        if (!this.f5078a) {
            throw new IllegalArgumentException("no TLS versions for cleartext connections");
        }
        if (tlsVersions.length == 0) {
            throw new IllegalArgumentException("At least one TLS version is required");
        }
        this.f5081d = (String[]) tlsVersions.clone();
    }

    /* JADX INFO: renamed from: e */
    public void m2898e(EnumC10872k0... enumC10872k0Arr) {
        if (!this.f5078a) {
            throw new IllegalArgumentException("no TLS versions for cleartext connections");
        }
        ArrayList arrayList = new ArrayList(enumC10872k0Arr.length);
        for (EnumC10872k0 enumC10872k0 : enumC10872k0Arr) {
            arrayList.add(enumC10872k0.m20254a());
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        m2897d((String[]) Arrays.copyOf(strArr, strArr.length));
    }
}
