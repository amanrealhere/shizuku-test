package ge;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: ge.c */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC5133c {
    SAMSUNG_PAY_INDONESIA(EnumC5134d.DANA, EnumC5134d.EMVCo_IND),
    SAMSUNG_PAY_INDIA(EnumC5134d.UPI, EnumC5134d.UPI_PAYTM, EnumC5134d.PAYTM, EnumC5134d.EMVCo_BHARAT),
    PIX(EnumC5134d.EMVCo_PIX),
    OTHER(EnumC5134d.EMVCo_OTHER);

    private final Set<EnumC5134d> mPayResultTypeSet;

    EnumC5133c(EnumC5134d... enumC5134dArr) {
        HashSet hashSet = new HashSet();
        this.mPayResultTypeSet = hashSet;
        hashSet.addAll(Arrays.asList((EnumC5134d[]) enumC5134dArr.clone()));
    }

    /* JADX INFO: renamed from: a */
    public final boolean m12606a(EnumC5134d enumC5134d) {
        return this.mPayResultTypeSet.contains(enumC5134d);
    }
}
