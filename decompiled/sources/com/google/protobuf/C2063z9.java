package com.google.protobuf;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.google.protobuf.z9 */
/* JADX INFO: loaded from: classes.dex */
public final class C2063z9 {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ int f8354f = 0;

    /* JADX INFO: renamed from: a */
    public List f8355a;

    /* JADX INFO: renamed from: b */
    public List f8356b;

    /* JADX INFO: renamed from: c */
    public List f8357c;

    /* JADX INFO: renamed from: d */
    public List f8358d;

    /* JADX INFO: renamed from: e */
    public List f8359e;

    static {
        new C2051y9().m4763a();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2063z9)) {
            return false;
        }
        C2063z9 c2063z9 = (C2063z9) obj;
        return Arrays.equals(new Object[]{this.f8355a, this.f8356b, this.f8357c, this.f8358d, this.f8359e}, new Object[]{c2063z9.f8355a, c2063z9.f8356b, c2063z9.f8357c, c2063z9.f8358d, c2063z9.f8359e});
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f8355a, this.f8356b, this.f8357c, this.f8358d, this.f8359e});
    }
}
