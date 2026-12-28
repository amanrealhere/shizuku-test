package p097dn;

import android.app.Application;
import android.content.ContentValues;
import android.net.Uri;
import aq.C0726b0;
import com.samsung.android.sivs.p073ai.sdkcommon.translation.TranslationConst;
import p143f9.C4678k;
import p474u9.AbstractC10217o7;
import p474u9.AbstractC10227p7;
import p522w9.AbstractC11268qf;
import p522w9.AbstractC11358vd;

/* JADX INFO: renamed from: dn.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C4004a extends AbstractC11268qf {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f20776a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ long f20777b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C0726b0 f20778c;

    public C4004a(C0726b0 c0726b0, String str, long j11) {
        this.f20778c = c0726b0;
        this.f20776a = str;
        this.f20777b = j11;
    }

    /* JADX INFO: renamed from: a */
    public final void m11438a(String str, String str2, String str3) {
        ((Application) this.f20778c.f3519b).getSharedPreferences(AbstractC10227p7.m19490a("SATerms"), 0).edit().putLong(this.f20776a, this.f20777b).apply();
        m11439b(false);
    }

    /* JADX INFO: renamed from: b */
    public final void m11439b(boolean z9) {
        C0726b0 c0726b0 = this.f20778c;
        Application application = (Application) c0726b0.f3519b;
        if (910701000 <= AbstractC11358vd.m20604a(application.getApplicationContext())) {
            Uri uri = Uri.parse("content://com.sec.android.log.diagmonagent.sa/registrationHistory");
            ContentValues contentValues = new ContentValues();
            ((C4678k) c0726b0.f3520c).getClass();
            contentValues.put(TranslationConst.KEY_TEXT_TRANSLATION_REQUEST.TID, "414-399-1005648");
            contentValues.put("eventTimestamp", Long.valueOf(this.f20777b));
            contentValues.put("sendTimestamp", Long.valueOf(System.currentTimeMillis()));
            contentValues.put("apiType", (Integer) 11);
            contentValues.put("result", Boolean.valueOf(z9));
            try {
                application.getApplicationContext().getContentResolver().insert(uri, contentValues);
            } catch (Exception e2) {
                AbstractC10217o7.m19482h("Send registration result failed : " + e2.getMessage());
            }
        }
    }
}
