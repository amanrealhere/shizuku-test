package com.samsung.android.app.smartcapture.solution.util;

import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import lu.EnumC6861j;
import mu.C7339v;
import mu.C7340w;
import p004a3.AbstractC0073a;
import p330ny.InterfaceC7696a;
import p330ny.InterfaceC7702g;
import p344og.C7879b;
import p522w9.AbstractC11248pe;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/util/Model;", "", "Companion", "$serializer", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC7702g
public final /* data */ class Model {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);

    /* JADX INFO: renamed from: d */
    public static final Lazy[] f17640d;

    /* JADX INFO: renamed from: a */
    public final List f17641a;

    /* JADX INFO: renamed from: b */
    public final Map f17642b;

    /* JADX INFO: renamed from: c */
    public final String f17643c;

    @Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/util/Model$Companion;", "", "<init>", "()V", "Lny/a;", "Lcom/samsung/android/app/smartcapture/solution/util/Model;", "serializer", "()Lny/a;", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        public final InterfaceC7696a serializer() {
            return Model$$serializer.f17644a;
        }

        private Companion() {
        }
    }

    static {
        EnumC6861j enumC6861j = EnumC6861j.PUBLICATION;
        f17640d = new Lazy[]{AbstractC11248pe.m20528a(enumC6861j, new C7879b(13)), AbstractC11248pe.m20528a(enumC6861j, new C7879b(14)), null};
    }

    public /* synthetic */ Model(int i11, List list, Map map, String str) {
        this.f17641a = (i11 & 1) == 0 ? C7339v.f30921a : list;
        if ((i11 & 2) == 0) {
            this.f17642b = C7340w.f30922a;
        } else {
            this.f17642b = map;
        }
        if ((i11 & 4) == 0) {
            this.f17643c = "</w>";
        } else {
            this.f17643c = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Model)) {
            return false;
        }
        Model model = (Model) obj;
        return AbstractC6405j.m14274b(this.f17641a, model.f17641a) && AbstractC6405j.m14274b(this.f17642b, model.f17642b) && AbstractC6405j.m14274b(this.f17643c, model.f17643c);
    }

    public final int hashCode() {
        int iHashCode = (this.f17642b.hashCode() + (this.f17641a.hashCode() * 31)) * 31;
        String str = this.f17643c;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Model(merges=");
        sb2.append(this.f17641a);
        sb2.append(", vocab=");
        sb2.append(this.f17642b);
        sb2.append(", end_of_word_suffix=");
        return AbstractC0073a.m167s(sb2, this.f17643c, ")");
    }
}
