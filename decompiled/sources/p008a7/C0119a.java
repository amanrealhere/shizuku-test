package p008a7;

import androidx.room.C0624a0;
import androidx.sqlite.p018db.SupportSQLiteDatabase;
import kotlin.jvm.internal.AbstractC6405j;
import p606z6.C13042j;

/* JADX INFO: renamed from: a7.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0119a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f307a = 1;

    /* JADX INFO: renamed from: b */
    public final Object f308b;

    public C0119a(C0624a0 c0624a0) {
        this.f308b = c0624a0;
    }

    /* JADX INFO: renamed from: a */
    public final void m340a(SupportSQLiteDatabase db2) {
        switch (this.f307a) {
            case 0:
                AbstractC6405j.m14278f(db2, "db");
                db2.beginTransaction();
                try {
                    StringBuilder sb2 = new StringBuilder("DELETE FROM workspec WHERE state IN (2, 3, 5) AND (last_enqueue_time + minimum_retention_duration) < ");
                    ((C13042j) this.f308b).getClass();
                    sb2.append(System.currentTimeMillis() - AbstractC0159u.f459a);
                    sb2.append(" AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))");
                    db2.execSQL(sb2.toString());
                    db2.setTransactionSuccessful();
                    return;
                } finally {
                    db2.endTransaction();
                }
            default:
                AbstractC6405j.m14278f(db2, "db");
                ((C0624a0) this.f308b).invoke(db2);
                return;
        }
    }

    public C0119a(C13042j clock) {
        AbstractC6405j.m14278f(clock, "clock");
        this.f308b = clock;
    }
}
