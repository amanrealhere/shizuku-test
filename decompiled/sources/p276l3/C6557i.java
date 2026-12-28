package p276l3;

import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;

/* JADX INFO: renamed from: l3.i */
/* JADX INFO: loaded from: classes.dex */
public final class C6557i {

    /* JADX INFO: renamed from: a */
    public final ColorStateList f28700a;

    /* JADX INFO: renamed from: b */
    public final Configuration f28701b;

    /* JADX INFO: renamed from: c */
    public final int f28702c;

    public C6557i(ColorStateList colorStateList, Configuration configuration, Resources.Theme theme) {
        this.f28700a = colorStateList;
        this.f28701b = configuration;
        this.f28702c = theme == null ? 0 : theme.hashCode();
    }
}
