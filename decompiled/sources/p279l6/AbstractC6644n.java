package p279l6;

import android.animation.ObjectAnimator;
import android.animation.TypeConverter;
import android.graphics.Path;
import android.util.Property;

/* JADX INFO: renamed from: l6.n */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6644n {
    /* JADX INFO: renamed from: a */
    public static <T, V> ObjectAnimator m14722a(T t5, Property<T, V> property, Path path) {
        return ObjectAnimator.ofObject(t5, property, (TypeConverter) null, path);
    }
}
