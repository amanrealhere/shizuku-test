package p187h7;

import ai.C0261d;
import androidx.room.RoomDatabase;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.AbstractC6405j;
import p474u9.AbstractC10319z;

/* JADX INFO: renamed from: h7.y */
/* JADX INFO: loaded from: classes.dex */
public final class C5356y {

    /* JADX INFO: renamed from: a */
    public final RoomDatabase f24808a;

    /* JADX INFO: renamed from: b */
    public final C5333b f24809b = new C5333b(6);

    public C5356y(RoomDatabase roomDatabase) {
        this.f24808a = roomDatabase;
    }

    /* JADX INFO: renamed from: a */
    public void m12835a(String id2, Set tags) {
        AbstractC6405j.m14278f(id2, "id");
        AbstractC6405j.m14278f(tags, "tags");
        Iterator it = tags.iterator();
        while (it.hasNext()) {
            AbstractC10319z.m19575c(this.f24808a, false, true, new C0261d(22, this, new C5355x((String) it.next(), id2)));
        }
    }
}
