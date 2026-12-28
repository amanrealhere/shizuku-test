package androidx.sqlite;

import lu.C6862k;
import p113e6.InterfaceC4197a;

/* JADX INFO: loaded from: classes.dex */
public interface SQLiteConnection extends AutoCloseable {
    /* JADX INFO: renamed from: d0 */
    InterfaceC4197a mo2099d0(String str);

    default boolean inTransaction() {
        throw new C6862k(this + " does not implement inTransaction().");
    }
}
