package p154fs;

import p355os.AbstractC7974c;
import p355os.C7978e;
import rs.AbstractC9152d;

/* JADX INFO: renamed from: fs.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C4861k extends AbstractC9152d {

    /* JADX INFO: renamed from: a */
    public final C7978e f23246a;

    /* JADX INFO: renamed from: b */
    public final long f23247b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f23248c;

    public C4861k(C7978e c7978e, Object obj) {
        this.f23248c = obj;
        if (c7978e == null) {
            C7978e c7978e2 = AbstractC7974c.f33859a;
            c7978e = AbstractC7974c.f33860b;
        }
        this.f23246a = c7978e;
        this.f23247b = ((byte[]) obj).length;
    }

    @Override // rs.AbstractC9154f
    /* JADX INFO: renamed from: a */
    public final Long mo2899a() {
        return Long.valueOf(this.f23247b);
    }

    @Override // rs.AbstractC9154f
    /* JADX INFO: renamed from: b */
    public final C7978e mo2900b() {
        return this.f23246a;
    }

    @Override // rs.AbstractC9152d
    /* JADX INFO: renamed from: e */
    public final byte[] mo12335e() {
        return (byte[]) this.f23248c;
    }
}
