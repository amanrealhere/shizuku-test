package p278l5;

import android.icu.text.DecimalFormatSymbols;
import java.util.Formatter;
import java.util.Locale;

/* JADX INFO: renamed from: l5.v */
/* JADX INFO: loaded from: classes.dex */
public final class C6613v implements InterfaceC6609r {

    /* JADX INFO: renamed from: a */
    public final StringBuilder f28913a;

    /* JADX INFO: renamed from: b */
    public char f28914b;

    /* JADX INFO: renamed from: c */
    public Formatter f28915c;

    /* JADX INFO: renamed from: d */
    public final Object[] f28916d;

    public C6613v() {
        StringBuilder sb2 = new StringBuilder();
        this.f28913a = sb2;
        this.f28916d = new Object[1];
        Locale locale = Locale.getDefault();
        this.f28915c = new Formatter(sb2, locale);
        this.f28914b = DecimalFormatSymbols.getInstance(locale).getZeroDigit();
    }
}
