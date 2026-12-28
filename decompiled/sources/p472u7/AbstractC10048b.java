package p472u7;

import com.samsung.android.app.smartcapture.datastore.Configuration;
import p417r7.C8914b;

/* JADX INFO: renamed from: u7.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10048b {

    /* JADX INFO: renamed from: a */
    public int f41088a;

    public AbstractC10048b() {
        this.f41088a = 0;
    }

    /* JADX INFO: renamed from: a */
    public void mo19311a(int i11) {
    }

    /* JADX INFO: renamed from: b */
    public final void m19312b(int i11) throws C8914b {
        int i12 = (~mo19310d()) & i11;
        if (i12 == 0) {
            mo19311a(i11);
            return;
        }
        throw new C8914b("The option bit(s) 0x" + Integer.toHexString(i12) + " are invalid!", Configuration.ScreenAiEngineConfiguration.FORCEAIVERSIONOVER20271_FIELD_NUMBER);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m19313c(int i11) {
        return (this.f41088a & i11) != 0;
    }

    /* JADX INFO: renamed from: d */
    public abstract int mo19310d();

    /* JADX INFO: renamed from: e */
    public final void m19314e(int i11, boolean z9) {
        int i12;
        if (z9) {
            i12 = i11 | this.f41088a;
        } else {
            i12 = (~i11) & this.f41088a;
        }
        this.f41088a = i12;
    }

    public final boolean equals(Object obj) {
        return this.f41088a == ((AbstractC10048b) obj).f41088a;
    }

    public final int hashCode() {
        return this.f41088a;
    }

    public final String toString() {
        return "0x" + Integer.toHexString(this.f41088a);
    }

    public AbstractC10048b(int i11) throws C8914b {
        this.f41088a = 0;
        m19312b(i11);
        m19312b(i11);
        this.f41088a = i11;
    }
}
