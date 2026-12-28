package p439s2;

import android.os.LocaleList;
import android.text.style.LocaleSpan;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import mu.AbstractC7333p;
import p384q2.C8492a;
import p384q2.C8493b;
import p413r2.C8828e;

/* JADX INFO: renamed from: s2.a */
/* JADX INFO: loaded from: classes.dex */
public final class C9390a {

    /* JADX INFO: renamed from: a */
    public static final C9390a f38698a = new C9390a();

    /* JADX INFO: renamed from: a */
    public final Object m18529a(C8493b c8493b) {
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(c8493b, 10));
        Iterator<E> it = c8493b.iterator();
        while (it.hasNext()) {
            arrayList.add(((C8492a) it.next()).f36006a);
        }
        Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
        return new LocaleSpan(new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length)));
    }

    /* JADX INFO: renamed from: b */
    public final void m18530b(C8828e c8828e, C8493b c8493b) {
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(c8493b, 10));
        Iterator<E> it = c8493b.iterator();
        while (it.hasNext()) {
            arrayList.add(((C8492a) it.next()).f36006a);
        }
        Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
        c8828e.setTextLocales(new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length)));
    }
}
