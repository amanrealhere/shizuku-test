package p356ot;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: ot.m */
/* JADX INFO: loaded from: classes2.dex */
public final class C8016m {

    /* JADX INFO: renamed from: a */
    public final AtomicReference f33945a = new AtomicReference(EnumC8014k.HEADER0);

    /* JADX INFO: renamed from: b */
    public boolean f33946b;

    /* JADX INFO: renamed from: c */
    public boolean f33947c;

    /* JADX INFO: renamed from: d */
    public boolean f33948d;

    /* JADX INFO: renamed from: e */
    public boolean f33949e;

    /* JADX INFO: renamed from: f */
    public boolean f33950f;

    /* JADX INFO: renamed from: g */
    public int f33951g;

    /* JADX INFO: renamed from: h */
    public int f33952h;

    /* JADX INFO: renamed from: i */
    public int f33953i;

    /* JADX INFO: renamed from: j */
    public long f33954j;

    /* JADX INFO: renamed from: k */
    public Integer f33955k;

    /* JADX INFO: renamed from: a */
    public final EnumC8019p m17058a() {
        C8018o c8018o = EnumC8019p.Companion;
        int i11 = this.f33951g;
        c8018o.getClass();
        EnumC8019p enumC8019p = (i11 < 0 || i11 > EnumC8019p.maxOpcode) ? null : EnumC8019p.byOpcodeArray[i11];
        if (enumC8019p != null) {
            return enumC8019p;
        }
        throw new IllegalStateException("Unsupported opcode " + Integer.toHexString(this.f33951g));
    }
}
