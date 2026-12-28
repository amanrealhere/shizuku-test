package com.samsung.android.app.smartcapture.solution.util;

import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import lu.InterfaceC6854c;
import p330ny.C7706k;
import p330ny.InterfaceC7696a;
import p409qy.InterfaceC8731a;
import p409qy.InterfaceC8732b;
import p409qy.InterfaceC8733c;
import p409qy.InterfaceC8734d;
import p434ry.AbstractC9354z0;
import p434ry.C9283c1;
import p434ry.C9296g;
import p434ry.C9306j0;
import p434ry.InterfaceC9282c0;
import py.InterfaceC8354g;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m14256d2 = {"com/samsung/android/app/smartcapture/solution/util/TokenizerConfig.$serializer", "Lry/c0;", "Lcom/samsung/android/app/smartcapture/solution/util/TokenizerConfig;", "<init>", "()V", "Lpy/g;", "descriptor", "Lpy/g;", "getDescriptor", "()Lpy/g;", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC6854c
public final /* synthetic */ class TokenizerConfig$$serializer implements InterfaceC9282c0 {

    /* JADX INFO: renamed from: a */
    public static final TokenizerConfig$$serializer f17661a;
    private static final InterfaceC8354g descriptor;

    static {
        TokenizerConfig$$serializer tokenizerConfig$$serializer = new TokenizerConfig$$serializer();
        f17661a = tokenizerConfig$$serializer;
        C9283c1 c9283c1 = new C9283c1("com.samsung.android.app.smartcapture.solution.util.TokenizerConfig", tokenizerConfig$$serializer, 5);
        c9283c1.m18511b("unk_token", false);
        c9283c1.m18511b("bos_token", false);
        c9283c1.m18511b("eos_token", false);
        c9283c1.m18511b("model_max_length", false);
        c9283c1.m18511b("do_lower_case", false);
        descriptor = c9283c1;
    }

    private TokenizerConfig$$serializer() {
    }

    @Override // p434ry.InterfaceC9282c0
    public final InterfaceC7696a[] childSerializers() {
        Token$$serializer token$$serializer = Token$$serializer.f17655a;
        return new InterfaceC7696a[]{token$$serializer, token$$serializer, token$$serializer, C9306j0.f38297a, C9296g.f38281a};
    }

    @Override // p330ny.InterfaceC7696a
    public final Object deserialize(InterfaceC8733c interfaceC8733c) {
        InterfaceC8354g interfaceC8354g = descriptor;
        InterfaceC8731a interfaceC8731aMo17909b = interfaceC8733c.mo17909b(interfaceC8354g);
        int i11 = 0;
        int iMo17889t = 0;
        boolean zMo17882d = false;
        Token token = null;
        Token token2 = null;
        Token token3 = null;
        boolean z9 = true;
        while (z9) {
            int iMo17878B = interfaceC8731aMo17909b.mo17878B(interfaceC8354g);
            if (iMo17878B == -1) {
                z9 = false;
            } else if (iMo17878B == 0) {
                token = (Token) interfaceC8731aMo17909b.mo17887l(interfaceC8354g, 0, Token$$serializer.f17655a, token);
                i11 |= 1;
            } else if (iMo17878B == 1) {
                token2 = (Token) interfaceC8731aMo17909b.mo17887l(interfaceC8354g, 1, Token$$serializer.f17655a, token2);
                i11 |= 2;
            } else if (iMo17878B == 2) {
                token3 = (Token) interfaceC8731aMo17909b.mo17887l(interfaceC8354g, 2, Token$$serializer.f17655a, token3);
                i11 |= 4;
            } else if (iMo17878B == 3) {
                iMo17889t = interfaceC8731aMo17909b.mo17889t(interfaceC8354g, 3);
                i11 |= 8;
            } else {
                if (iMo17878B != 4) {
                    throw new C7706k(iMo17878B);
                }
                zMo17882d = interfaceC8731aMo17909b.mo17882d(interfaceC8354g, 4);
                i11 |= 16;
            }
        }
        interfaceC8731aMo17909b.mo17881c(interfaceC8354g);
        return new TokenizerConfig(i11, token, token2, token3, iMo17889t, zMo17882d);
    }

    @Override // p330ny.InterfaceC7696a
    public final InterfaceC8354g getDescriptor() {
        return descriptor;
    }

    @Override // p330ny.InterfaceC7696a
    public final void serialize(InterfaceC8734d interfaceC8734d, Object obj) {
        TokenizerConfig value = (TokenizerConfig) obj;
        AbstractC6405j.m14278f(value, "value");
        InterfaceC8354g interfaceC8354g = descriptor;
        InterfaceC8732b interfaceC8732bMo17924b = interfaceC8734d.mo17924b(interfaceC8354g);
        TokenizerConfig.Companion companion = TokenizerConfig.INSTANCE;
        Token$$serializer token$$serializer = Token$$serializer.f17655a;
        interfaceC8732bMo17924b.mo17899r(interfaceC8354g, 0, token$$serializer, value.f17656a);
        interfaceC8732bMo17924b.mo17899r(interfaceC8354g, 1, token$$serializer, value.f17657b);
        interfaceC8732bMo17924b.mo17899r(interfaceC8354g, 2, token$$serializer, value.f17658c);
        interfaceC8732bMo17924b.mo17906z(3, value.f17659d, interfaceC8354g);
        interfaceC8732bMo17924b.mo17894D(interfaceC8354g, 4, value.f17660e);
        interfaceC8732bMo17924b.mo17895c(interfaceC8354g);
    }

    @Override // p434ry.InterfaceC9282c0
    public final /* bridge */ InterfaceC7696a[] typeParametersSerializers() {
        return AbstractC9354z0.f38377b;
    }
}
