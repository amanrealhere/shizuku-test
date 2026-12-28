package p472u7;

import com.samsung.android.app.smartcapture.datastore.Configuration;
import p417r7.C8914b;

/* JADX INFO: renamed from: u7.d */
/* JADX INFO: loaded from: classes.dex */
public final class C10050d extends AbstractC10048b {

    /* JADX INFO: renamed from: b */
    public int f41090b;

    public C10050d() {
        this.f41090b = -1;
    }

    @Override // p472u7.AbstractC10048b
    /* JADX INFO: renamed from: a */
    public final void mo19311a(int i11) throws C8914b {
        if ((i11 & 256) > 0 && (i11 & 512) > 0) {
            throw new C8914b("IsStruct and IsArray options are mutually exclusive", Configuration.ScreenAiEngineConfiguration.FORCEAIVERSIONOVER20271_FIELD_NUMBER);
        }
        if ((i11 & 2) > 0 && (i11 & 768) > 0) {
            throw new C8914b("Structs and arrays can't have \"value\" options", Configuration.ScreenAiEngineConfiguration.FORCEAIVERSIONOVER20271_FIELD_NUMBER);
        }
    }

    @Override // p472u7.AbstractC10048b
    /* JADX INFO: renamed from: d */
    public final int mo19310d() {
        return -1610604558;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m19315f() {
        return (this.f41088a & 768) > 0;
    }

    /* JADX INFO: renamed from: g */
    public final void m19316g(boolean z9) {
        m19314e(256, z9);
    }

    public C10050d(int i11) {
        super(i11);
        this.f41090b = -1;
    }
}
