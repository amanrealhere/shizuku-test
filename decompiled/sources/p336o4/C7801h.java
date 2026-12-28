package p336o4;

import android.os.Handler;
import android.os.Looper;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import com.google.protobuf.EnumC1814f0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import p005a4.RunnableC0090b;
import p143f9.C4675h;
import p271kx.C6455o;
import p306m8.C7238b;
import p321nd.C7539a;
import p474u9.AbstractC10299x;
import p600z.C12937f;

/* JADX INFO: renamed from: o4.h */
/* JADX INFO: loaded from: classes.dex */
public final class C7801h {

    /* JADX INFO: renamed from: j */
    public static final Object f32592j = new Object();

    /* JADX INFO: renamed from: k */
    public static volatile C7801h f32593k;

    /* JADX INFO: renamed from: a */
    public final ReentrantReadWriteLock f32594a;

    /* JADX INFO: renamed from: b */
    public final C12937f f32595b;

    /* JADX INFO: renamed from: c */
    public volatile int f32596c;

    /* JADX INFO: renamed from: d */
    public final Handler f32597d;

    /* JADX INFO: renamed from: e */
    public final C4675h f32598e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC7800g f32599f;

    /* JADX INFO: renamed from: g */
    public final C7539a f32600g;

    /* JADX INFO: renamed from: h */
    public final int f32601h;

    /* JADX INFO: renamed from: i */
    public final C7796c f32602i;

