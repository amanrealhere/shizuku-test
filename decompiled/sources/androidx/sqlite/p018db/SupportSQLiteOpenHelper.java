package androidx.sqlite.p018db;

import android.content.Context;
import java.io.Closeable;
import kotlin.jvm.internal.AbstractC6405j;
import p083d4.AbstractC3915v0;

/* JADX INFO: loaded from: classes.dex */
public interface SupportSQLiteOpenHelper extends Closeable {

    public static final class Configuration {

        /* JADX INFO: renamed from: a */
        public final Context f3327a;

        /* JADX INFO: renamed from: b */
        public final String f3328b;

        /* JADX INFO: renamed from: c */
        public final AbstractC3915v0 f3329c;

        /* JADX INFO: renamed from: d */
        public final boolean f3330d;

        /* JADX INFO: renamed from: e */
        public final boolean f3331e;

        public Configuration(Context context, String str, AbstractC3915v0 callback, boolean z9, boolean z11) {
            AbstractC6405j.m14278f(context, "context");
            AbstractC6405j.m14278f(callback, "callback");
            this.f3327a = context;
            this.f3328b = str;
            this.f3329c = callback;
            this.f3330d = z9;
            this.f3331e = z11;
        }
    }

    String getDatabaseName();

    SupportSQLiteDatabase getWritableDatabase();

    void setWriteAheadLoggingEnabled(boolean z9);
}
