package androidx.room;

import androidx.sqlite.SQLiteConnection;

/* JADX INFO: renamed from: androidx.room.s0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0675s0 implements RoomOpenDelegateMarker {

    /* JADX INFO: renamed from: a */
    public final int f3292a;

    /* JADX INFO: renamed from: b */
    public final String f3293b;

    /* JADX INFO: renamed from: c */
    public final String f3294c;

    public AbstractC0675s0(int i11, String str, String str2) {
        this.f3292a = i11;
        this.f3293b = str;
        this.f3294c = str2;
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo393a(SQLiteConnection sQLiteConnection);

    /* JADX INFO: renamed from: b */
    public abstract void mo394b(SQLiteConnection sQLiteConnection);

    /* JADX INFO: renamed from: c */
    public abstract void mo395c(SQLiteConnection sQLiteConnection);

    /* JADX INFO: renamed from: d */
    public abstract void mo396d(SQLiteConnection sQLiteConnection);

    /* JADX INFO: renamed from: e */
    public abstract void mo397e(SQLiteConnection sQLiteConnection);

    /* JADX INFO: renamed from: f */
    public abstract void mo398f(SQLiteConnection sQLiteConnection);

    /* JADX INFO: renamed from: g */
    public abstract C0673r0 mo399g(SQLiteConnection sQLiteConnection);
}
