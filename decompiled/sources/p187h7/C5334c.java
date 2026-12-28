package p187h7;

import androidx.room.RoomDatabase;
import cg.C1700b;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import p474u9.AbstractC10319z;

/* JADX INFO: renamed from: h7.c */
/* JADX INFO: loaded from: classes.dex */
public final class C5334c {

    /* JADX INFO: renamed from: a */
    public final RoomDatabase f24721a;

    /* JADX INFO: renamed from: b */
    public final C5333b f24722b = new C5333b(0);

    public C5334c(RoomDatabase roomDatabase) {
        this.f24721a = roomDatabase;
    }

    /* JADX INFO: renamed from: a */
    public final List m12814a(String id2) {
        AbstractC6405j.m14278f(id2, "id");
        return (List) AbstractC10319z.m19575c(this.f24721a, true, false, new C1700b(id2, 18));
    }
}
