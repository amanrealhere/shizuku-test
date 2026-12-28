package p365p2;

import android.graphics.Matrix;
import android.view.Choreographer;
import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import java.util.ArrayList;
import lu.EnumC6861j;
import p003a2.C0069z0;
import p081d2.C3790r;
import p256k2.C6284b0;
import p256k2.C6285c;
import p522w9.AbstractC11248pe;

/* JADX INFO: renamed from: p2.c */
/* JADX INFO: loaded from: classes.dex */
public final class C8107c {

    /* JADX INFO: renamed from: a */
    public final View f34291a;

    /* JADX INFO: renamed from: b */
    public final Object f34292b;

    public C8107c(View view) {
        this.f34291a = view;
        this.f34292b = AbstractC11248pe.m20528a(EnumC6861j.NONE, new C0069z0(19, this));
    }

    public C8107c(View view, C3790r c3790r) {
        new C8107c(view);
        Choreographer.getInstance();
        this.f34291a = view;
        new C8108d(new C6285c("", null, null, null), C6284b0.f27773b);
        int i11 = C8106b.f34286e;
        new ArrayList();
        this.f34292b = AbstractC11248pe.m20528a(EnumC6861j.NONE, new C0069z0(20, this));
        new CursorAnchorInfo.Builder();
        new Matrix();
    }
}
