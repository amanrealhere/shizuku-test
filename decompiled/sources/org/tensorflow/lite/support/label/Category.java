package org.tensorflow.lite.support.label;

import java.util.Objects;
import org.tensorflow.lite.annotations.UsedByReflection;
import p257k3.AbstractC6317a;

/* JADX INFO: loaded from: classes2.dex */
@UsedByReflection
public final class Category {

    /* JADX INFO: renamed from: a */
    public final int f33837a;

    /* JADX INFO: renamed from: b */
    public final String f33838b;

    /* JADX INFO: renamed from: c */
    public final String f33839c;

    /* JADX INFO: renamed from: d */
    public final float f33840d;

    @UsedByReflection
    public Category(String label, float score) {
        this(label, "", score, -1);
    }

    @UsedByReflection
    public static Category create(String label, String displayName, float score, int index) {
        return new Category(label, displayName, score, index);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Category) {
            Category category = (Category) obj;
            if (category.f33838b.equals(this.f33838b) && category.f33839c.equals(this.f33839c) && Math.abs(category.f33840d - this.f33840d) < 1.0E-6f && category.f33837a == this.f33837a) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f33838b, this.f33839c, Float.valueOf(this.f33840d), Integer.valueOf(this.f33837a));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("<Category \"");
        sb2.append(this.f33838b);
        sb2.append("\" (displayName=");
        sb2.append(this.f33839c);
        sb2.append(" score=");
        sb2.append(this.f33840d);
        sb2.append(" index=");
        return AbstractC6317a.m14169m(sb2, this.f33837a, ")>");
    }

    public Category(String str, String str2, float f11, int i11) {
        this.f33838b = str;
        this.f33839c = str2;
        this.f33840d = f11;
        this.f33837a = i11;
    }

    @UsedByReflection
    public static Category create(String label, String displayName, float score) {
        return new Category(label, displayName, score, -1);
    }
}
