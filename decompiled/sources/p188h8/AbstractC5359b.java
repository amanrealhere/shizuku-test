package p188h8;

import android.util.Log;
import java.util.HashSet;
import p498v7.AbstractC10693d;
import p498v7.EnumC10687a;

/* JADX INFO: renamed from: h8.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5359b {

    /* JADX INFO: renamed from: a */
    public static final C5358a f24815a = new C5358a();

    /* JADX INFO: renamed from: a */
    public static void m12836a() {
        f24815a.getClass();
        EnumC10687a enumC10687a = AbstractC10693d.f42680a;
    }

    /* JADX INFO: renamed from: b */
    public static void m12837b(String str) {
        f24815a.getClass();
        HashSet hashSet = C5358a.f24814a;
        if (hashSet.contains(str)) {
            return;
        }
        Log.w("LOTTIE", str, null);
        hashSet.add(str);
    }

    /* JADX INFO: renamed from: c */
    public static void m12838c(String str, Throwable th2) {
        f24815a.getClass();
        HashSet hashSet = C5358a.f24814a;
        if (hashSet.contains(str)) {
            return;
        }
        Log.w("LOTTIE", str, th2);
        hashSet.add(str);
    }
}
