package com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.entropic;

import android.content.Context;
import android.text.TextUtils;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.C2157e;
import com.samsung.android.lvmmanager.p065ai.direct.C2824b;
import gl.C5140a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.List;
import java.util.Locale;
import java.util.StringJoiner;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/* JADX INFO: loaded from: classes.dex */
public abstract class EntropicEntityExtractor {

    /* JADX INFO: renamed from: a */
    public static Pattern f17444a;

    /* JADX INFO: renamed from: b */
    public static Pattern f17445b;

    /* JADX INFO: renamed from: c */
    public static final List f17446c = Arrays.asList("membership_brand_names_en", "membership_brand_names_fr");

    /* JADX INFO: renamed from: a */
    public static EnumMap m8203a(Context context, String str, EnumSet enumSet) {
        String string;
        EnumMap enumMap = new EnumMap(ENTITY_TYPE.class);
        if (!TextUtils.isEmpty(str) && !enumSet.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            enumSet.forEach(new C5140a(0, arrayList));
            String[] strArrSplit = str.replaceAll("\\s+", " ").trim().split(" ");
            boolean zDisjoint = Collections.disjoint((Collection) enumSet.stream().map(new C2824b(14)).collect(Collectors.toList()), f17446c);
            XorFilterHelper xorFilterHelperM8211b = XorFilterHelper.m8211b(context, enumSet);
            int i11 = 0;
            while (i11 < strArrSplit.length) {
                for (int i12 = 5; i12 > 0; i12--) {
                    try {
                        if (zDisjoint) {
                            String str2 = strArrSplit[i11];
                            if (f17444a == null) {
                                f17444a = Pattern.compile("[a-zA-z0-9]+[.,!@#:\"%*+=;]+[a-zA-z0-9]+");
                            }
                            if (f17444a.matcher(str2).find()) {
                                break;
                            }
                            if (i12 >= 2) {
                                String str3 = strArrSplit[i11];
                                if (f17445b == null) {
                                    f17445b = Pattern.compile("(?:\\s|^)[a-zA-z0-9]+[,!@#':\"%*+=;]+(?:\\s|$)");
                                }
                                if (f17445b.matcher(str3).find()) {
                                    continue;
                                }
                            }
                        }
                        ArrayList arrayListM8213a = xorFilterHelperM8211b.m8213a(string != null ? string.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9À-ÿ가-힣ぁ-んァ-ン一-龯ー\\s]", "").replaceAll("\\s+", " ").trim() : null, arrayList);
                        if (!arrayListM8213a.isEmpty()) {
                            arrayListM8213a.forEach(new C2157e(10, enumMap, string));
                            i11 += i12 - 1;
                            break;
                        }
                    } catch (UnsupportedOperationException unused) {
                        continue;
                    }
                    int i13 = i11 + i12;
                    if (i13 > strArrSplit.length) {
                        string = null;
                    } else {
                        StringJoiner stringJoiner = new StringJoiner(" ");
                        for (int i14 = i11; i14 < i13; i14++) {
                            stringJoiner.add(strArrSplit[i14]);
                        }
                        string = stringJoiner.toString();
                    }
                }
                i11++;
            }
        }
        return enumMap;
    }
}
