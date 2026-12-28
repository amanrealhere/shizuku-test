package p008a7;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.sqlite.p018db.SupportSQLiteDatabase;
import kotlin.jvm.internal.AbstractC6405j;
import p007a6.AbstractC0118a;

/* JADX INFO: renamed from: a7.h */
/* JADX INFO: loaded from: classes.dex */
public final class C0133h extends AbstractC0118a {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f371c = 1;

    /* JADX INFO: renamed from: d */
    public final Context f372d;

    public C0133h(Context context, int i11, int i12) {
        super(i11, i12);
        this.f372d = context;
    }

    @Override // p007a6.AbstractC0118a
    /* JADX INFO: renamed from: b */
    public final void mo339b(SupportSQLiteDatabase db2) {
        switch (this.f371c) {
            case 0:
                AbstractC6405j.m14278f(db2, "db");
                if (this.f306b >= 10) {
                    db2.execSQL("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"reschedule_needed", 1});
                    return;
                } else {
                    this.f372d.getSharedPreferences("androidx.work.util.preferences", 0).edit().putBoolean("reschedule_needed", true).apply();
                    return;
                }
            default:
                AbstractC6405j.m14278f(db2, "db");
                db2.execSQL("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
                Context context = this.f372d;
                SharedPreferences sharedPreferences = context.getSharedPreferences("androidx.work.util.preferences", 0);
                if (sharedPreferences.contains("reschedule_needed") || sharedPreferences.contains("last_cancel_all_time_ms")) {
                    long j11 = sharedPreferences.getLong("last_cancel_all_time_ms", 0L);
                    long j12 = sharedPreferences.getBoolean("reschedule_needed", false) ? 1L : 0L;
                    db2.beginTransaction();
                    try {
                        db2.execSQL("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"last_cancel_all_time_ms", Long.valueOf(j11)});
                        db2.execSQL("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"reschedule_needed", Long.valueOf(j12)});
                        sharedPreferences.edit().clear().apply();
                        db2.setTransactionSuccessful();
                        db2.endTransaction();
                    } catch (Throwable th2) {
                        db2.endTransaction();
                        throw th2;
                    }
                }
                SharedPreferences sharedPreferences2 = context.getSharedPreferences("androidx.work.util.id", 0);
                if (sharedPreferences2.contains("next_job_scheduler_id") || sharedPreferences2.contains("next_job_scheduler_id")) {
                    int i11 = sharedPreferences2.getInt("next_job_scheduler_id", 0);
                    int i12 = sharedPreferences2.getInt("next_alarm_manager_id", 0);
                    db2.beginTransaction();
                    try {
                        db2.execSQL("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"next_job_scheduler_id", Integer.valueOf(i11)});
                        db2.execSQL("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"next_alarm_manager_id", Integer.valueOf(i12)});
                        sharedPreferences2.edit().clear().apply();
                        db2.setTransactionSuccessful();
                        return;
                    } finally {
                        db2.endTransaction();
                    }
                }
                return;
        }
    }

    public C0133h(Context context) {
        super(9, 10);
        this.f372d = context;
    }
}
