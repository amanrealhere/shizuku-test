package net.zetetic.database.sqlcipher;

import androidx.sqlite.p018db.InterfaceC0690a;
import androidx.sqlite.p018db.SupportSQLiteOpenHelper;

/* JADX INFO: loaded from: classes2.dex */
public class SupportOpenHelperFactory implements InterfaceC0690a {
    private static final int UNCHANGED = -1;
    private final boolean enableWriteAheadLogging;
    private final SQLiteDatabaseHook hook;
    private final int minimumSupportedVersion;
    private final byte[] password;

    public SupportOpenHelperFactory(byte[] bArr) {
        this(bArr, null, false);
    }

    @Override // androidx.sqlite.p018db.InterfaceC0690a
    public SupportSQLiteOpenHelper create(SupportSQLiteOpenHelper.Configuration configuration) {
        int i11 = this.minimumSupportedVersion;
        return i11 == -1 ? new SupportHelper(configuration, this.password, this.hook, this.enableWriteAheadLogging) : new SupportHelper(configuration, this.password, this.hook, this.enableWriteAheadLogging, i11);
    }

    public SupportOpenHelperFactory(byte[] bArr, SQLiteDatabaseHook sQLiteDatabaseHook, boolean z9) {
        this(bArr, sQLiteDatabaseHook, z9, -1);
    }

    public SupportOpenHelperFactory(byte[] bArr, SQLiteDatabaseHook sQLiteDatabaseHook, boolean z9, int i11) {
        this.password = bArr;
        this.hook = sQLiteDatabaseHook;
        this.enableWriteAheadLogging = z9;
        this.minimumSupportedVersion = i11;
    }
}
