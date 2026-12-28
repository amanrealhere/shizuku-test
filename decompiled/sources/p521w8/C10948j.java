package p521w8;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: w8.j */
/* JADX INFO: loaded from: classes.dex */
public final class C10948j extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: c */
    public static final List f43598c = Arrays.asList(C10946h.f43593b, C10946h.f43594c, C10946h.f43595d, C10946h.f43596e);

    /* JADX INFO: renamed from: a */
    public final int f43599a;

    /* JADX INFO: renamed from: b */
    public boolean f43600b;

    public C10948j(Context context, String str, int i11) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, i11);
        this.f43600b = false;
        this.f43599a = i11;
    }

    /* JADX INFO: renamed from: a */
    public static void m20324a(SQLiteDatabase sQLiteDatabase, int i11, int i12) {
        List list = f43598c;
        if (i12 <= list.size()) {
            while (i11 < i12) {
                ((InterfaceC10947i) list.get(i11)).mo20323a(sQLiteDatabase);
                i11++;
            }
        } else {
            StringBuilder sbM8502s = AbstractC2834b.m8502s("Migration from ", " to ", " was requested, but cannot be performed. Only ", i11, i12);
            sbM8502s.append(list.size());
            sbM8502s.append(" migrations are provided");
            throw new IllegalArgumentException(sbM8502s.toString());
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onConfigure(SQLiteDatabase sQLiteDatabase) {
        this.f43600b = true;
        sQLiteDatabase.rawQuery("PRAGMA busy_timeout=0;", new String[0]).close();
        sQLiteDatabase.setForeignKeyConstraintsEnabled(true);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        if (!this.f43600b) {
            onConfigure(sQLiteDatabase);
        }
        m20324a(sQLiteDatabase, 0, this.f43599a);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i11, int i12) {
        sQLiteDatabase.execSQL("DROP TABLE events");
        sQLiteDatabase.execSQL("DROP TABLE event_metadata");
        sQLiteDatabase.execSQL("DROP TABLE transport_contexts");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS event_payloads");
        if (!this.f43600b) {
            onConfigure(sQLiteDatabase);
        }
        m20324a(sQLiteDatabase, 0, i12);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase sQLiteDatabase) {
        if (this.f43600b) {
            return;
        }
        onConfigure(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i11, int i12) {
        if (!this.f43600b) {
            onConfigure(sQLiteDatabase);
        }
        m20324a(sQLiteDatabase, i11, i12);
    }
}
