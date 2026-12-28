package p545x9;

import java.util.ArrayList;
import kotlin.Pair;
import p402qq.C8605a;

/* JADX INFO: renamed from: x9.t6 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11888t6 {
    /* JADX INFO: renamed from: a */
    public static final Pair m21260a(long j11, long j12) {
        if (j11 == 0) {
            return new Pair(0L, Long.valueOf(j12));
        }
        long j13 = j11 - 1;
        long jM21228a = (1 << (AbstractC11876s6.m21228a(j13 ^ j12) - 1)) - 1;
        return new Pair(Long.valueOf((~j13) & jM21228a), Long.valueOf(j12 & jM21228a));
    }

    /* JADX INFO: renamed from: b */
    public static final void m21261b(long j11, long j12, ArrayList arrayList) {
        Pair pairM21260a = m21260a(j11, j12);
        long jLongValue = ((Number) pairM21260a.f28131a).longValue();
        long jLongValue2 = ((Number) pairM21260a.f28132b).longValue();
        while (jLongValue != 0) {
            int iNumberOfTrailingZeros = jLongValue == 0 ? 64 : Long.numberOfTrailingZeros(jLongValue);
            long j13 = 1 << iNumberOfTrailingZeros;
            arrayList.add(new C8605a(iNumberOfTrailingZeros, j11 >> iNumberOfTrailingZeros));
            j11 += j13;
            jLongValue ^= j13;
        }
        while (jLongValue2 != 0) {
            int iM21228a = AbstractC11876s6.m21228a(jLongValue2) - 1;
            long j14 = 1 << iM21228a;
            arrayList.add(new C8605a(iM21228a, j11 >> iM21228a));
            j11 += j14;
            jLongValue2 ^= j14;
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m21262c(ArrayList arrayList, int i11, int i12) {
        for (int i13 = i12 - 1; i11 < i13; i13--) {
            C8605a c8605a = (C8605a) arrayList.get(i11);
            arrayList.set(i11, arrayList.get(i13));
            arrayList.set(i13, c8605a);
            i11++;
        }
    }
}
