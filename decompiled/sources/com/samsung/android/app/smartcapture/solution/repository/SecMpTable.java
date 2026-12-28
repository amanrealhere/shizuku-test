package com.samsung.android.app.smartcapture.solution.repository;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Result;
import p004a3.AbstractC0073a;
import p522w9.AbstractC11267qe;
import p610zc.C13107k;
import p610zc.C13108l;
import p610zc.EnumC13103h;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/repository/SecMpTable;", "", "<init>", "()V", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class SecMpTable {

    /* JADX INFO: renamed from: a */
    public static final SecMpTable f16941a = new SecMpTable();

    /* JADX INFO: renamed from: b */
    public static final LoggerBase f16942b;

    /* JADX INFO: renamed from: c */
    public static final C13107k f16943c;

    static {
        Logger.f13199a.getClass();
        f16942b = Logger.Companion.m6513b("SecMpTable");
        C13108l c13108l = new C13108l();
        EnumC13103h enumC13103h = EnumC13103h.UPPER_CAMEL_CASE;
        Objects.requireNonNull(enumC13103h);
        c13108l.f48302c = enumC13103h;
        f16943c = new C13107k(c13108l);
    }

    private SecMpTable() {
    }

    /* JADX INFO: renamed from: a */
    public static void m8030a(Context context, ContentValues contentValues, boolean z9) {
        if (m8031b(context, "content://secmedia/cmh/capture_tag", contentValues, z9)) {
            return;
        }
        f16942b.m6514d("capture_tag is not available, falling back to legacy scene table", new Object[0]);
        ContentValues contentValues2 = new ContentValues(contentValues);
        contentValues2.put("scene_type", (Integer) 4);
        m8031b(context, "content://secmedia/cmh/scene", contentValues2, z9);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0055 A[Catch: all -> 0x0029, TryCatch #0 {all -> 0x0029, blocks: (B:3:0x0007, B:6:0x0010, B:8:0x001e, B:14:0x002d, B:16:0x003d, B:22:0x0078, B:17:0x0055, B:21:0x0061), top: B:31:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x005f  */
    /* JADX WARN: Code duplicated, block: B:20:0x0060  */
    /* JADX INFO: renamed from: b */
    public static boolean m8031b(Context context, String str, ContentValues contentValues, boolean z9) {
        Object objM20541a;
        String strValueOf;
        LoggerBase loggerBase = f16942b;
        try {
            Uri uri = Uri.parse(str);
            boolean z11 = true;
            if (z9) {
                ContentResolver contentResolver = context.getContentResolver();
                Long asLong = contentValues.getAsLong("sec_media_id");
                if (asLong == null || (strValueOf = String.valueOf(asLong.longValue())) == null) {
                    strValueOf = "0";
                }
                int iUpdate = contentResolver.update(uri, contentValues, "sec_media_id =? AND scene_name =?", new String[]{strValueOf, contentValues.getAsString("scene_name")});
                if (iUpdate > 0) {
                    loggerBase.m6514d("contentValues updated " + iUpdate + " on " + str, new Object[0]);
                } else {
                    if (context.getContentResolver().insert(uri, contentValues) != null) {
                        z11 = false;
                    }
                    loggerBase.m6514d("contentValues inserted=" + z11 + " on " + str, new Object[0]);
                }
            } else {
                if (context.getContentResolver().insert(uri, contentValues) != null) {
                    z11 = false;
                }
                loggerBase.m6514d("contentValues inserted=" + z11 + " on " + str, new Object[0]);
            }
            objM20541a = Boolean.valueOf(z11);
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a != null) {
            loggerBase.mo6510b(AbstractC0073a.m162n("write on ", str, " failed: ", thM14262a.getMessage()), new Object[0]);
            objM20541a = Boolean.FALSE;
        }
        return ((Boolean) objM20541a).booleanValue();
    }
}
