package com.samsung.android.sdk.routines.p070v3.data.parameter.representation;

import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import lu.InterfaceC6854c;
import p330ny.C7706k;
import p330ny.InterfaceC7696a;
import p409qy.InterfaceC8731a;
import p409qy.InterfaceC8732b;
import p409qy.InterfaceC8733c;
import p409qy.InterfaceC8734d;
import p434ry.AbstractC9310k1;
import p434ry.AbstractC9354z0;
import p434ry.C9283c1;
import p434ry.C9306j0;
import p434ry.C9325p1;
import p434ry.InterfaceC9282c0;
import p545x9.AbstractC11923w5;
import py.InterfaceC8354g;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001d\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000e0\r¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0016\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m14256d2 = {"com/samsung/android/sdk/routines/v3/data/parameter/representation/ParameterRepresentation.DisplayItem.$serializer", "Lry/c0;", "Lcom/samsung/android/sdk/routines/v3/data/parameter/representation/ParameterRepresentation$DisplayItem;", "Lqy/d;", "encoder", "value", "", "serialize", "(Lqy/d;Lcom/samsung/android/sdk/routines/v3/data/parameter/representation/ParameterRepresentation$DisplayItem;)V", "Lqy/c;", "decoder", "deserialize", "(Lqy/c;)Lcom/samsung/android/sdk/routines/v3/data/parameter/representation/ParameterRepresentation$DisplayItem;", "", "Lny/a;", "childSerializers", "()[Lny/a;", "Lpy/g;", "a", "Lpy/g;", "getDescriptor", "()Lpy/g;", "descriptor", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
@InterfaceC6854c
public /* synthetic */ class ParameterRepresentation$DisplayItem$$serializer implements InterfaceC9282c0 {
    public static final ParameterRepresentation$DisplayItem$$serializer INSTANCE;

    /* JADX INFO: renamed from: a */
    public static final C9283c1 f17981a;

    static {
        ParameterRepresentation$DisplayItem$$serializer parameterRepresentation$DisplayItem$$serializer = new ParameterRepresentation$DisplayItem$$serializer();
        INSTANCE = parameterRepresentation$DisplayItem$$serializer;
        C9283c1 c9283c1 = new C9283c1("com.samsung.android.sdk.routines.v3.data.parameter.representation.ParameterRepresentation.DisplayItem", parameterRepresentation$DisplayItem$$serializer, 3);
        c9283c1.m18511b("labelWithFormat", true);
        c9283c1.m18511b("linkedParameterMap", true);
        c9283c1.m18511b("maxLines", true);
        f17981a = c9283c1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p434ry.InterfaceC9282c0
    public final InterfaceC7696a[] childSerializers() {
        return new InterfaceC7696a[]{C9325p1.f38324a, ParameterRepresentation.DisplayItem.$childSerializers[1].getValue(), AbstractC11923w5.m21310a(C9306j0.f38297a)};
    }

    @Override // p330ny.InterfaceC7696a
    public final ParameterRepresentation.DisplayItem deserialize(InterfaceC8733c decoder) {
        AbstractC6405j.m14278f(decoder, "decoder");
        C9283c1 c9283c1 = f17981a;
        InterfaceC8731a interfaceC8731aMo17909b = decoder.mo17909b(c9283c1);
        Lazy[] lazyArr = ParameterRepresentation.DisplayItem.$childSerializers;
        int i11 = 0;
        String strMo17883e = null;
        Map map = null;
        Integer num = null;
        boolean z9 = true;
        while (z9) {
            int iMo17878B = interfaceC8731aMo17909b.mo17878B(c9283c1);
            if (iMo17878B == -1) {
                z9 = false;
            } else if (iMo17878B == 0) {
                strMo17883e = interfaceC8731aMo17909b.mo17883e(c9283c1, 0);
                i11 |= 1;
            } else if (iMo17878B == 1) {
                map = (Map) interfaceC8731aMo17909b.mo17887l(c9283c1, 1, (InterfaceC7696a) lazyArr[1].getValue(), map);
                i11 |= 2;
            } else {
                if (iMo17878B != 2) {
                    throw new C7706k(iMo17878B);
                }
                num = (Integer) interfaceC8731aMo17909b.mo17890u(c9283c1, 2, C9306j0.f38297a, num);
                i11 |= 4;
            }
        }
        interfaceC8731aMo17909b.mo17881c(c9283c1);
        return new ParameterRepresentation.DisplayItem(i11, strMo17883e, map, num, (AbstractC9310k1) null);
    }

    @Override // p330ny.InterfaceC7696a
    public final InterfaceC8354g getDescriptor() {
        return f17981a;
    }

    @Override // p330ny.InterfaceC7696a
    public final void serialize(InterfaceC8734d encoder, ParameterRepresentation.DisplayItem value) {
        AbstractC6405j.m14278f(encoder, "encoder");
        AbstractC6405j.m14278f(value, "value");
        C9283c1 c9283c1 = f17981a;
        InterfaceC8732b interfaceC8732bMo17924b = encoder.mo17924b(c9283c1);
        ParameterRepresentation.DisplayItem.write$Self$routine_plugin_sdk_4_0_27_release(value, interfaceC8732bMo17924b, c9283c1);
        interfaceC8732bMo17924b.mo17895c(c9283c1);
    }

    @Override // p434ry.InterfaceC9282c0
    public InterfaceC7696a[] typeParametersSerializers() {
        return AbstractC9354z0.f38377b;
    }
}
