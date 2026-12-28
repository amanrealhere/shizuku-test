package p169g6;

import android.content.Context;
import androidx.sqlite.p018db.SupportSQLiteDatabase;
import androidx.sqlite.p018db.SupportSQLiteOpenHelper;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6866o;
import p008a7.C0153r;
import p083d4.AbstractC3915v0;
import p522w9.AbstractC11248pe;

/* JADX INFO: renamed from: g6.i */
/* JADX INFO: loaded from: classes.dex */
public final class C5086i implements SupportSQLiteOpenHelper {

    /* JADX INFO: renamed from: a */
    public final Context f23918a;

    /* JADX INFO: renamed from: b */
    public final String f23919b;

    /* JADX INFO: renamed from: c */
    public final AbstractC3915v0 f23920c;

    /* JADX INFO: renamed from: d */
    public final boolean f23921d;

    /* JADX INFO: renamed from: e */
    public final boolean f23922e;

    /* JADX INFO: renamed from: f */
    public final C6866o f23923f;

    /* JADX INFO: renamed from: s */
    public boolean f23924s;

    public C5086i(Context context, String str, AbstractC3915v0 callback, boolean z9, boolean z11) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(callback, "callback");
        this.f23918a = context;
        this.f23919b = str;
        this.f23920c = callback;
        this.f23921d = z9;
        this.f23922e = z11;
        this.f23923f = AbstractC11248pe.m20529b(new C0153r(24, this));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        C6866o c6866o = this.f23923f;
        if (c6866o.mo429b()) {
            ((C5085h) c6866o.getValue()).close();
        }
    }

    @Override // androidx.sqlite.p018db.SupportSQLiteOpenHelper
    public final String getDatabaseName() {
        return this.f23919b;
    }

    @Override // androidx.sqlite.p018db.SupportSQLiteOpenHelper
    public final SupportSQLiteDatabase getWritableDatabase() {
        return ((C5085h) this.f23923f.getValue()).m12545a(true);
    }

    @Override // androidx.sqlite.p018db.SupportSQLiteOpenHelper
    public final void setWriteAheadLoggingEnabled(boolean z9) {
        C6866o c6866o = this.f23923f;
        if (c6866o.mo429b()) {
            ((C5085h) c6866o.getValue()).setWriteAheadLoggingEnabled(z9);
        }
        this.f23924s = z9;
    }
}
