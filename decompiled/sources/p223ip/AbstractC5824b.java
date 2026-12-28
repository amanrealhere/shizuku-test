package p223ip;

import android.content.Context;
import android.database.Cursor;
import androidx.room.C0639f0;
import com.sec.spac.core.data.local.p075db.AppDatabase;
import com.sec.spac.core.data.local.p075db.converter.ListConverters;
import j50.AbstractC6104e;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import net.zetetic.database.sqlcipher.SupportOpenHelperFactory;
import p007a6.AbstractC0118a;
import p474u9.AbstractC10177l0;
import p578y9.AbstractC12417gd;
import p610zc.C13107k;

/* JADX INFO: renamed from: ip.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5824b {

    /* JADX INFO: renamed from: a */
    public static final C5823a f26332a = new C5823a(1, 2, 0);

    /* JADX INFO: renamed from: b */
    public static final C5823a f26333b = new C5823a(2, 3, 1);

    /* JADX INFO: renamed from: c */
    public static final C5823a f26334c = new C5823a(3, 4, 2);

    /* JADX INFO: renamed from: d */
    public static final C5823a f26335d = new C5823a(4, 5, 3);

    /* JADX INFO: renamed from: e */
    public static final C5823a f26336e = new C5823a(5, 6, 4);

    /* JADX INFO: renamed from: f */
    public static final C5823a f26337f = new C5823a(6, 7, 5);

    /* JADX INFO: renamed from: g */
    public static final C5823a f26338g = new C5823a(7, 8, 6);

    /* JADX INFO: renamed from: h */
    public static final C5823a f26339h = new C5823a(8, 9, 7);

    /* JADX INFO: renamed from: i */
    public static final C5823a f26340i = new C5823a(9, 10, 8);

    /* JADX INFO: renamed from: a */
    public static AppDatabase m13394a(Context context, C13107k c13107k, String str, byte[] bArr) {
        C0639f0 c0639f0M13877a = AbstractC6104e.m13877a(context, str, AppDatabase.class);
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        AbstractC6405j.m14277e(bArrCopyOf, "copyOf(...)");
        c0639f0M13877a.f3157h = new SupportOpenHelperFactory(bArrCopyOf);
        c0639f0M13877a.f3154e.add(new ListConverters(c13107k));
        c0639f0M13877a.f3165p = true;
        c0639f0M13877a.f3166q = true;
        c0639f0M13877a.f3167r = true;
        ArrayList arrayList = new ArrayList();
        arrayList.add(f26332a);
        arrayList.add(f26333b);
        arrayList.add(f26334c);
        arrayList.add(f26335d);
        arrayList.add(f26336e);
        arrayList.add(f26337f);
        arrayList.add(f26338g);
        arrayList.add(f26339h);
        arrayList.add(f26340i);
        AbstractC0118a[] abstractC0118aArr = (AbstractC0118a[]) arrayList.toArray(new AbstractC0118a[0]);
        c0639f0M13877a.m2067a((AbstractC0118a[]) Arrays.copyOf(abstractC0118aArr, abstractC0118aArr.length));
        return (AppDatabase) c0639f0M13877a.m2068b();
    }

    /* JADX INFO: renamed from: b */
    public static List m13395b(File file) {
        return AbstractC7333p.m15780j(file, new File(AbstractC10177l0.m19441g(file.getAbsolutePath(), "-wal")), new File(AbstractC10177l0.m19441g(file.getAbsolutePath(), "-shm")), new File(AbstractC10177l0.m19441g(file.getAbsolutePath(), "-journal")));
    }

    /* JADX INFO: renamed from: c */
    public static void m13396c(AppDatabase appDatabase) throws IOException {
        Cursor cursorQuery = appDatabase.getOpenHelper().getWritableDatabase().query("SELECT count(*) FROM sqlite_master");
        try {
            cursorQuery.moveToFirst();
            cursorQuery.close();
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AbstractC12417gd.m21935a(cursorQuery, th2);
                throw th3;
            }
        }
    }
}
