package p511vw;

import java.io.IOException;

/* JADX INFO: renamed from: vw.t */
/* JADX INFO: loaded from: classes2.dex */
public final class C10843t extends IOException {

    /* JADX INFO: renamed from: a */
    public AbstractC10811a f43168a;

    public C10843t(String str) {
        super(str);
        this.f43168a = null;
    }

    /* JADX INFO: renamed from: b */
    public static C10843t m20222b() {
        return new C10843t("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either than the input has been truncated or that an embedded message misreported its own length.");
    }

    /* JADX INFO: renamed from: a */
    public final void m20223a(AbstractC10835m abstractC10835m) {
        this.f43168a = abstractC10835m;
    }
}
