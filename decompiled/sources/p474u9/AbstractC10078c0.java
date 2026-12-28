package p474u9;

import androidx.sqlite.SQLiteConnection;
import kotlin.jvm.internal.AbstractC6405j;
import p113e6.InterfaceC4197a;
import p578y9.AbstractC12489ke;

/* JADX INFO: renamed from: u9.c0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10078c0 {
    /* JADX INFO: renamed from: a */
    public static final long m19332a(SQLiteConnection sQLiteConnection) {
        if (m19333b(sQLiteConnection) == 0) {
            return -1L;
        }
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0("SELECT last_insert_rowid()");
        try {
            interfaceC4197aMo2099d0.step();
            long j11 = interfaceC4197aMo2099d0.getLong(0);
            AbstractC12489ke.m21999a(interfaceC4197aMo2099d0, null);
            return j11;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AbstractC12489ke.m21999a(interfaceC4197aMo2099d0, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static final int m19333b(SQLiteConnection connection) {
        AbstractC6405j.m14278f(connection, "connection");
        InterfaceC4197a interfaceC4197aMo2099d0 = connection.mo2099d0("SELECT changes()");
        try {
            interfaceC4197aMo2099d0.step();
            int i11 = (int) interfaceC4197aMo2099d0.getLong(0);
            AbstractC12489ke.m21999a(interfaceC4197aMo2099d0, null);
            return i11;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AbstractC12489ke.m21999a(interfaceC4197aMo2099d0, th2);
                throw th3;
            }
        }
    }
}
