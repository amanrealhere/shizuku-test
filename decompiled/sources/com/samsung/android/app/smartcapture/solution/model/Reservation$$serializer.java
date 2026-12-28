package com.samsung.android.app.smartcapture.solution.model;

import com.samsung.android.sdk.globalpostprocmgr.IGPPDBInterface;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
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
@Metadata(m14255d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m14256d2 = {"com/samsung/android/app/smartcapture/solution/model/Reservation.$serializer", "Lry/c0;", "Lcom/samsung/android/app/smartcapture/solution/model/Reservation;", "<init>", "()V", "Lpy/g;", "descriptor", "Lpy/g;", "getDescriptor", "()Lpy/g;", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC6854c
public final /* synthetic */ class Reservation$$serializer implements InterfaceC9282c0 {

    /* JADX INFO: renamed from: a */
    public static final Reservation$$serializer f16724a;
    private static final InterfaceC8354g descriptor;

    static {
        Reservation$$serializer reservation$$serializer = new Reservation$$serializer();
        f16724a = reservation$$serializer;
        C9283c1 c9283c1 = new C9283c1("com.samsung.android.app.smartcapture.solution.model.Reservation", reservation$$serializer, 12);
        c9283c1.m18511b("rawData", true);
        c9283c1.m18511b("name", true);
        c9283c1.m18511b("from", true);
        c9283c1.m18511b("to", true);
        c9283c1.m18511b("start", true);
        c9283c1.m18511b("end", true);
        c9283c1.m18511b("code", true);
        c9283c1.m18511b("provider", true);
        c9283c1.m18511b("category", true);
        c9283c1.m18511b(IGPPDBInterface.IRequestQueue.FIELD_REQUEST_STATUS, true);
        c9283c1.m18511b("seatNumber", true);
        c9283c1.m18511b("reservedItem", true);
        descriptor = c9283c1;
    }

    private Reservation$$serializer() {
    }

    @Override // p434ry.InterfaceC9282c0
    public final InterfaceC7696a[] childSerializers() {
        C9325p1 c9325p1 = C9325p1.f38324a;
        return new InterfaceC7696a[]{AbstractC11923w5.m21310a(c9325p1), AbstractC11923w5.m21310a(c9325p1), AbstractC11923w5.m21310a(c9325p1), AbstractC11923w5.m21310a(c9325p1), AbstractC11923w5.m21310a(c9325p1), AbstractC11923w5.m21310a(c9325p1), AbstractC11923w5.m21310a(c9325p1), AbstractC11923w5.m21310a(c9325p1), AbstractC11923w5.m21310a(c9325p1), AbstractC11923w5.m21310a(c9325p1), AbstractC11923w5.m21310a(c9325p1), AbstractC11923w5.m21310a(c9325p1)};
    }

    @Override // p330ny.InterfaceC7696a
    public final Object deserialize(InterfaceC8733c interfaceC8733c) {
        InterfaceC8354g interfaceC8354g = descriptor;
        InterfaceC8731a interfaceC8731aMo17909b = interfaceC8733c.mo17909b(interfaceC8354g);
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        String str12 = null;
        int i11 = 0;
        boolean z9 = true;
        while (z9) {
            int iMo17878B = interfaceC8731aMo17909b.mo17878B(interfaceC8354g);
            switch (iMo17878B) {
                case -1:
                    z9 = false;
                    i11 = i11;
                    continue;
                case 0:
                    str4 = (String) interfaceC8731aMo17909b.mo17890u(interfaceC8354g, 0, C9325p1.f38324a, str4);
                    i11 |= 1;
                    continue;
                case 1:
                    str5 = (String) interfaceC8731aMo17909b.mo17890u(interfaceC8354g, 1, C9325p1.f38324a, str5);
                    i11 |= 2;
                    break;
                case 2:
                    str6 = (String) interfaceC8731aMo17909b.mo17890u(interfaceC8354g, 2, C9325p1.f38324a, str6);
                    i11 |= 4;
                    break;
                case 3:
                    str7 = (String) interfaceC8731aMo17909b.mo17890u(interfaceC8354g, 3, C9325p1.f38324a, str7);
                    i11 |= 8;
                    break;
                case 4:
                    str8 = (String) interfaceC8731aMo17909b.mo17890u(interfaceC8354g, 4, C9325p1.f38324a, str8);
                    i11 |= 16;
                    break;
                case 5:
                    str9 = (String) interfaceC8731aMo17909b.mo17890u(interfaceC8354g, 5, C9325p1.f38324a, str9);
                    i11 |= 32;
                    break;
                case 6:
                    str10 = (String) interfaceC8731aMo17909b.mo17890u(interfaceC8354g, 6, C9325p1.f38324a, str10);
                    i11 |= 64;
                    break;
                case 7:
                    str11 = (String) interfaceC8731aMo17909b.mo17890u(interfaceC8354g, 7, C9325p1.f38324a, str11);
                    i11 |= 128;
                    break;
                case 8:
                    str12 = (String) interfaceC8731aMo17909b.mo17890u(interfaceC8354g, 8, C9325p1.f38324a, str12);
                    i11 |= 256;
                    break;
                case 9:
                    str = (String) interfaceC8731aMo17909b.mo17890u(interfaceC8354g, 9, C9325p1.f38324a, str);
                    i11 |= 512;
                    break;
                case 10:
                    str2 = (String) interfaceC8731aMo17909b.mo17890u(interfaceC8354g, 10, C9325p1.f38324a, str2);
                    i11 |= SpenSettingSelectionInfo.FIND_TYPE_FORMULA;
                    break;
                case 11:
                    str3 = (String) interfaceC8731aMo17909b.mo17890u(interfaceC8354g, 11, C9325p1.f38324a, str3);
                    i11 |= SpenSettingSelectionInfo.FIND_TYPE_TABLE;
                    break;
                default:
                    throw new C7706k(iMo17878B);
            }
            str4 = str4;
        }
        interfaceC8731aMo17909b.mo17881c(interfaceC8354g);
        return new Reservation(i11, str4, str5, str6, str7, str8, str9, str10, str11, str12, str, str2, str3);
    }

    @Override // p330ny.InterfaceC7696a
    public final InterfaceC8354g getDescriptor() {
        return descriptor;
    }

    @Override // p330ny.InterfaceC7696a
    public final void serialize(InterfaceC8734d interfaceC8734d, Object obj) {
        Reservation value = (Reservation) obj;
        AbstractC6405j.m14278f(value, "value");
        InterfaceC8354g interfaceC8354g = descriptor;
        InterfaceC8732b interfaceC8732bMo17924b = interfaceC8734d.mo17924b(interfaceC8354g);
        Reservation.m7892i(value, interfaceC8732bMo17924b, interfaceC8354g);
        interfaceC8732bMo17924b.mo17895c(interfaceC8354g);
    }

    @Override // p434ry.InterfaceC9282c0
    public final /* bridge */ InterfaceC7696a[] typeParametersSerializers() {
        return AbstractC9354z0.f38377b;
    }
}
