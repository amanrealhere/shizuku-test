package androidx.room;

import androidx.sqlite.p018db.SupportSQLiteStatement;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.jvm.internal.AbstractC6405j;
import p008a7.C0153r;
import p522w9.AbstractC11248pe;

/* JADX INFO: renamed from: androidx.room.x0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0685x0 {
    private final RoomDatabase database;
    private final AtomicBoolean lock = new AtomicBoolean(false);
    private final Lazy stmt$delegate = AbstractC11248pe.m20529b(new C0153r(5, this));

    public AbstractC0685x0(RoomDatabase roomDatabase) {
        this.database = roomDatabase;
    }

    /* JADX INFO: renamed from: a */
    public final SupportSQLiteStatement m2097a() {
        return this.database.compileStatement(createQuery());
    }

    public SupportSQLiteStatement acquire() {
        assertNotMainThread();
        return this.lock.compareAndSet(false, true) ? (SupportSQLiteStatement) this.stmt$delegate.getValue() : m2097a();
    }

    public void assertNotMainThread() {
        this.database.assertNotMainThread();
    }

    public abstract String createQuery();

    public void release(SupportSQLiteStatement statement) {
        AbstractC6405j.m14278f(statement, "statement");
        if (statement == ((SupportSQLiteStatement) this.stmt$delegate.getValue())) {
            this.lock.set(false);
        }
    }
}
