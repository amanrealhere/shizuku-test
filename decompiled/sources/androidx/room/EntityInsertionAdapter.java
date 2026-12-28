package androidx.room;

import androidx.sqlite.p018db.SupportSQLiteStatement;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import nu.C7654d;
import p083d4.C3905q0;

/* JADX INFO: loaded from: classes.dex */
public abstract class EntityInsertionAdapter extends AbstractC0685x0 {
    public abstract void bind(SupportSQLiteStatement supportSQLiteStatement, Object obj);

    public final void insert(Object obj) {
        SupportSQLiteStatement supportSQLiteStatementAcquire = acquire();
        try {
            bind(supportSQLiteStatementAcquire, obj);
            supportSQLiteStatementAcquire.executeInsert();
        } finally {
            release(supportSQLiteStatementAcquire);
        }
    }

    public final long insertAndReturnId(Object obj) {
        SupportSQLiteStatement supportSQLiteStatementAcquire = acquire();
        try {
            bind(supportSQLiteStatementAcquire, obj);
            return supportSQLiteStatementAcquire.executeInsert();
        } finally {
            release(supportSQLiteStatementAcquire);
        }
    }

    public final long[] insertAndReturnIdsArray(Collection<Object> entities) {
        AbstractC6405j.m14278f(entities, "entities");
        SupportSQLiteStatement supportSQLiteStatementAcquire = acquire();
        try {
            long[] jArr = new long[entities.size()];
            int i11 = 0;
            for (Object obj : entities) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    AbstractC7333p.m15785o();
                    throw null;
                }
                bind(supportSQLiteStatementAcquire, obj);
                jArr[i11] = supportSQLiteStatementAcquire.executeInsert();
                i11 = i12;
            }
            release(supportSQLiteStatementAcquire);
            return jArr;
        } catch (Throwable th2) {
            release(supportSQLiteStatementAcquire);
            throw th2;
        }
    }

    public final Long[] insertAndReturnIdsArrayBox(Collection<Object> entities) {
        AbstractC6405j.m14278f(entities, "entities");
        SupportSQLiteStatement supportSQLiteStatementAcquire = acquire();
        Iterator<Object> it = entities.iterator();
        try {
            int size = entities.size();
            Long[] lArr = new Long[size];
            for (int i11 = 0; i11 < size; i11++) {
                bind(supportSQLiteStatementAcquire, it.next());
                lArr[i11] = Long.valueOf(supportSQLiteStatementAcquire.executeInsert());
            }
            release(supportSQLiteStatementAcquire);
            return lArr;
        } catch (Throwable th2) {
            release(supportSQLiteStatementAcquire);
            throw th2;
        }
    }

    public final List<Long> insertAndReturnIdsList(Object[] entities) {
        AbstractC6405j.m14278f(entities, "entities");
        SupportSQLiteStatement supportSQLiteStatementAcquire = acquire();
        try {
            C7654d c7654dM15775e = AbstractC7333p.m15775e();
            for (Object obj : entities) {
                bind(supportSQLiteStatementAcquire, obj);
                c7654dM15775e.add(Long.valueOf(supportSQLiteStatementAcquire.executeInsert()));
            }
            return AbstractC7333p.m15773c(c7654dM15775e);
        } finally {
            release(supportSQLiteStatementAcquire);
        }
    }

    public final void insert(Object[] entities) {
        AbstractC6405j.m14278f(entities, "entities");
        SupportSQLiteStatement supportSQLiteStatementAcquire = acquire();
        try {
            for (Object obj : entities) {
                bind(supportSQLiteStatementAcquire, obj);
                supportSQLiteStatementAcquire.executeInsert();
            }
            release(supportSQLiteStatementAcquire);
        } catch (Throwable th2) {
            release(supportSQLiteStatementAcquire);
            throw th2;
        }
    }

    public final Long[] insertAndReturnIdsArrayBox(Object[] entities) {
        AbstractC6405j.m14278f(entities, "entities");
        SupportSQLiteStatement supportSQLiteStatementAcquire = acquire();
        C3905q0 c3905q0M14280h = AbstractC6405j.m14280h(entities);
        try {
            int length = entities.length;
            Long[] lArr = new Long[length];
            for (int i11 = 0; i11 < length; i11++) {
                bind(supportSQLiteStatementAcquire, c3905q0M14280h.next());
                lArr[i11] = Long.valueOf(supportSQLiteStatementAcquire.executeInsert());
            }
            release(supportSQLiteStatementAcquire);
            return lArr;
        } catch (Throwable th2) {
            release(supportSQLiteStatementAcquire);
            throw th2;
        }
    }

    public final List<Long> insertAndReturnIdsList(Collection<Object> entities) {
        AbstractC6405j.m14278f(entities, "entities");
        SupportSQLiteStatement supportSQLiteStatementAcquire = acquire();
        try {
            C7654d c7654dM15775e = AbstractC7333p.m15775e();
            Iterator<T> it = entities.iterator();
            while (it.hasNext()) {
                bind(supportSQLiteStatementAcquire, it.next());
                c7654dM15775e.add(Long.valueOf(supportSQLiteStatementAcquire.executeInsert()));
            }
            return AbstractC7333p.m15773c(c7654dM15775e);
        } finally {
            release(supportSQLiteStatementAcquire);
        }
    }

    public final long[] insertAndReturnIdsArray(Object[] entities) {
        AbstractC6405j.m14278f(entities, "entities");
        SupportSQLiteStatement supportSQLiteStatementAcquire = acquire();
        try {
            long[] jArr = new long[entities.length];
            int length = entities.length;
            int i11 = 0;
            int i12 = 0;
            while (i11 < length) {
                int i13 = i12 + 1;
                bind(supportSQLiteStatementAcquire, entities[i11]);
                jArr[i12] = supportSQLiteStatementAcquire.executeInsert();
                i11++;
                i12 = i13;
            }
            release(supportSQLiteStatementAcquire);
            return jArr;
        } catch (Throwable th2) {
            release(supportSQLiteStatementAcquire);
            throw th2;
        }
    }

    public final void insert(Iterable<Object> entities) {
        AbstractC6405j.m14278f(entities, "entities");
        SupportSQLiteStatement supportSQLiteStatementAcquire = acquire();
        try {
            Iterator<Object> it = entities.iterator();
            while (it.hasNext()) {
                bind(supportSQLiteStatementAcquire, it.next());
                supportSQLiteStatementAcquire.executeInsert();
            }
            release(supportSQLiteStatementAcquire);
        } catch (Throwable th2) {
            release(supportSQLiteStatementAcquire);
            throw th2;
        }
    }
}
