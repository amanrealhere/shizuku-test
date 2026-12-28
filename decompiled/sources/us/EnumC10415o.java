package us;

import java.util.ArrayList;
import mu.AbstractC7332o;

/* JADX INFO: renamed from: us.o */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC10415o {
    READ(1),
    WRITE(4),
    ACCEPT(16),
    CONNECT(8);

    private static final int[] flags;
    private static final int size;
    private final int flag;
    public static final C10414n Companion = new C10414n();
    private static final EnumC10415o[] AllInterests = values();

    static {
        EnumC10415o[] enumC10415oArrValues = values();
        ArrayList arrayList = new ArrayList(enumC10415oArrValues.length);
        for (EnumC10415o enumC10415o : enumC10415oArrValues) {
            arrayList.add(Integer.valueOf(enumC10415o.flag));
        }
        flags = AbstractC7332o.m15760u0(arrayList);
        size = values().length;
    }

    EnumC10415o(int i11) {
        this.flag = i11;
    }

    /* JADX INFO: renamed from: c */
    public final int m19675c() {
        return this.flag;
    }
}
