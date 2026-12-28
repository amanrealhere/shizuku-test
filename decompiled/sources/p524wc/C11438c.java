package p524wc;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import p476uc.InterfaceC10371f;
import p476uc.InterfaceC10372g;

/* JADX INFO: renamed from: wc.c */
/* JADX INFO: loaded from: classes.dex */
public final class C11438c implements InterfaceC10371f {

    /* JADX INFO: renamed from: a */
    public static final SimpleDateFormat f44345a;

    static {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
        f44345a = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
    }

    @Override // p476uc.InterfaceC10366a
    /* JADX INFO: renamed from: a */
    public final void mo17302a(Object obj, Object obj2) {
        ((InterfaceC10372g) obj2).mo19417c(f44345a.format((Date) obj));
    }
}
