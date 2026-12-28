package com.samsung.android.app.smartcapture.solution.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/model/ClassificationMethod;", "", "RULE", "RULE_AND_SMALL_MODEL", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ClassificationMethod {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ClassificationMethod[] $VALUES;
    public static final ClassificationMethod RULE;
    public static final ClassificationMethod RULE_AND_SMALL_MODEL;

    static {
        ClassificationMethod classificationMethod = new ClassificationMethod("RULE", 0);
        RULE = classificationMethod;
        ClassificationMethod classificationMethod2 = new ClassificationMethod("RULE_AND_SMALL_MODEL", 1);
        RULE_AND_SMALL_MODEL = classificationMethod2;
        ClassificationMethod[] classificationMethodArr = {classificationMethod, classificationMethod2};
        $VALUES = classificationMethodArr;
        $ENTRIES = AbstractC11664aa.m20951a(classificationMethodArr);
    }

    public static ClassificationMethod valueOf(String str) {
        return (ClassificationMethod) Enum.valueOf(ClassificationMethod.class, str);
    }

    public static ClassificationMethod[] values() {
        return (ClassificationMethod[]) $VALUES.clone();
    }
}
