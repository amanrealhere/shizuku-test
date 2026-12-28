package com.samsung.android.sdk.routines.p070v3.template;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7341x;
import p545x9.AbstractC11726g0;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\tH\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ \u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u000e¨\u0006\u001e"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/template/ConfigTemplateDependencySnapshot;", "", "", "Lcom/samsung/android/sdk/routines/v3/template/ConfigTemplateDependency;", "dependencies", "<init>", "(Ljava/util/Set;)V", "Ljava/util/ArrayList;", "Landroid/os/Bundle;", "Lkotlin/collections/ArrayList;", "toWireBundles$routine_plugin_sdk_4_0_27_release", "()Ljava/util/ArrayList;", "toWireBundles", "component1", "()Ljava/util/Set;", "copy", "(Ljava/util/Set;)Lcom/samsung/android/sdk/routines/v3/template/ConfigTemplateDependencySnapshot;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/Set;", "getDependencies", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final /* data */ class ConfigTemplateDependencySnapshot {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Set dependencies;

    /* JADX WARN: Multi-variable type inference failed */
    public ConfigTemplateDependencySnapshot() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ConfigTemplateDependencySnapshot copy$default(ConfigTemplateDependencySnapshot configTemplateDependencySnapshot, Set set, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            set = configTemplateDependencySnapshot.dependencies;
        }
        return configTemplateDependencySnapshot.copy(set);
    }

    public final Set<ConfigTemplateDependency> component1() {
        return this.dependencies;
    }

    public final ConfigTemplateDependencySnapshot copy(Set<? extends ConfigTemplateDependency> dependencies) {
        AbstractC6405j.m14278f(dependencies, "dependencies");
        return new ConfigTemplateDependencySnapshot(dependencies);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ConfigTemplateDependencySnapshot) && AbstractC6405j.m14274b(this.dependencies, ((ConfigTemplateDependencySnapshot) other).dependencies);
    }

    public final Set<ConfigTemplateDependency> getDependencies() {
        return this.dependencies;
    }

    public int hashCode() {
        return this.dependencies.hashCode();
    }

    public String toString() {
        return "ConfigTemplateDependencySnapshot(dependencies=" + this.dependencies + ')';
    }

    public final ArrayList<Bundle> toWireBundles$routine_plugin_sdk_4_0_27_release() {
        List<ConfigTemplateDependency> listM15754p0 = AbstractC7332o.m15754p0(this.dependencies, new Comparator() { // from class: com.samsung.android.sdk.routines.v3.template.ConfigTemplateDependencySnapshot$toWireBundles$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t5, T t8) {
                return AbstractC11726g0.m21021b(((ConfigTemplateDependency) t5).getWireId(), ((ConfigTemplateDependency) t8).getWireId());
            }
        });
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(listM15754p0, 10));
        for (ConfigTemplateDependency configTemplateDependency : listM15754p0) {
            Bundle bundle = new Bundle();
            bundle.putString("kind", configTemplateDependency.getWireId());
            arrayList.add(bundle);
        }
        return new ArrayList<>(arrayList);
    }

    public ConfigTemplateDependencySnapshot(Set<? extends ConfigTemplateDependency> dependencies) {
        AbstractC6405j.m14278f(dependencies, "dependencies");
        this.dependencies = dependencies;
    }

    public /* synthetic */ ConfigTemplateDependencySnapshot(Set set, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? C7341x.f30923a : set);
    }
}
