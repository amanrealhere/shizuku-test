package p356ot;

import kotlin.jvm.internal.AbstractC6405j;
import p200hv.C5478g;
import p200hv.C5479h;

/* JADX INFO: renamed from: ot.p */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC8019p {
    TEXT("TEXT", false),
    BINARY("BINARY", false),
    CLOSE("CLOSE", true),
    PING("PING", true),
    PONG("PONG", true);

    public static final C8018o Companion = new C8018o();
    private static final EnumC8019p[] byOpcodeArray;
    private static final int maxOpcode;
    private final boolean controlFrame;
    private final int opcode;

    static {
        EnumC8019p enumC8019p;
        EnumC8019p[] enumC8019pArrValues = values();
        if (enumC8019pArrValues.length == 0) {
            enumC8019p = null;
        } else {
            enumC8019p = enumC8019pArrValues[0];
            int length = enumC8019pArrValues.length - 1;
            if (length != 0) {
                int i11 = enumC8019p.opcode;
                C5478g it = new C5479h(1, length, 1).iterator();
                while (it.f25227c) {
                    EnumC8019p enumC8019p2 = enumC8019pArrValues[it.nextInt()];
                    int i12 = enumC8019p2.opcode;
                    if (i11 < i12) {
                        enumC8019p = enumC8019p2;
                        i11 = i12;
                    }
                }
            }
        }
        AbstractC6405j.m14275c(enumC8019p);
        int i13 = enumC8019p.opcode;
        maxOpcode = i13;
        int i14 = i13 + 1;
        EnumC8019p[] enumC8019pArr = new EnumC8019p[i14];
        for (int i15 = 0; i15 < i14; i15++) {
            EnumC8019p[] enumC8019pArrValues2 = values();
            int length2 = enumC8019pArrValues2.length;
            int i16 = 0;
            boolean z9 = false;
            EnumC8019p enumC8019p3 = null;
            while (true) {
                if (i16 >= length2) {
                    if (z9) {
                        break;
                    }
                } else {
                    EnumC8019p enumC8019p4 = enumC8019pArrValues2[i16];
                    if (enumC8019p4.opcode == i15) {
                        if (!z9) {
                            z9 = true;
                            enumC8019p3 = enumC8019p4;
                        }
                    }
                    i16++;
                }
                enumC8019p3 = null;
                break;
            }
            enumC8019pArr[i15] = enumC8019p3;
        }
        byOpcodeArray = enumC8019pArr;
    }

    EnumC8019p(String str, boolean z9) {
        this.controlFrame = z9;
        this.opcode = i;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m17061c() {
        return this.controlFrame;
    }

    /* JADX INFO: renamed from: d */
    public final int m17062d() {
        return this.opcode;
    }
}
