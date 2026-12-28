package p187h7;

import ai.C0261d;
import androidx.room.RoomDatabase;
import cg.C1700b;
import p474u9.AbstractC10319z;

/* JADX INFO: renamed from: h7.e */
/* JADX INFO: loaded from: classes.dex */
public final class C5336e {

    /* JADX INFO: renamed from: a */
    public final RoomDatabase f24725a;

    /* JADX INFO: renamed from: b */
    public final C5333b f24726b = new C5333b(1);

    public C5336e(RoomDatabase roomDatabase) {
        this.f24725a = roomDatabase;
    }

    /* JADX INFO: renamed from: a */
    public final Long m12815a(String str) {
        return (Long) AbstractC10319z.m19575c(this.f24725a, true, false, new C1700b(str, 20));
    }

    /* JADX INFO: renamed from: b */
    public final void m12816b(C5335d c5335d) {
        AbstractC10319z.m19575c(this.f24725a, false, true, new C0261d(15, this, c5335d));
    }
}
