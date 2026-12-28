package p124en;

import android.content.Context;
import android.content.SharedPreferences;
import java.net.URL;
import java.util.concurrent.TimeUnit;
import p474u9.AbstractC10217o7;
import p474u9.AbstractC10227p7;

/* JADX INFO: renamed from: en.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C4275b {

    /* JADX INFO: renamed from: a */
    public long f21535a;

    /* JADX INFO: renamed from: b */
    public int f21536b;

    /* JADX INFO: renamed from: c */
    public final Object f21537c;

    public C4275b(long j11, int i11, byte[] bArr) {
        this.f21535a = j11;
        this.f21536b = i11;
        this.f21537c = bArr;
    }

    /* JADX INFO: renamed from: a */
    public boolean m11735a() {
        SharedPreferences sharedPreferencesM19491b = AbstractC10227p7.m19491b((Context) this.f21537c);
        if (this.f21535a == 0) {
            this.f21535a = sharedPreferencesM19491b.getLong("deleteCountResetTime", 0L);
            this.f21536b = sharedPreferencesM19491b.getInt("deleteCount", 0);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (TimeUnit.DAYS.toMillis(1L) + this.f21535a >= jCurrentTimeMillis) {
            boolean z9 = this.f21536b < 5;
            if (!z9) {
                AbstractC10217o7.m19480f("SDK operation was stopped for 24 hours due to excessive delete API calls");
            }
            return z9;
        }
        AbstractC10217o7.m19480f("Initialize delete api call counting");
        this.f21535a = jCurrentTimeMillis;
        this.f21536b = 0;
        SharedPreferences.Editor editorEdit = sharedPreferencesM19491b.edit();
        editorEdit.putInt("deleteCount", this.f21536b);
        editorEdit.putLong("deleteCountResetTime", this.f21535a).apply();
        return true;
    }

    public C4275b(Context context) {
        this.f21537c = context;
    }

    public C4275b(int i11, URL url, long j11) {
        this.f21536b = i11;
        this.f21537c = url;
        this.f21535a = j11;
    }
}
