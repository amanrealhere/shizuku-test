package p404qs;

import com.samsung.android.sdk.cover.ScoverState;
import io.ktor.utils.p222io.C5743c0;
import io.ktor.utils.p222io.InterfaceC5793k0;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p200hv.C5478g;
import p200hv.C5479h;
import p355os.C7997u;
import p522w9.AbstractC11267qe;
import p545x9.AbstractC11900u6;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: qs.i */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC8695i {

    /* JADX INFO: renamed from: a */
    public static final long[] f36522a;

    /* JADX INFO: renamed from: b */
    public static final byte[] f36523b;

    /* JADX WARN: Code duplicated, block: B:14:0x0043 A[PHI: r7
      0x0043: PHI (r7v2 long) = (r7v1 long), (r7v0 long) binds: [B:18:0x0051, B:13:0x0041] A[DONT_GENERATE, DONT_INLINE]] */
    static {
        long j11;
        AbstractC11900u6.m21291a(C7997u.f33905e, C8687a.f36495d, C8688b.f36498d);
        C5479h c5479h = new C5479h(0, ScoverState.TYPE_NFC_SMART_COVER, 1);
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(c5479h, 10));
        C5478g it = c5479h.iterator();
        while (it.f25227c) {
            int iNextInt = it.nextInt();
            if (48 > iNextInt || iNextInt >= 58) {
                long j12 = iNextInt;
                long j13 = 97;
                if (j12 < 97 || j12 > 102) {
                    j13 = 65;
                    if (j12 < 65 || j12 > 70) {
                        j11 = -1;
                    } else {
                        j11 = (j12 - j13) + ((long) 10);
                    }
                } else {
                    j11 = (j12 - j13) + ((long) 10);
                }
            } else {
                j11 = ((long) iNextInt) - 48;
            }
            arrayList.add(Long.valueOf(j11));
        }
        f36522a = AbstractC7332o.m15764w0(arrayList);
        C5479h c5479h2 = new C5479h(0, 15, 1);
        ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(c5479h2, 10));
        C5478g it2 = c5479h2.iterator();
        while (it2.f25227c) {
            int iNextInt2 = it2.nextInt();
            arrayList2.add(Byte.valueOf((byte) (iNextInt2 < 10 ? iNextInt2 + 48 : (char) (((char) (iNextInt2 + 97)) - '\n'))));
        }
        f36523b = AbstractC7332o.m15756r0(arrayList2);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m17855a(CharSequence charSequence, String str) {
        int length = charSequence.length();
        AbstractC6405j.m14278f(charSequence, "<this>");
        if (length == str.length()) {
            for (int i11 = 0; i11 < length; i11++) {
                int iCharAt = charSequence.charAt(i11);
                if (65 <= iCharAt && iCharAt < 91) {
                    iCharAt += 32;
                }
                int iCharAt2 = str.charAt(i11);
                if (65 <= iCharAt2 && iCharAt2 < 91) {
                    iCharAt2 += 32;
                }
                if (iCharAt == iCharAt2) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static final int m17856b(CharSequence charSequence, int i11, int i12) {
        AbstractC6405j.m14278f(charSequence, "<this>");
        int i13 = 0;
        while (i11 < i12) {
            int iCharAt = charSequence.charAt(i11);
            if (65 <= iCharAt && iCharAt < 91) {
                iCharAt += 32;
            }
            i13 = (i13 * 31) + iCharAt;
            i11++;
        }
        return i13;
    }

    /* JADX INFO: renamed from: c */
    public static final long m17857c(StringBuilder sb2) {
        int length = sb2.length();
        long j11 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            int iCharAt = sb2.charAt(i11) & 65535;
            long j12 = iCharAt < 255 ? f36522a[iCharAt] : -1L;
            if (j12 == -1) {
                throw new NumberFormatException("Invalid HEX number: " + ((Object) sb2) + ", wrong digit: " + sb2.charAt(i11));
            }
            j11 = (j11 << 4) | j12;
        }
        return j11;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public static final Object m17858d(InterfaceC5793k0 interfaceC5793k0, int i11, AbstractC9529c abstractC9529c) {
        C8694h c8694h;
        int i12;
        byte[] bArr;
        if (abstractC9529c instanceof C8694h) {
            c8694h = (C8694h) abstractC9529c;
            int i13 = c8694h.f36518M;
            if ((i13 & Integer.MIN_VALUE) != 0) {
                c8694h.f36518M = i13 - Integer.MIN_VALUE;
            } else {
                c8694h = new C8694h(abstractC9529c);
            }
        } else {
            c8694h = new C8694h(abstractC9529c);
        }
        Object obj = c8694h.f36517L;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i14 = c8694h.f36518M;
        if (i14 != 0) {
            if (i14 != 1 && i14 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i15 = c8694h.f36516H;
            i11 = c8694h.f36521s;
            byte[] bArr2 = c8694h.f36520f;
            InterfaceC5793k0 interfaceC5793k1 = c8694h.f36519e;
            AbstractC11267qe.m20542b(obj);
            bArr = bArr2;
            i12 = i15;
            interfaceC5793k0 = interfaceC5793k1;
            break;
        }
        AbstractC11267qe.m20542b(obj);
        if (i11 <= 0) {
            throw new IllegalArgumentException("Does only work for positive numbers");
        }
        int i16 = 0;
        while (true) {
            i12 = i16 + 1;
            bArr = f36523b;
            if (i16 < 8) {
                int i17 = i11 >>> 28;
                i11 <<= 4;
                if (i17 != 0) {
                    byte b9 = bArr[i17];
                    c8694h.f36519e = interfaceC5793k0;
                    c8694h.f36520f = bArr;
                    c8694h.f36521s = i11;
                    c8694h.f36516H = i12;
                    c8694h.f36518M = 1;
                    C5743c0 c5743c0 = (C5743c0) interfaceC5793k0;
                    c5743c0.getClass();
                    if (C5743c0.m13274l0(c5743c0, b9, c8694h) != enumC9174a) {
                        break;
                    }
                } else {
                    i16 = i12;
                }
            }
            return enumC9174a;
        }
        while (true) {
            int i18 = i12 + 1;
            if (i12 >= 8) {
                return Unit.f28134a;
            }
            int i19 = i11 >>> 28;
            i11 <<= 4;
            byte b11 = bArr[i19];
            c8694h.f36519e = interfaceC5793k0;
            c8694h.f36520f = bArr;
            c8694h.f36521s = i11;
            c8694h.f36516H = i18;
            c8694h.f36518M = 2;
            C5743c0 c5743c1 = (C5743c0) interfaceC5793k0;
            c5743c1.getClass();
            if (C5743c0.m13274l0(c5743c1, b11, c8694h) == enumC9174a) {
                return enumC9174a;
            }
            i12 = i18;
        }
    }
}
