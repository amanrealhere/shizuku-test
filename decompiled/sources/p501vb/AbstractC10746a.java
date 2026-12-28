package p501vb;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;

/* JADX INFO: renamed from: vb.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10746a {

    /* JADX INFO: renamed from: a */
    public static final C10747b f42885a = new C10747b("-_.*", true);

    /* JADX INFO: renamed from: b */
    public static final C10747b f42886b;

    /* JADX INFO: renamed from: c */
    public static final C10747b f42887c;

    /* JADX INFO: renamed from: d */
    public static final C10747b f42888d;

    static {
        new C10747b("-_.*", false);
        f42886b = new C10747b("-_.!~*'()@:$&,;=+", false);
        new C10747b("-_.!~*'()@:$&,;=+/?", false);
        f42887c = new C10747b("-_.!~*'():$&,;=", false);
        f42888d = new C10747b("-_.!~*'()@:$,;/?:", false);
    }

    /* JADX INFO: renamed from: a */
    public static String m20079a(String str) {
        try {
            return URLDecoder.decode(str, StandardCharsets.UTF_8.name());
        } catch (UnsupportedEncodingException e2) {
            throw new RuntimeException(e2);
        }
    }
}