    public C7801h(C7808o c7808o) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f32594a = reentrantReadWriteLock;
        this.f32596c = 3;
        InterfaceC7800g interfaceC7800g = (InterfaceC7800g) c7808o.f24413b;
        this.f32599f = interfaceC7800g;
        int i11 = c7808o.f24412a;
        this.f32601h = i11;
        this.f32602i = (C7796c) c7808o.f24414c;
        this.f32597d = new Handler(Looper.getMainLooper());
        this.f32595b = new C12937f(null);
        this.f32600g = new C7539a(13);
        C4675h c4675h = new C4675h(this);
        this.f32598e = c4675h;
        reentrantReadWriteLock.writeLock().lock();
        if (i11 == 0) {
            try {
                this.f32596c = 0;
            } catch (Throwable th2) {
                this.f32594a.writeLock().unlock();
                throw th2;
            }
        }
        reentrantReadWriteLock.writeLock().unlock();
        if (m16535b() == 0) {
            try {
                interfaceC7800g.mo16532a(new C7797d(c4675h));
            } catch (Throwable th3) {
                m16537e(th3);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static C7801h m16533a() {
        C7801h c7801h;
        synchronized (f32592j) {
            try {
                c7801h = f32593k;
                if (!(c7801h != null)) {
                    throw new IllegalStateException("EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c7801h;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m16534c() {
        return f32593k != null;
    }

    /* JADX INFO: renamed from: b */
    public final int m16535b() {
        this.f32594a.readLock().lock();
        try {
            return this.f32596c;
        } finally {
            this.f32594a.readLock().unlock();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m16536d() {
        if (!(this.f32601h == 1)) {
            throw new IllegalStateException("Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
        }
        if (m16535b() == 1) {
            return;
        }
        this.f32594a.writeLock().lock();
        try {
            if (this.f32596c == 0) {
                this.f32594a.writeLock().unlock();
                return;
            }
            this.f32596c = 0;
            this.f32594a.writeLock().unlock();
            C4675h c4675h = this.f32598e;
            C7801h c7801h = (C7801h) c4675h.f22888a;
            try {
                c7801h.f32599f.mo16532a(new C7797d(c4675h));
            } catch (Throwable th2) {
                c7801h.m16537e(th2);
            }
        } catch (Throwable th3) {
            this.f32594a.writeLock().unlock();
            throw th3;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m16537e(Throwable th2) {
        ArrayList arrayList = new ArrayList();
        this.f32594a.writeLock().lock();
        try {
            this.f32596c = 2;
            arrayList.addAll(this.f32595b);
            this.f32595b.clear();
            this.f32594a.writeLock().unlock();
            this.f32597d.post(new RunnableC0090b(arrayList, this.f32596c, th2));
        } catch (Throwable th3) {
            this.f32594a.writeLock().unlock();
            throw th3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:108:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:110:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x009f A[Catch: all -> 0x0082, TryCatch #0 {all -> 0x0082, blocks: (B:38:0x005a, B:41:0x005f, B:43:0x0063, B:45:0x0070, B:52:0x008f, B:54:0x0099, B:56:0x009c, B:58:0x009f, B:60:0x00af, B:61:0x00b2), top: B:101:0x005a }] */
    /* JADX WARN: Code duplicated, block: B:60:0x00af A[Catch: all -> 0x0082, TryCatch #0 {all -> 0x0082, blocks: (B:38:0x005a, B:41:0x005f, B:43:0x0063, B:45:0x0070, B:52:0x008f, B:54:0x0099, B:56:0x009c, B:58:0x009f, B:60:0x00af, B:61:0x00b2), top: B:101:0x005a }] */
    /* JADX WARN: Code duplicated, block: B:67:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:86:0x00ff  */
    /* JADX INFO: renamed from: f */
    public final CharSequence m16538f(int i11, int i12, int i13, CharSequence charSequence) throws Throwable {
        Throwable th2;
        CharSequence charSequence2;
        int i14;
        int i15;
        C7813t[] c7813tArr;
        int spanStart;
        if (!(m16535b() == 1)) {
            throw new IllegalStateException("Not initialized yet");
        }
        if (i11 < 0) {
            throw new IllegalArgumentException("start cannot be negative");
        }
        if (i12 < 0) {
            throw new IllegalArgumentException("end cannot be negative");
        }
        if (!(i11 <= i12)) {
            throw new IllegalArgumentException("start should be <= than end");
        }
        C7814u c7814u = null;
        if (charSequence == null) {
            return null;
        }
        if (!(i11 <= charSequence.length())) {
            throw new IllegalArgumentException("start should be < than charSequence length");
        }
        if (!(i12 <= charSequence.length())) {
            throw new IllegalArgumentException("end should be < than charSequence length");
        }
        if (charSequence.length() == 0 || i11 == i12) {
            return charSequence;
        }
        boolean z9 = i13 == 1;
        C7238b c7238b = (C7238b) this.f32598e.f22889b;
        c7238b.getClass();
        boolean z11 = charSequence instanceof C7811r;
        if (z11) {
            ((C7811r) charSequence).m16544a();
        }
        if (z11) {
            c7814u = new C7814u((Spannable) charSequence);
            if (c7814u != null) {
                for (C7813t c7813t : c7813tArr) {
                    spanStart = c7814u.f32632b.getSpanStart(c7813t);
                    int spanEnd = c7814u.f32632b.getSpanEnd(c7813t);
                    if (spanStart != i12) {
                        c7814u.removeSpan(c7813t);
                    }
                    i11 = Math.min(spanStart, i11);
                    i12 = Math.max(spanEnd, i12);
                }
            }
            i14 = i11;
            i15 = i12;
            if (i14 != i15) {
                charSequence2 = charSequence;
                if (!z11) {
                    return charSequence2;
                }
            } else {
                charSequence2 = charSequence;
                if (!z11) {
                    return charSequence2;
                }
            }
            ((C7811r) charSequence2).m16545b();
            return charSequence2;
        }
        try {
            if (charSequence instanceof Spannable) {
                try {
                    c7814u = new C7814u((Spannable) charSequence);
                } catch (Throwable th3) {
                    th = th3;
                    charSequence2 = charSequence;
                    th2 = th;
                    if (!z11) {
                        throw th2;
                    }
                    ((C7811r) charSequence2).m16545b();
                    throw th2;
                }
            } else if ((charSequence instanceof Spanned) && ((Spanned) charSequence).nextSpanTransition(i11 - 1, i12 + 1, C7813t.class) <= i12) {
                c7814u = new C7814u();
                c7814u.f32631a = false;
                c7814u.f32632b = new SpannableString(charSequence);
            }
            if (c7814u != null && (c7813tArr = (C7813t[]) c7814u.f32632b.getSpans(i11, i12, C7813t.class)) != null && c7813tArr.length > 0) {
                while (i < r2) {
                    spanStart = c7814u.f32632b.getSpanStart(c7813t);
                    int spanEnd2 = c7814u.f32632b.getSpanEnd(c7813t);
                    if (spanStart != i12) {
                        c7814u.removeSpan(c7813t);
                    }
                    i11 = Math.min(spanStart, i11);
                    i12 = Math.max(spanEnd2, i12);
                }
            }
            i14 = i11;
            i15 = i12;
            if (i14 != i15 || i14 >= charSequence.length()) {
                charSequence2 = charSequence;
                if (!z11) {
                    return charSequence2;
                }
            } else {
                charSequence2 = charSequence;
                try {
                    C7814u c7814u2 = (C7814u) c7238b.m15543D(charSequence2, i14, i15, EnumC1814f0.EDITION_MAX_VALUE, z9, new C6455o(18, c7814u, (C7539a) c7238b.f30697b));
                    if (c7814u2 != null) {
                        Spannable spannable = c7814u2.f32632b;
                        if (z11) {
                            ((C7811r) charSequence2).m16545b();
                        }
                        return spannable;
                    }
                    if (!z11) {
                        return charSequence2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    if (!z11) {
                        throw th2;
                    }
                    ((C7811r) charSequence2).m16545b();
                    throw th2;
                }
            }
            ((C7811r) charSequence2).m16545b();
            return charSequence2;
        } catch (Throwable th5) {
            th2 = th5;
            charSequence2 = charSequence;
        }
        if (!z11) {
            throw th2;
        }
        ((C7811r) charSequence2).m16545b();
        throw th2;
    }

    /* JADX INFO: renamed from: g */
    public final void m16539g(AbstractC7799f abstractC7799f) {
        AbstractC10299x.m19558a(abstractC7799f, "initCallback cannot be null");
        this.f32594a.writeLock().lock();
        try {
            if (this.f32596c == 1 || this.f32596c == 2) {
                this.f32597d.post(new RunnableC0090b(Arrays.asList(abstractC7799f), this.f32596c, (Throwable) null));
            } else {
                this.f32595b.add(abstractC7799f);
            }
        } finally {
            this.f32594a.writeLock().unlock();
        }
    }
}
