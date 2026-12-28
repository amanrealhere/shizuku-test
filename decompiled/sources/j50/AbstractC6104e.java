package j50;

import android.content.Context;
import androidx.room.C0639f0;
import kotlin.jvm.internal.AbstractC6405j;
import net.zetetic.database.sqlcipher.SQLiteDatabaseConfiguration;
import p566xx.AbstractC12165o;

/* JADX INFO: renamed from: j50.e */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6104e {

    /* JADX INFO: renamed from: a */
    public static C6103d f27193a = null;

    /* JADX INFO: renamed from: b */
    public static boolean f27194b = false;

    /* JADX INFO: renamed from: a */
    public static final C0639f0 m13877a(Context context, String str, Class cls) {
        AbstractC6405j.m14278f(context, "context");
        if (AbstractC12165o.m21648C(str)) {
            throw new IllegalArgumentException("Cannot build a database with null or empty name. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder");
        }
        if (str.equals(SQLiteDatabaseConfiguration.MEMORY_DB_PATH)) {
            throw new IllegalArgumentException("Cannot build a database with the special name ':memory:'. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder");
        }
        return new C0639f0(context, str, cls);
    }

    /* JADX INFO: renamed from: b */
    public static final void m13878b(String str) {
        System.err.println("SLF4J: " + str);
    }
}
