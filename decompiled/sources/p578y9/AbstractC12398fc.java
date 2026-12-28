package p578y9;

import androidx.datastore.preferences.protobuf.C0374l;
import io.ktor.utils.p222io.C5743c0;
import io.ktor.utils.p222io.InterfaceC5753h0;
import java.io.Serializable;
import lt.C6846d;
import p522w9.AbstractC11267qe;
import q00.AbstractC8471a;
import ru.EnumC9174a;
import su.AbstractC9529c;
import ws.C11481j;
import ws.C11483k;
import ws.C11485l;
import ws.C11492o0;
import ws.C11494p0;
import ws.C11512y0;
import ws.EnumC11496q0;
import ws.EnumC11514z0;

/* JADX INFO: renamed from: y9.fc */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12398fc {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final Object m21911a(InterfaceC5753h0 interfaceC5753h0, AbstractC9529c abstractC9529c) {
        C11481j c11481j;
        InterfaceC5753h0 interfaceC5753h1;
        int i11;
        if (abstractC9529c instanceof C11481j) {
            c11481j = (C11481j) abstractC9529c;
            int i12 = c11481j.f44468H;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                c11481j.f44468H = i12 - Integer.MIN_VALUE;
            } else {
                c11481j = new C11481j(abstractC9529c);
            }
        } else {
            c11481j = new C11481j(abstractC9529c);
        }
        Object objM13288L = c11481j.f44471s;
        Object obj = EnumC9174a.COROUTINE_SUSPENDED;
        int i13 = c11481j.f44468H;
        if (i13 == 0) {
            AbstractC11267qe.m20542b(objM13288L);
            c11481j.f44469e = interfaceC5753h0;
            c11481j.f44468H = 1;
            C5743c0 c5743c0 = (C5743c0) interfaceC5753h0;
            objM13288L = c5743c0.m13288L(c11481j);
            interfaceC5753h1 = c5743c0;
            if (objM13288L != obj) {
            }
            return obj;
        }
        if (i13 == 1) {
            InterfaceC5753h0 interfaceC5753h2 = c11481j.f44469e;
            AbstractC11267qe.m20542b(objM13288L);
            interfaceC5753h1 = interfaceC5753h2;
        } else {
            if (i13 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i11 = c11481j.f44470f;
            AbstractC11267qe.m20542b(objM13288L);
        }
        return new Integer((i11 << 8) + (((Number) objM13288L).byteValue() & 255));
        int iByteValue = ((Number) objM13288L).byteValue() & 255;
        c11481j.f44469e = null;
        c11481j.f44470f = iByteValue;
        c11481j.f44468H = 2;
        Object objM13288L2 = ((C5743c0) interfaceC5753h1).m13288L(c11481j);
        if (objM13288L2 != obj) {
            objM13288L = objM13288L2;
            i11 = iByteValue;
            return new Integer((i11 << 8) + (((Number) objM13288L).byteValue() & 255));
        }
        return obj;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:43:0x00df  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public static final Object m21912b(InterfaceC5753h0 interfaceC5753h0, AbstractC9529c abstractC9529c) throws C0374l {
        C11483k c11483k;
        C11494p0 c11494p0;
        InterfaceC5753h0 interfaceC5753h1;
        EnumC11496q0 enumC11496q0;
        InterfaceC5753h0 interfaceC5753h2;
        EnumC11514z0 enumC11514z0;
        Object objM21911a;
        EnumC11496q0 enumC11496q1;
        EnumC11514z0 enumC11514z1;
        InterfaceC5753h0 interfaceC5753h3;
        int iIntValue;
        EnumC11496q0 enumC11496q2;
        if (abstractC9529c instanceof C11483k) {
            c11483k = (C11483k) abstractC9529c;
            int i11 = c11483k.f44476L;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c11483k.f44476L = i11 - Integer.MIN_VALUE;
            } else {
                c11483k = new C11483k(abstractC9529c);
            }
        } else {
            c11483k = new C11483k(abstractC9529c);
        }
        Object objM21913c = c11483k.f44475H;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c11483k.f44476L;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objM21913c);
            C11494p0 c11494p1 = EnumC11496q0.Companion;
            c11483k.f44477e = interfaceC5753h0;
            c11483k.f44478f = c11494p1;
            c11483k.f44476L = 1;
            C5743c0 c5743c0 = (C5743c0) interfaceC5753h0;
            Serializable serializableM13288L = c5743c0.m13288L(c11483k);
            if (serializableM13288L != enumC9174a) {
                objM21913c = serializableM13288L;
                c11494p0 = c11494p1;
                interfaceC5753h1 = c5743c0;
            }
            return enumC9174a;
        }
        if (i12 == 1) {
            c11494p0 = (C11494p0) c11483k.f44478f;
            InterfaceC5753h0 interfaceC5753h4 = (InterfaceC5753h0) c11483k.f44477e;
            AbstractC11267qe.m20542b(objM21913c);
            interfaceC5753h1 = interfaceC5753h4;
        } else {
            if (i12 == 2) {
                enumC11496q0 = (EnumC11496q0) c11483k.f44478f;
                InterfaceC5753h0 interfaceC5753h5 = (InterfaceC5753h0) c11483k.f44477e;
                AbstractC11267qe.m20542b(objM21913c);
                interfaceC5753h2 = interfaceC5753h5;
                enumC11514z0 = (EnumC11514z0) objM21913c;
                c11483k.f44477e = interfaceC5753h2;
                c11483k.f44478f = enumC11496q0;
                c11483k.f44479s = enumC11514z0;
                c11483k.f44476L = 3;
                objM21911a = m21911a(interfaceC5753h2, c11483k);
                if (objM21911a != enumC9174a) {
                    InterfaceC5753h0 interfaceC5753h6 = interfaceC5753h2;
                    enumC11496q1 = enumC11496q0;
                    enumC11514z1 = enumC11514z0;
                    objM21913c = objM21911a;
                    interfaceC5753h3 = interfaceC5753h6;
                    iIntValue = ((Number) objM21913c).intValue() & 65535;
                    if (iIntValue > 18432) {
                        throw new C0374l(AbstractC8471a.m17545f(iIntValue, "Illegal TLS frame size: "), 0);
                    }
                    c11483k.f44477e = enumC11496q1;
                    c11483k.f44478f = enumC11514z1;
                    c11483k.f44479s = null;
                    c11483k.f44476L = 4;
                    objM21913c = ((C5743c0) interfaceC5753h3).m13290N(iIntValue, c11483k);
                    if (objM21913c != enumC9174a) {
                        enumC11496q2 = enumC11496q1;
                    }
                }
                return enumC9174a;
            }
            if (i12 == 3) {
                enumC11514z1 = c11483k.f44479s;
                enumC11496q1 = (EnumC11496q0) c11483k.f44478f;
                InterfaceC5753h0 interfaceC5753h7 = (InterfaceC5753h0) c11483k.f44477e;
                AbstractC11267qe.m20542b(objM21913c);
                interfaceC5753h3 = interfaceC5753h7;
                iIntValue = ((Number) objM21913c).intValue() & 65535;
                if (iIntValue > 18432) {
                    throw new C0374l(AbstractC8471a.m17545f(iIntValue, "Illegal TLS frame size: "), 0);
                }
                c11483k.f44477e = enumC11496q1;
                c11483k.f44478f = enumC11514z1;
                c11483k.f44479s = null;
                c11483k.f44476L = 4;
                objM21913c = ((C5743c0) interfaceC5753h3).m13290N(iIntValue, c11483k);
                if (objM21913c != enumC9174a) {
                    enumC11496q2 = enumC11496q1;
                }
                return enumC9174a;
            }
            if (i12 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            enumC11514z1 = (EnumC11514z0) c11483k.f44478f;
            enumC11496q2 = (EnumC11496q0) c11483k.f44477e;
            AbstractC11267qe.m20542b(objM21913c);
        }
        return new C11492o0(enumC11496q2, enumC11514z1, (C6846d) objM21913c);
        int iByteValue = ((Number) objM21913c).byteValue() & 255;
        c11494p0.getClass();
        enumC11496q0 = (iByteValue < 0 || iByteValue >= 256) ? null : EnumC11496q0.byCode[iByteValue];
        if (enumC11496q0 == null) {
            throw new IllegalArgumentException(AbstractC8471a.m17545f(iByteValue, "Invalid TLS record type code: "));
        }
        c11483k.f44477e = interfaceC5753h1;
        c11483k.f44478f = enumC11496q0;
        c11483k.f44476L = 2;
        objM21913c = m21913c(interfaceC5753h1, c11483k);
        interfaceC5753h2 = interfaceC5753h1;
        if (objM21913c != enumC9174a) {
            enumC11514z0 = (EnumC11514z0) objM21913c;
            c11483k.f44477e = interfaceC5753h2;
            c11483k.f44478f = enumC11496q0;
            c11483k.f44479s = enumC11514z0;
            c11483k.f44476L = 3;
            objM21911a = m21911a(interfaceC5753h2, c11483k);
            if (objM21911a != enumC9174a) {
                InterfaceC5753h0 interfaceC5753h8 = interfaceC5753h2;
                enumC11496q1 = enumC11496q0;
                enumC11514z1 = enumC11514z0;
                objM21913c = objM21911a;
                interfaceC5753h3 = interfaceC5753h8;
                iIntValue = ((Number) objM21913c).intValue() & 65535;
                if (iIntValue > 18432) {
                    throw new C0374l(AbstractC8471a.m17545f(iIntValue, "Illegal TLS frame size: "), 0);
                }
                c11483k.f44477e = enumC11496q1;
                c11483k.f44478f = enumC11514z1;
                c11483k.f44479s = null;
                c11483k.f44476L = 4;
                objM21913c = ((C5743c0) interfaceC5753h3).m13290N(iIntValue, c11483k);
                if (objM21913c != enumC9174a) {
                    enumC11496q2 = enumC11496q1;
                    return new C11492o0(enumC11496q2, enumC11514z1, (C6846d) objM21913c);
                }
            }
        }
        return enumC9174a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public static final Enum m21913c(InterfaceC5753h0 interfaceC5753h0, AbstractC9529c abstractC9529c) {
        C11485l c11485l;
        C11512y0 c11512y0;
        if (abstractC9529c instanceof C11485l) {
            c11485l = (C11485l) abstractC9529c;
            int i11 = c11485l.f44485s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c11485l.f44485s = i11 - Integer.MIN_VALUE;
            } else {
                c11485l = new C11485l(abstractC9529c);
            }
        } else {
            c11485l = new C11485l(abstractC9529c);
        }
        Object obj = c11485l.f44484f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c11485l.f44485s;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            C11512y0 c11512y1 = EnumC11514z0.Companion;
            c11485l.f44483e = c11512y1;
            c11485l.f44485s = 1;
            Object objM21911a = m21911a(interfaceC5753h0, c11485l);
            if (objM21911a == enumC9174a) {
                return enumC9174a;
            }
            obj = objM21911a;
            c11512y0 = c11512y1;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c11512y0 = c11485l.f44483e;
            AbstractC11267qe.m20542b(obj);
        }
        int iIntValue = ((Number) obj).intValue() & 65535;
        c11512y0.getClass();
        return C11512y0.m20729a(iIntValue);
    }
}
