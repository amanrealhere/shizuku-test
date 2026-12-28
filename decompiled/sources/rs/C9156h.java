package rs;

import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import kotlin.jvm.internal.AbstractC6405j;
import p268kt.AbstractC6436a;
import p355os.C7978e;
import p355os.C7999w;
import p545x9.AbstractC11917w;
import p566xx.AbstractC12151a;
import p566xx.AbstractC12165o;

/* JADX INFO: renamed from: rs.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C9156h extends AbstractC9152d {

    /* JADX INFO: renamed from: a */
    public final String f38013a;

    /* JADX INFO: renamed from: b */
    public final C7978e f38014b;

    /* JADX INFO: renamed from: c */
    public final byte[] f38015c;

    public C9156h(String text, C7978e contentType) {
        byte[] bArrM14322c;
        AbstractC6405j.m14278f(text, "text");
        AbstractC6405j.m14278f(contentType, "contentType");
        this.f38013a = text;
        this.f38014b = contentType;
        Charset charsetM21308a = AbstractC11917w.m21308a(contentType);
        charsetM21308a = charsetM21308a == null ? AbstractC12151a.f46090a : charsetM21308a;
        Charset charset = AbstractC12151a.f46090a;
        if (AbstractC6405j.m14274b(charsetM21308a, charset)) {
            bArrM14322c = text.getBytes(charset);
            AbstractC6405j.m14277e(bArrM14322c, "getBytes(...)");
        } else {
            CharsetEncoder charsetEncoderNewEncoder = charsetM21308a.newEncoder();
            AbstractC6405j.m14277e(charsetEncoderNewEncoder, "charset.newEncoder()");
            bArrM14322c = AbstractC6436a.m14322c(charsetEncoderNewEncoder, text, text.length());
        }
        this.f38015c = bArrM14322c;
    }

    @Override // rs.AbstractC9154f
    /* JADX INFO: renamed from: a */
    public final Long mo2899a() {
        return Long.valueOf(this.f38015c.length);
    }

    @Override // rs.AbstractC9154f
    /* JADX INFO: renamed from: b */
    public final C7978e mo2900b() {
        return this.f38014b;
    }

    @Override // rs.AbstractC9154f
    /* JADX INFO: renamed from: d */
    public final C7999w mo2902d() {
        return null;
    }

    @Override // rs.AbstractC9152d
    /* JADX INFO: renamed from: e */
    public final byte[] mo12335e() {
        return this.f38015c;
    }

    public final String toString() {
        return "TextContent[" + this.f38014b + "] \"" + AbstractC12165o.m21668W(30, this.f38013a) + '\"';
    }
}
