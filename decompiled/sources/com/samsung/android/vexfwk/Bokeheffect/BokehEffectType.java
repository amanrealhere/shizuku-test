package com.samsung.android.vexfwk.Bokeheffect;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\b¨\u0006\t"}, m14256d2 = {"Lcom/samsung/android/vexfwk/Bokeheffect/BokehEffectType;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "EFFECT_TYPE_BOKEH_LENS", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public enum BokehEffectType {
    EFFECT_TYPE_BOKEH_LENS(0);

    private static final /* synthetic */ EnumEntries $ENTRIES = AbstractC11664aa.m20951a(values());
    private final int value;

    BokehEffectType(int i11) {
        this.value = i11;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }
}
