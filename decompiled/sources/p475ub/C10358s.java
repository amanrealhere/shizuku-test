package p475ub;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;
import java.util.AbstractMap;
import java.util.EnumSet;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: ub.s */
/* JADX INFO: loaded from: classes.dex */
public class C10358s extends AbstractMap implements Cloneable {

    /* JADX INFO: renamed from: a */
    public Map f41530a;

    /* JADX INFO: renamed from: b */
    public final C10345f f41531b;

    public C10358s() {
        this(EnumSet.noneOf(EnumC10357r.class));
    }

    @Override // java.util.AbstractMap
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C10358s clone() {
        try {
            C10358s c10358s = (C10358s) super.clone();
            AbstractC10347h.m19608b(this, c10358s);
            c10358s.f41530a = (Map) AbstractC10347h.m19607a(this.f41530a);
            return c10358s;
        } catch (CloneNotSupportedException e2) {
            throw new IllegalStateException(e2);
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Object put(Object obj, String str) {
        C10345f c10345f = this.f41531b;
        C10354o c10354oM19606a = c10345f.m19606a(str);
        if (c10354oM19606a != null) {
            Object objM19619a = C10354o.m19619a(this, c10354oM19606a.f41522b);
            c10354oM19606a.m19623e(this, obj);
            return objM19619a;
        }
        if (c10345f.f41489a) {
            str = str.toLowerCase(Locale.US);
        }
        return this.f41530a.put(str, obj);
    }

    /* JADX INFO: renamed from: c */
    public void mo18237c(String str, Object obj) {
        C10345f c10345f = this.f41531b;
        C10354o c10354oM19606a = c10345f.m19606a(str);
        if (c10354oM19606a != null) {
            c10354oM19606a.m19623e(this, obj);
            return;
        }
        if (c10345f.f41489a) {
            str = str.toLowerCase(Locale.US);
        }
        this.f41530a.put(str, obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return new C10356q(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof C10358s)) {
            C10358s c10358s = (C10358s) obj;
            if (super.equals(c10358s) && Objects.equals(this.f41531b, c10358s.f41531b)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        String lowerCase = (String) obj;
        C10345f c10345f = this.f41531b;
        C10354o c10354oM19606a = c10345f.m19606a(lowerCase);
        if (c10354oM19606a != null) {
            return C10354o.m19619a(this, c10354oM19606a.f41522b);
        }
        if (c10345f.f41489a) {
            lowerCase = lowerCase.toLowerCase(Locale.US);
        }
        return this.f41530a.get(lowerCase);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        return Objects.hash(Integer.valueOf(super.hashCode()), this.f41531b);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            mo18237c((String) entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        String lowerCase = (String) obj;
        C10345f c10345f = this.f41531b;
        if (c10345f.m19606a(lowerCase) != null) {
            throw new UnsupportedOperationException();
        }
        if (c10345f.f41489a) {
            lowerCase = lowerCase.toLowerCase(Locale.US);
        }
        return this.f41530a.remove(lowerCase);
    }

    @Override // java.util.AbstractMap
    public String toString() {
        StringBuilder sb2 = new StringBuilder("GenericData{classInfo=");
        sb2.append(this.f41531b.f41491c);
        sb2.append(ArcCommonLog.TAG_COMMA);
        return AbstractC0073a.m167s(sb2, super.toString(), ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT);
    }

    public C10358s(EnumSet enumSet) {
        this.f41530a = C10342c.m19601b();
        this.f41531b = C10345f.m19605b(getClass(), enumSet.contains(EnumC10357r.IGNORE_CASE));
    }
}
