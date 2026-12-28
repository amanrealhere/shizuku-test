package p233j4;

import java.io.FileInputStream;
import java.nio.channels.FileLock;
import my.C7414b;
import su.AbstractC9529c;

/* JADX INFO: renamed from: j4.o0 */
/* JADX INFO: loaded from: classes.dex */
public final class C6074o0 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public boolean f27085H;

    /* JADX INFO: renamed from: L */
    public /* synthetic */ Object f27086L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ C6076p0 f27087M;

    /* JADX INFO: renamed from: Q */
    public int f27088Q;

    /* JADX INFO: renamed from: e */
    public C7414b f27089e;

    /* JADX INFO: renamed from: f */
    public FileInputStream f27090f;

    /* JADX INFO: renamed from: s */
    public FileLock f27091s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6074o0(C6076p0 c6076p0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f27087M = c6076p0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f27086L = obj;
        this.f27088Q |= Integer.MIN_VALUE;
        return this.f27087M.mo13852b(null, this);
    }
}
