package p303m5;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.XmlResourceParser;
import androidx.preference.PreferenceGroup;
import androidx.preference.PreferenceScreen;

/* JADX INFO: renamed from: m5.c0 */
/* JADX INFO: loaded from: classes.dex */
public final class C7165c0 {

    /* JADX INFO: renamed from: a */
    public final Context f30454a;

    /* JADX INFO: renamed from: b */
    public long f30455b = 0;

    /* JADX INFO: renamed from: c */
    public SharedPreferences f30456c = null;

    /* JADX INFO: renamed from: d */
    public SharedPreferences.Editor f30457d;

    /* JADX INFO: renamed from: e */
    public boolean f30458e;

    /* JADX INFO: renamed from: f */
    public final String f30459f;

    /* JADX INFO: renamed from: g */
    public PreferenceScreen f30460g;

    /* JADX INFO: renamed from: h */
    public AbstractC7191v f30461h;

    /* JADX INFO: renamed from: i */
    public AbstractC7191v f30462i;

    /* JADX INFO: renamed from: j */
    public AbstractC7191v f30463j;

    public C7165c0(Context context) {
        this.f30454a = context;
        this.f30459f = context.getPackageName() + "_preferences";
    }

    /* JADX INFO: renamed from: a */
    public final SharedPreferences.Editor m15503a() {
        if (!this.f30458e) {
            return m15504b().edit();
        }
        if (this.f30457d == null) {
            this.f30457d = m15504b().edit();
        }
        return this.f30457d;
    }

    /* JADX INFO: renamed from: b */
    public final SharedPreferences m15504b() {
        Context context;
        if (this.f30456c == null && (context = this.f30454a) != null) {
            this.f30456c = context.getSharedPreferences(this.f30459f, 0);
        }
        return this.f30456c;
    }

    /* JADX INFO: renamed from: c */
    public final PreferenceScreen m15505c(Context context, int i11, PreferenceScreen preferenceScreen) {
        this.f30458e = true;
        C7161a0 c7161a0 = new C7161a0(context, this);
        XmlResourceParser xml = context.getResources().getXml(i11);
        try {
            PreferenceGroup preferenceGroupM15501c = c7161a0.m15501c(xml, preferenceScreen);
            xml.close();
            PreferenceScreen preferenceScreen2 = (PreferenceScreen) preferenceGroupM15501c;
            preferenceScreen2.m1653n(this);
            SharedPreferences.Editor editor = this.f30457d;
            if (editor != null) {
                editor.apply();
            }
            this.f30458e = false;
            return preferenceScreen2;
        } catch (Throwable th2) {
            xml.close();
            throw th2;
        }
    }
}
