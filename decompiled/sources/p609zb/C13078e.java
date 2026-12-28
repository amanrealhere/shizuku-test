package p609zb;

/* JADX INFO: renamed from: zb.e */
/* JADX INFO: loaded from: classes.dex */
public final class C13078e extends AbstractC13076c {

    /* JADX INFO: renamed from: b */
    public static final int f48251b = Integer.numberOfLeadingZeros(31);

    /* JADX INFO: renamed from: c */
    public static final C13078e f48252c = new C13078e("CharMatcher.whitespace()");

    @Override // p578y9.AbstractC12526mf
    /* JADX INFO: renamed from: b */
    public final boolean mo22046b(char c11) {
        return "\u2002\u3000\r\u0085\u200a\u2005\u2000\u3000\u2029\u000b\u3000\u2008\u2003\u205f\u3000\u1680\t \u2006\u2001  \f\u2009\u3000\u2004\u3000\u3000\u2028\n \u3000".charAt((48906 * c11) >>> f48251b) == c11;
    }
}
