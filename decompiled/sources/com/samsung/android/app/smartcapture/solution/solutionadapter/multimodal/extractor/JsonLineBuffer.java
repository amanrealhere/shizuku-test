package com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.extractor;

import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7337t;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/extractor/JsonLineBuffer;", "", "<init>", "()V", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class JsonLineBuffer {

    /* JADX INFO: renamed from: a */
    public final StringBuilder f17479a = new StringBuilder();

    /* JADX INFO: renamed from: b */
    public static ArrayList m8226b(String str) {
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        int i12 = 0;
        boolean z9 = false;
        boolean z11 = false;
        int i13 = 0;
        int i14 = 0;
        while (i11 < str.length()) {
            char cCharAt = str.charAt(i11);
            int i15 = i12 + 1;
            if (z9) {
                z9 = false;
            } else if (z11 && cCharAt == '\\') {
                z9 = true;
            } else if (cCharAt == '\"') {
                z11 = !z11;
            } else if (!z11) {
                if (cCharAt == '{') {
                    int i16 = i13 + 1;
                    if (i13 == 0) {
                        i14 = i12;
                    }
                    i13 = i16;
                } else if (cCharAt == '}' && i13 > 0 && (i13 = i13 - 1) == 0) {
                    String strSubstring = str.substring(i14, i15);
                    AbstractC6405j.m14277e(strSubstring, "substring(...)");
                    arrayList.add(strSubstring);
                }
            }
            i11++;
            i12 = i15;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public final ArrayList m8227a(String chunk) {
        AbstractC6405j.m14278f(chunk, "chunk");
        StringBuilder sb2 = this.f17479a;
        sb2.append(chunk);
        ArrayList arrayList = new ArrayList();
        while (true) {
            int iIndexOf = sb2.indexOf("\n");
            if (iIndexOf < 0) {
                return arrayList;
            }
            String strSubstring = sb2.substring(0, iIndexOf);
            sb2.delete(0, iIndexOf + 1);
            AbstractC6405j.m14275c(strSubstring);
            AbstractC7337t.m15788r(arrayList, m8226b(strSubstring));
        }
    }
}
