package p474u9;

import android.database.SQLException;
import androidx.sqlite.SQLiteConnection;
import kotlin.jvm.internal.AbstractC6405j;
import p113e6.InterfaceC4197a;
import p578y9.AbstractC12489ke;

/* JADX INFO: renamed from: u9.l7 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10184l7 {
    /* JADX INFO: renamed from: a */
    public static final void m19463a(String sql, SQLiteConnection sQLiteConnection) {
        AbstractC6405j.m14278f(sQLiteConnection, "<this>");
        AbstractC6405j.m14278f(sql, "sql");
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0(sql);
        try {
            interfaceC4197aMo2099d0.step();
            AbstractC12489ke.m21999a(interfaceC4197aMo2099d0, null);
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
    public static final void m19464b(int i11, String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Error code: " + i11);
        if (str != null) {
            sb2.append(", message: ".concat(str));
        }
        throw new SQLException(sb2.toString());
    }
}
