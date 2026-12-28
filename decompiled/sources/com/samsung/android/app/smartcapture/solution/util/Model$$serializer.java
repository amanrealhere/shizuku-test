package com.samsung.android.app.smartcapture.solution.util;

import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import lu.InterfaceC6854c;
import mu.C7339v;
import mu.C7340w;
import p330ny.C7706k;
import p330ny.InterfaceC7696a;
import p409qy.InterfaceC8731a;
import p409qy.InterfaceC8732b;
import p409qy.InterfaceC8733c;
import p409qy.InterfaceC8734d;
import p434ry.AbstractC9354z0;
import p434ry.C9283c1;
import p434ry.C9325p1;
import p434ry.InterfaceC9282c0;
import p545x9.AbstractC11923w5;
import py.InterfaceC8354g;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m14256d2 = {"com/samsung/android/app/smartcapture/solution/util/Model.$serializer", "Lry/c0;", "Lcom/samsung/android/app/smartcapture/solution/util/Model;", "<init>", "()V", "Lpy/g;", "descriptor", "Lpy/g;", "getDescriptor", "()Lpy/g;", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC6854c
public final /* synthetic */ class Model$$serializer implements InterfaceC9282c0 {

    /* JADX INFO: renamed from: a */
    public static final Model$$serializer f17644a;
    private static final InterfaceC8354g descriptor;

    static {
        Model$$serializer model$$serializer = new Model$$serializer();
        f17644a = model$$serializer;
        C9283c1 c9283c1 = new C9283c1("com.samsung.android.app.smartcapture.solution.util.Model", model$$serializer, 3);
        c9283c1.m18511b("merges", true);
        c9283c1.m18511b("vocab", true);
        c9283c1.m18511b("end_of_word_suffix", true);
        descriptor = c9283c1;
    }

    private Model$$serializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p434ry.InterfaceC9282c0
    public final InterfaceC7696a[] childSerializers() {
        Lazy[] lazyArr = Model.f17640d;
        return new InterfaceC7696a[]{lazyArr[0].getValue(), lazyArr[1].getValue(), AbstractC11923w5.m21310a(C9325p1.f38324a)};
    }

    @Override // p330ny.InterfaceC7696a
    public final Object deserialize(InterfaceC8733c interfaceC8733c) {
        InterfaceC8354g interfaceC8354g = descriptor;
        InterfaceC8731a interfaceC8731aMo17909b = interfaceC8733c.mo17909b(interfaceC8354g);
        Lazy[] lazyArr = Model.f17640d;
        List list = null;
        boolean z9 = true;
        int i11 = 0;
        Map map = null;
        String str = null;
        while (z9) {
            int iMo17878B = interfaceC8731aMo17909b.mo17878B(interfaceC8354g);
            if (iMo17878B == -1) {
                z9 = false;
            } else if (iMo17878B == 0) {
                list = (List) interfaceC8731aMo17909b.mo17887l(interfaceC8354g, 0, (InterfaceC7696a) lazyArr[0].getValue(), list);
                i11 |= 1;
            } else if (iMo17878B == 1) {
                map = (Map) interfaceC8731aMo17909b.mo17887l(interfaceC8354g, 1, (InterfaceC7696a) lazyArr[1].getValue(), map);
                i11 |= 2;
            } else {
                if (iMo17878B != 2) {
                    throw new C7706k(iMo17878B);
                }
                str = (String) interfaceC8731aMo17909b.mo17890u(interfaceC8354g, 2, C9325p1.f38324a, str);
                i11 |= 4;
            }
        }
        interfaceC8731aMo17909b.mo17881c(interfaceC8354g);
        return new Model(i11, list, map, str);
    }

    @Override // p330ny.InterfaceC7696a
    public final InterfaceC8354g getDescriptor() {
        return descriptor;
    }

    @Override // p330ny.InterfaceC7696a
    public final void serialize(InterfaceC8734d interfaceC8734d, Object obj) {
        Model value = (Model) obj;
        AbstractC6405j.m14278f(value, "value");
        String str = value.f17643c;
        Map map = value.f17642b;
        List list = value.f17641a;
        InterfaceC8354g interfaceC8354g = descriptor;
        InterfaceC8732b interfaceC8732bMo17924b = interfaceC8734d.mo17924b(interfaceC8354g);
        Lazy[] lazyArr = Model.f17640d;
        if (interfaceC8732bMo17924b.mo17903v(interfaceC8354g) || !AbstractC6405j.m14274b(list, C7339v.f30921a)) {
            interfaceC8732bMo17924b.mo17899r(interfaceC8354g, 0, (InterfaceC7696a) lazyArr[0].getValue(), list);
        }
        if (interfaceC8732bMo17924b.mo17903v(interfaceC8354g) || !AbstractC6405j.m14274b(map, C7340w.f30922a)) {
            interfaceC8732bMo17924b.mo17899r(interfaceC8354g, 1, (InterfaceC7696a) lazyArr[1].getValue(), map);
        }
        if (interfaceC8732bMo17924b.mo17903v(interfaceC8354g) || !AbstractC6405j.m14274b(str, "</w>")) {
            interfaceC8732bMo17924b.mo17900s(interfaceC8354g, 2, C9325p1.f38324a, str);
        }
        interfaceC8732bMo17924b.mo17895c(interfaceC8354g);
    }

    @Override // p434ry.InterfaceC9282c0
    public final /* bridge */ InterfaceC7696a[] typeParametersSerializers() {
        return AbstractC9354z0.f38377b;
    }
}
