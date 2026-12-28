package com.samsung.android.app.smartcapture.solution.model;

import com.samsung.android.sdk.routines.p070v3.data.parameter.type.EventParameter;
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
import p434ry.C9325p1;
import p434ry.InterfaceC9282c0;
import p545x9.AbstractC11923w5;
import py.InterfaceC8354g;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m14256d2 = {"com/samsung/android/app/smartcapture/solution/model/Event.$serializer", "Lry/c0;", "Lcom/samsung/android/app/smartcapture/solution/model/Event;", "<init>", "()V", "Lpy/g;", "descriptor", "Lpy/g;", "getDescriptor", "()Lpy/g;", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC6854c
public final /* synthetic */ class Event$$serializer implements InterfaceC9282c0 {

    /* JADX INFO: renamed from: a */
    public static final Event$$serializer f16676a;
    private static final InterfaceC8354g descriptor;

    static {
        Event$$serializer event$$serializer = new Event$$serializer();
        f16676a = event$$serializer;
        C9283c1 c9283c1 = new C9283c1("com.samsung.android.app.smartcapture.solution.model.Event", event$$serializer, 7);
        c9283c1.m18511b("rawData", true);
        c9283c1.m18511b("name", true);
        c9283c1.m18511b("location", true);
        c9283c1.m18511b(EventParameter.FIELD_START_DATE, true);
        c9283c1.m18511b(EventParameter.FIELD_END_DATE, true);
        c9283c1.m18511b("provider", true);
        c9283c1.m18511b("rRule", true);
        descriptor = c9283c1;
    }

    private Event$$serializer() {
    }

    @Override // p434ry.InterfaceC9282c0
    public final InterfaceC7696a[] childSerializers() {
        C9325p1 c9325p1 = C9325p1.f38324a;
        return new InterfaceC7696a[]{AbstractC11923w5.m21310a(c9325p1), c9325p1, AbstractC11923w5.m21310a(c9325p1), c9325p1, AbstractC11923w5.m21310a(c9325p1), AbstractC11923w5.m21310a(c9325p1), AbstractC11923w5.m21310a(c9325p1)};
    }

    @Override // p330ny.InterfaceC7696a
    public final Object deserialize(InterfaceC8733c interfaceC8733c) {
        InterfaceC8354g interfaceC8354g = descriptor;
        InterfaceC8731a interfaceC8731aMo17909b = interfaceC8733c.mo17909b(interfaceC8354g);
        int i11 = 0;
        String str = null;
        String strMo17883e = null;
        String str2 = null;
        String strMo17883e2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        boolean z9 = true;
        while (z9) {
            int iMo17878B = interfaceC8731aMo17909b.mo17878B(interfaceC8354g);
            switch (iMo17878B) {
                case -1:
                    z9 = false;
                    break;
                case 0:
                    str = (String) interfaceC8731aMo17909b.mo17890u(interfaceC8354g, 0, C9325p1.f38324a, str);
                    i11 |= 1;
                    break;
                case 1:
                    strMo17883e = interfaceC8731aMo17909b.mo17883e(interfaceC8354g, 1);
                    i11 |= 2;
                    break;
                case 2:
                    str2 = (String) interfaceC8731aMo17909b.mo17890u(interfaceC8354g, 2, C9325p1.f38324a, str2);
                    i11 |= 4;
                    break;
                case 3:
                    strMo17883e2 = interfaceC8731aMo17909b.mo17883e(interfaceC8354g, 3);
                    i11 |= 8;
                    break;
                case 4:
                    str3 = (String) interfaceC8731aMo17909b.mo17890u(interfaceC8354g, 4, C9325p1.f38324a, str3);
                    i11 |= 16;
                    break;
                case 5:
                    str4 = (String) interfaceC8731aMo17909b.mo17890u(interfaceC8354g, 5, C9325p1.f38324a, str4);
                    i11 |= 32;
                    break;
                case 6:
                    str5 = (String) interfaceC8731aMo17909b.mo17890u(interfaceC8354g, 6, C9325p1.f38324a, str5);
                    i11 |= 64;
                    break;
                default:
                    throw new C7706k(iMo17878B);
            }
        }
        interfaceC8731aMo17909b.mo17881c(interfaceC8354g);
        return new Event(i11, str, strMo17883e, str2, strMo17883e2, str3, str4, str5);
    }

    @Override // p330ny.InterfaceC7696a
    public final InterfaceC8354g getDescriptor() {
        return descriptor;
    }

    @Override // p330ny.InterfaceC7696a
    public final void serialize(InterfaceC8734d interfaceC8734d, Object obj) {
        Event value = (Event) obj;
        AbstractC6405j.m14278f(value, "value");
        InterfaceC8354g interfaceC8354g = descriptor;
        InterfaceC8732b interfaceC8732bMo17924b = interfaceC8734d.mo17924b(interfaceC8354g);
        Event.m7878f(value, interfaceC8732bMo17924b, interfaceC8354g);
        interfaceC8732bMo17924b.mo17895c(interfaceC8354g);
    }

    @Override // p434ry.InterfaceC9282c0
    public final /* bridge */ InterfaceC7696a[] typeParametersSerializers() {
        return AbstractC9354z0.f38377b;
    }
}
