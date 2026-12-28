package md;

import ac.C0222h;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Log;
import ca.AbstractC1611i;
import ca.C1615m;
import com.samsung.android.app.smartcapture.solution.solutionadapter.mlkit.MlkitModelDownloadRequester;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutionException;
import p088d9.C3973c;
import p088d9.C3975e;
import p116e9.C4213e;
import p116e9.InterfaceC4210b;
import p143f9.C4679l;
import p172g9.AbstractC5116s;
import p238j9.C6118b;
import p259k9.C6337j;
import p390q9.C8550a;
import p390q9.C8553d;
import p457t9.C9764e;
import p457t9.C9771l;
import p457t9.C9781v;
import p474u9.AbstractC10144i0;
import p500v9.C10736h;

/* JADX INFO: renamed from: md.j */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7255j {

    /* JADX INFO: renamed from: a */
    public static final C3973c[] f30721a = new C3973c[0];

    /* JADX INFO: renamed from: b */
    public static final C3973c f30722b;

    /* JADX INFO: renamed from: c */
    public static final C3973c f30723c;

    /* JADX INFO: renamed from: d */
    public static final C3973c f30724d;

    /* JADX INFO: renamed from: e */
    public static final C3973c f30725e;

    /* JADX INFO: renamed from: f */
    public static final C3973c f30726f;

    /* JADX INFO: renamed from: g */
    public static final C3973c f30727g;

    /* JADX INFO: renamed from: h */
    public static final C3973c f30728h;

    /* JADX INFO: renamed from: i */
    public static final C9771l f30729i;

    /* JADX INFO: renamed from: j */
    public static final C9771l f30730j;

    static {
        C3973c c3973c = new C3973c("vision.barcode", 1L);
        f30722b = c3973c;
        C3973c c3973c2 = new C3973c("vision.custom.ica", 1L);
        C3973c c3973c3 = new C3973c("vision.face", 1L);
        C3973c c3973c4 = new C3973c("vision.ica", 1L);
        C3973c c3973c5 = new C3973c("vision.ocr", 1L);
        f30723c = c3973c5;
        f30724d = new C3973c("mlkit.ocr.chinese", 1L);
        f30725e = new C3973c("mlkit.ocr.common", 1L);
        f30726f = new C3973c("mlkit.ocr.devanagari", 1L);
        f30727g = new C3973c("mlkit.ocr.japanese", 1L);
        f30728h = new C3973c("mlkit.ocr.korean", 1L);
        C3973c c3973c6 = new C3973c("mlkit.langid", 1L);
        C3973c c3973c7 = new C3973c("mlkit.nlclassifier", 1L);
        C3973c c3973c8 = new C3973c("tflite_dynamite", 1L);
        C3973c c3973c9 = new C3973c("mlkit.barcode.ui", 1L);
        C3973c c3973c10 = new C3973c("mlkit.smartreply", 1L);
        C0222h c0222h = new C0222h((byte) 0, 14);
        c0222h.m546u("barcode", c3973c);
        c0222h.m546u("custom_ica", c3973c2);
        c0222h.m546u("face", c3973c3);
        c0222h.m546u("ica", c3973c4);
        c0222h.m546u("ocr", c3973c5);
        c0222h.m546u("langid", c3973c6);
        c0222h.m546u("nlclassifier", c3973c7);
        c0222h.m546u("tflite_dynamite", c3973c8);
        c0222h.m546u("barcode_ui", c3973c9);
        c0222h.m546u("smart_reply", c3973c10);
        C9764e c9764e = (C9764e) c0222h.f678d;
        if (c9764e != null) {
            throw c9764e.m19012a();
        }
        C9771l c9771lM19013a = C9771l.m19013a(c0222h.f676b, (Object[]) c0222h.f677c, c0222h);
        C9764e c9764e2 = (C9764e) c0222h.f678d;
        if (c9764e2 != null) {
            throw c9764e2.m19012a();
        }
        f30729i = c9771lM19013a;
        C0222h c0222h2 = new C0222h((byte) 0, 14);
        c0222h2.m546u("com.google.android.gms.vision.barcode", c3973c);
        c0222h2.m546u("com.google.android.gms.vision.custom.ica", c3973c2);
        c0222h2.m546u("com.google.android.gms.vision.face", c3973c3);
        c0222h2.m546u("com.google.android.gms.vision.ica", c3973c4);
        c0222h2.m546u("com.google.android.gms.vision.ocr", c3973c5);
        c0222h2.m546u("com.google.android.gms.mlkit.langid", c3973c6);
        c0222h2.m546u("com.google.android.gms.mlkit.nlclassifier", c3973c7);
        c0222h2.m546u("com.google.android.gms.tflite_dynamite", c3973c8);
        c0222h2.m546u("com.google.android.gms.mlkit_smartreply", c3973c10);
        C9764e c9764e3 = (C9764e) c0222h2.f678d;
        if (c9764e3 != null) {
            throw c9764e3.m19012a();
        }
        C9771l c9771lM19013a2 = C9771l.m19013a(c0222h2.f676b, (Object[]) c0222h2.f677c, c0222h2);
        C9764e c9764e4 = (C9764e) c0222h2.f678d;
        if (c9764e4 != null) {
            throw c9764e4.m19012a();
        }
        f30730j = c9771lM19013a2;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m15608a(Context context, List list) {
        C3975e.f20693b.getClass();
        if (C3975e.m11411a(context) < 221500000) {
            try {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    C8553d.m17642c(context, C8553d.f36153b, (String) it.next());
                }
                return true;
            } catch (C8550a unused) {
                return false;
            }
        }
        try {
            C1615m c1615mM14188d = new C6337j(context, C6337j.f27963j, InterfaceC4210b.f21325a, C4213e.f21327c).m14188d(new C7262q(m15611d(f30730j, list), 1));
            C10736h c10736h = new C10736h(11);
            c1615mM14188d.getClass();
            c1615mM14188d.m3456a(AbstractC1611i.f6536a, c10736h);
            return ((C6118b) AbstractC10144i0.m19390a(c1615mM14188d)).f27225a;
        } catch (InterruptedException | ExecutionException e2) {
            Log.e("OptionalModuleUtils", "Failed to complete the task of features availability check", e2);
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m15609b(Context context, List list) {
        C3975e.f20693b.getClass();
        if (C3975e.m11411a(context) >= 221500000) {
            m15610c(context, m15611d(f30729i, list));
            return;
        }
        Intent intent = new Intent();
        intent.setClassName("com.google.android.gms", "com.google.android.gms.vision.DependencyBroadcastReceiverProxy");
        intent.setAction("com.google.android.gms.vision.DEPENDENCY");
        intent.putExtra("com.google.android.gms.vision.DEPENDENCIES", TextUtils.join(",", list));
        intent.putExtra("requester_app_package", context.getApplicationInfo().packageName);
        context.sendBroadcast(intent);
    }

    /* JADX INFO: renamed from: c */
    public static void m15610c(Context context, C3973c[] c3973cArr) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C7262q(c3973cArr, 0));
        C1615m c1615mM14189e = new C6337j(context, C6337j.f27963j, InterfaceC4210b.f21325a, C4213e.f21327c).m14189e(new C4679l(arrayList, (MlkitModelDownloadRequester.ModuleInstallProgressListener) null));
        C9781v c9781v = new C9781v();
        c1615mM14189e.getClass();
        c1615mM14189e.m3456a(AbstractC1611i.f6536a, c9781v);
    }

    /* JADX INFO: renamed from: d */
    public static C3973c[] m15611d(C9771l c9771l, List list) {
        C3973c[] c3973cArr = new C3973c[list.size()];
        for (int i11 = 0; i11 < list.size(); i11++) {
            C3973c c3973c = (C3973c) c9771l.get(list.get(i11));
            AbstractC5116s.m12595e(c3973c);
            c3973cArr[i11] = c3973c;
        }
        return c3973cArr;
    }
}
