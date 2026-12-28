package com.samsung.android.aidrawing.imagen.data.param.controlnet;

import ad.InterfaceC0241b;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, m14256d2 = {"Lcom/samsung/android/aidrawing/imagen/data/param/controlnet/ControlPluginConfig;", "", "", "Lcom/samsung/android/aidrawing/imagen/data/param/controlnet/Condition;", "a", "Ljava/util/List;", "getConditions", "()Ljava/util/List;", "conditions", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class ControlPluginConfig {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @InterfaceC0241b("conditions")
    private final List<Condition> conditions;

    public ControlPluginConfig() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ControlPluginConfig) && AbstractC6405j.m14274b(this.conditions, ((ControlPluginConfig) obj).conditions);
    }

    public final int hashCode() {
        return this.conditions.hashCode();
    }

    public final String toString() {
        return AbstractC8471a.m17549j("ControlPluginConfig(conditions=", ")", this.conditions);
    }

    public ControlPluginConfig(List list) {
        this.conditions = list;
    }

    public /* synthetic */ ControlPluginConfig(int i11) {
        this(AbstractC7333p.m15779i(new Condition(0.0f, 15)));
    }
}
