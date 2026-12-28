package com.samsung.android.app.smartcapture.solution.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import mu.AbstractC7333p;
import mu.C7339v;
import p545x9.AbstractC11664aa;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'MUSIC' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/model/IconLabel;", "", "", "index", "I", "c", "()I", "", "", "allowPackages", "Ljava/util/List;", "a", "()Ljava/util/List;", "Companion", "MUSIC", "TRENDING", "THREAD", "OTHER", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class IconLabel {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ IconLabel[] $VALUES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    public static final IconLabel MUSIC;
    public static final IconLabel OTHER;
    public static final IconLabel THREAD;
    public static final IconLabel TRENDING;
    private final List<String> allowPackages;
    private final int index;

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/model/IconLabel$Companion;", "", "<init>", "()V", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        int i11 = 0;
        IconLabel iconLabel = new IconLabel("MUSIC", i11, i11);
        MUSIC = iconLabel;
        IconLabel iconLabel2 = new IconLabel(1, 1, "TRENDING", AbstractC7333p.m15779i("com.instagram.android"));
        TRENDING = iconLabel2;
        int i12 = 2;
        IconLabel iconLabel3 = new IconLabel("THREAD", i12, i12);
        THREAD = iconLabel3;
        int i13 = 3;
        IconLabel iconLabel4 = new IconLabel("OTHER", i13, i13);
        OTHER = iconLabel4;
        IconLabel[] iconLabelArr = {iconLabel, iconLabel2, iconLabel3, iconLabel4};
        $VALUES = iconLabelArr;
        $ENTRIES = AbstractC11664aa.m20951a(iconLabelArr);
        INSTANCE = new Companion(i11);
    }

    public IconLabel(int i11, int i12, String str, List list) {
        super(str, i11);
        this.index = i12;
        this.allowPackages = list;
    }

    /* JADX INFO: renamed from: b */
    public static EnumEntries m7884b() {
        return $ENTRIES;
    }

    public static IconLabel valueOf(String str) {
        return (IconLabel) Enum.valueOf(IconLabel.class, str);
    }

    public static IconLabel[] values() {
        return (IconLabel[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getAllowPackages() {
        return this.allowPackages;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getIndex() {
        return this.index;
    }

    public /* synthetic */ IconLabel(String str, int i11, int i12) {
        this(i11, i12, str, C7339v.f30921a);
    }
}
