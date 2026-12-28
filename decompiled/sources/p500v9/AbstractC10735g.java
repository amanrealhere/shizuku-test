package p500v9;

import com.google.protobuf.EnumC1814f0;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.List;
import p003a2.AbstractC0055s0;
import p003a2.InterfaceC0032h0;
import p003a2.InterfaceC0037j0;
import p003a2.InterfaceC0039k0;
import p163g0.C4976p0;
import p163g0.InterfaceC4974o0;
import p457t9.C9778s;
import p474u9.AbstractC10109e9;
import p522w9.AbstractC11346v1;

/* JADX INFO: renamed from: v9.g */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10735g {

    /* JADX INFO: renamed from: a */
    public static C9778s f42862a;

    /* JADX INFO: renamed from: a */
    public static InterfaceC0037j0 m20067a(InterfaceC4974o0 interfaceC4974o0, int i11, int i12, int i13, int i14, int i15, InterfaceC0039k0 interfaceC0039k0, List list, AbstractC0055s0[] abstractC0055s0Arr, int i16) throws Throwable {
        int[] iArr;
        float f11;
        String str;
        long j11;
        int i17;
        int i18;
        int iM20596c;
        int i19;
        int i21;
        int i22;
        String str2;
        int i23;
        boolean z9;
        List list2 = list;
        int i24 = i16;
        long j12 = i15;
        int[] iArr2 = new int[i24];
        float f12 = 0.0f;
        int i25 = 0;
        int i26 = 0;
        int i27 = 0;
        int iMin = 0;
        int iMax = 0;
        while (i25 < i24) {
            InterfaceC0032h0 interfaceC0032h0 = (InterfaceC0032h0) list2.get(i25);
            float fM19351b = AbstractC10109e9.m19351b(AbstractC10109e9.m19350a(interfaceC0032h0));
            if (fM19351b > 0.0f) {
                f12 += fM19351b;
                i26++;
                i25 = i25;
            } else {
                int i28 = i13 - i27;
                AbstractC0055s0 abstractC0055s0Mo94z = abstractC0055s0Arr[i25];
                if (abstractC0055s0Mo94z == null) {
                    abstractC0055s0Mo94z = interfaceC0032h0.mo94z(interfaceC4974o0.mo12404e(0, i13 == Integer.MAX_VALUE ? EnumC1814f0.EDITION_MAX_VALUE : i28 < 0 ? 0 : i28, i14, false));
                }
                AbstractC0055s0 abstractC0055s0 = abstractC0055s0Mo94z;
                int iMo12403c = interfaceC4974o0.mo12403c(abstractC0055s0);
                int iMo12405g = interfaceC4974o0.mo12405g(abstractC0055s0);
                iArr2[i25] = iMo12403c;
                int i29 = i28 - iMo12403c;
                if (i29 < 0) {
                    i29 = 0;
                }
                iMin = Math.min(i15, i29);
                i27 += iMo12403c + iMin;
                iMax = Math.max(iMax, iMo12405g);
                abstractC0055s0Arr[i25] = abstractC0055s0;
                f12 = f12;
            }
            i25++;
        }
        float f13 = f12;
        int i31 = iMax;
        if (i26 != 0) {
            int i32 = i13 != Integer.MAX_VALUE ? i13 : i11;
            long j13 = ((long) (i26 - 1)) * j12;
            iArr = iArr2;
            long j14 = ((long) (i32 - i27)) - j13;
            if (j14 < 0) {
                j14 = 0;
            }
            float f14 = j14 / f13;
            long jRound = j14;
            int i33 = 0;
            while (true) {
                f11 = f14;
                str = "fixedSpace ";
                j11 = j14;
                if (i33 >= i24) {
                    break;
                }
                int i34 = i33;
                float fM19351b2 = AbstractC10109e9.m19351b(AbstractC10109e9.m19350a((InterfaceC0032h0) list2.get(i33)));
                float f15 = f11 * fM19351b2;
                try {
                    jRound -= (long) Math.round(f15);
                    i33 = i34 + 1;
                    list2 = list;
                    f14 = f11;
                    j14 = j11;
                } catch (IllegalArgumentException e2) {
                    StringBuilder sbM8502s = AbstractC2834b.m8502s("This log indicates a hard-to-reproduce Compose issue, modified with additional debugging details. Please help us by adding your experiences to the bug link provided. Thank you for helping us improve Compose. https://issuetracker.google.com/issues/297974033 mainAxisMax ", "mainAxisMin ", "targetSpace ", i13, i11);
                    sbM8502s.append(i32);
                    sbM8502s.append("arrangementSpacingPx ");
                    sbM8502s.append(j12);
                    sbM8502s.append("weightChildrenCount ");
                    sbM8502s.append(i26);
                    sbM8502s.append("fixedSpace ");
                    sbM8502s.append(i27);
                    sbM8502s.append("arrangementSpacingTotal ");
                    sbM8502s.append(j13);
                    sbM8502s.append("remainingToTarget ");
                    sbM8502s.append(j11);
                    sbM8502s.append("totalWeight ");
                    sbM8502s.append(f13);
                    sbM8502s.append("weightUnitSpace ");
                    sbM8502s.append(f11);
                    sbM8502s.append("itemWeight ");
                    sbM8502s.append(fM19351b2);
                    sbM8502s.append("weightedSize ");
                    sbM8502s.append(f15);
                    throw new IllegalArgumentException(sbM8502s.toString()).initCause(e2);
                }
            }
            int i35 = i31;
            int i36 = 0;
            int i37 = 0;
            while (true) {
                long j15 = j11;
                if (i37 >= i24) {
                    i17 = i27;
                    i18 = 0;
                    i31 = i35;
                    iM20596c = AbstractC11346v1.m20596c((int) (((long) i36) + j13), 0, i13 - i17);
                    break;
                }
                if (abstractC0055s0Arr[i37] == null) {
                    i19 = i37;
                    InterfaceC0032h0 interfaceC0032h1 = (InterfaceC0032h0) list.get(i37);
                    C4976p0 c4976p0M19350a = AbstractC10109e9.m19350a(interfaceC0032h1);
                    i22 = i27;
                    float fM19351b3 = AbstractC10109e9.m19351b(c4976p0M19350a);
                    if (fM19351b3 <= 0.0f) {
                        throw new IllegalStateException("All weights <= 0 should have placeables");
                    }
                    int iSignum = Long.signum(jRound);
                    String str3 = str;
                    int i38 = i26;
                    jRound -= (long) iSignum;
                    float f16 = f11 * fM19351b3;
                    int iMax2 = Math.max(0, Math.round(f16) + iSignum);
                    if (c4976p0M19350a != null) {
                        try {
                            z9 = c4976p0M19350a.f23533b;
                        } catch (IllegalArgumentException e11) {
                            e = e11;
                            StringBuilder sbM8502s2 = AbstractC2834b.m8502s("This log indicates a hard-to-reproduce Compose issue, modified with additional debugging details. Please help us by adding your experiences to the bug link provided. Thank you for helping us improve Compose. https://issuetracker.google.com/issues/300280216 mainAxisMax ", "mainAxisMin ", "targetSpace ", i13, i11);
                            sbM8502s2.append(i32);
                            sbM8502s2.append("arrangementSpacingPx ");
                            sbM8502s2.append(j12);
                            sbM8502s2.append("weightChildrenCount ");
                            sbM8502s2.append(i38);
                            sbM8502s2.append(str3);
                            sbM8502s2.append(i22);
                            sbM8502s2.append("arrangementSpacingTotal ");
                            sbM8502s2.append(j13);
                            sbM8502s2.append("remainingToTarget ");
                            sbM8502s2.append(j15);
                            sbM8502s2.append("totalWeight ");
                            sbM8502s2.append(f13);
                            sbM8502s2.append("weightUnitSpace ");
                            sbM8502s2.append(f11);
                            sbM8502s2.append("weight ");
                            sbM8502s2.append(fM19351b3);
                            sbM8502s2.append("weightedSize ");
                            sbM8502s2.append(f16);
                            sbM8502s2.append("crossAxisDesiredSize nullremainderUnit ");
                            sbM8502s2.append(iSignum);
                            sbM8502s2.append("childMainAxisSize ");
                            sbM8502s2.append(iMax2);
                            throw new IllegalArgumentException(sbM8502s2.toString()).initCause(e);
                        }
                    } else {
                        z9 = true;
                    }
                    try {
                        AbstractC0055s0 abstractC0055s0Mo94z2 = interfaceC0032h1.mo94z(interfaceC4974o0.mo12404e((!z9 || iMax2 == Integer.MAX_VALUE) ? 0 : iMax2, iMax2, i14, true));
                        int iMo12403c2 = interfaceC4974o0.mo12403c(abstractC0055s0Mo94z2);
                        int iMo12405g2 = interfaceC4974o0.mo12405g(abstractC0055s0Mo94z2);
                        iArr[i19] = iMo12403c2;
                        int iMax3 = Math.max(i35, iMo12405g2);
                        abstractC0055s0Arr[i19] = abstractC0055s0Mo94z2;
                        i23 = i36 + iMo12403c2;
                        i35 = iMax3;
                        i21 = i38;
                        str2 = str3;
                    } catch (IllegalArgumentException e12) {
                        e = e12;
                        StringBuilder sbM8502s3 = AbstractC2834b.m8502s("This log indicates a hard-to-reproduce Compose issue, modified with additional debugging details. Please help us by adding your experiences to the bug link provided. Thank you for helping us improve Compose. https://issuetracker.google.com/issues/300280216 mainAxisMax ", "mainAxisMin ", "targetSpace ", i13, i11);
                        sbM8502s3.append(i32);
                        sbM8502s3.append("arrangementSpacingPx ");
                        sbM8502s3.append(j12);
                        sbM8502s3.append("weightChildrenCount ");
                        sbM8502s3.append(i38);
                        sbM8502s3.append(str3);
                        sbM8502s3.append(i22);
                        sbM8502s3.append("arrangementSpacingTotal ");
                        sbM8502s3.append(j13);
                        sbM8502s3.append("remainingToTarget ");
                        sbM8502s3.append(j15);
                        sbM8502s3.append("totalWeight ");
                        sbM8502s3.append(f13);
                        sbM8502s3.append("weightUnitSpace ");
                        sbM8502s3.append(f11);
                        sbM8502s3.append("weight ");
                        sbM8502s3.append(fM19351b3);
                        sbM8502s3.append("weightedSize ");
                        sbM8502s3.append(f16);
                        sbM8502s3.append("crossAxisDesiredSize nullremainderUnit ");
                        sbM8502s3.append(iSignum);
                        sbM8502s3.append("childMainAxisSize ");
                        sbM8502s3.append(iMax2);
                        throw new IllegalArgumentException(sbM8502s3.toString()).initCause(e);
                    }
                } else {
                    i19 = i37;
                    i21 = i26;
                    i22 = i27;
                    str2 = str;
                    i23 = i36;
                }
                j11 = j15;
                i36 = i23;
                i37 = i19 + 1;
                str = str2;
                i27 = i22;
                i26 = i21;
                i24 = i16;
            }
        } else {
            iArr = iArr2;
            i17 = i27 - iMin;
            i18 = 0;
            iM20596c = 0;
        }
        int i39 = i17 + iM20596c;
        if (i39 < 0) {
            i39 = i18;
        }
        int iMax4 = Math.max(i39, i11);
        int iMax5 = Math.max(i31, Math.max(i12, i18));
        int[] iArr3 = new int[i16];
        for (int i41 = i18; i41 < i16; i41++) {
            iArr3[i41] = i18;
        }
        interfaceC4974o0.mo12407j(iMax4, interfaceC0039k0, iArr, iArr3);
        return interfaceC4974o0.mo12406i(abstractC0055s0Arr, interfaceC0039k0, iArr3, iMax4, iMax5);
    }
}
