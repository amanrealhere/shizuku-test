package p566xx;

import java.nio.charset.Charset;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: xx.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC12151a {

    /* JADX INFO: renamed from: a */
    public static final Charset f46090a;

    /* JADX INFO: renamed from: b */
    public static volatile Charset f46091b;

    /* JADX INFO: renamed from: c */
    public static volatile Charset f46092c;

    static {
        Charset charsetForName = Charset.forName("UTF-8");
        AbstractC6405j.m14277e(charsetForName, "forName(...)");
        f46090a = charsetForName;
        AbstractC6405j.m14277e(Charset.forName("UTF-16"), "forName(...)");
        AbstractC6405j.m14277e(Charset.forName("UTF-16BE"), "forName(...)");
        AbstractC6405j.m14277e(Charset.forName("UTF-16LE"), "forName(...)");
        AbstractC6405j.m14277e(Charset.forName("US-ASCII"), "forName(...)");
        AbstractC6405j.m14277e(Charset.forName("ISO-8859-1"), "forName(...)");
    }
}
