package p591yo;

import com.samsung.android.ocr.AbstractC2834b;
import kotlin.jvm.internal.AbstractC6405j;
import p566xx.AbstractC12165o;

/* JADX INFO: renamed from: yo.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C12819c {

    /* JADX INFO: renamed from: a */
    public final String f47406a;

    public C12819c(String str) {
        this.f47406a = str;
        if (AbstractC12165o.m21648C(str)) {
            throw new IllegalArgumentException("originPackageName must not be blank");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C12819c) && AbstractC6405j.m14274b(this.f47406a, ((C12819c) obj).f47406a);
    }

    public final int hashCode() {
        return this.f47406a.hashCode();
    }

    public final String toString() {
        return AbstractC2834b.m8493j("SpacRequestMetadata(originPackageName=", this.f47406a, ")");
    }
}
