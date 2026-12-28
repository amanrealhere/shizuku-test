package p187h7;

import androidx.room.RoomDatabase;
import kotlin.jvm.internal.AbstractC6405j;
import p474u9.AbstractC10319z;

/* JADX INFO: renamed from: h7.j */
/* JADX INFO: loaded from: classes.dex */
public final class C5341j {

    /* JADX INFO: renamed from: a */
    public final RoomDatabase f24737a;

    /* JADX INFO: renamed from: b */
    public final C5333b f24738b = new C5333b(2);

    public C5341j(RoomDatabase roomDatabase) {
        this.f24737a = roomDatabase;
    }

    /* JADX INFO: renamed from: a */
    public C5339h m12819a(C5342k c5342k) {
        String workSpecId = c5342k.f24739a;
        int i11 = c5342k.f24740b;
        AbstractC6405j.m14278f(workSpecId, "workSpecId");
        return (C5339h) AbstractC10319z.m19575c(this.f24737a, true, false, new C5340i(workSpecId, i11, 0));
    }
}
