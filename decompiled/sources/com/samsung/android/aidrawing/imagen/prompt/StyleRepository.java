package com.samsung.android.aidrawing.imagen.prompt;

import com.samsung.android.aidrawing.application.DrawingActivity;
import com.samsung.android.app.smartcapture.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/imagen/prompt/StyleRepository;", "", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class StyleRepository {

    /* JADX INFO: renamed from: a */
    public final List f9310a;

    /* JADX INFO: renamed from: b */
    public final List f9311b;

    /* JADX INFO: renamed from: c */
    public final List f9312c;

    public StyleRepository(DrawingActivity drawingActivity) {
        String string = drawingActivity.getResources().getString(R.string.watercolor_painting);
        AbstractC6405j.m14277e(string, "getString(...)");
        StyleSet styleSet = new StyleSet(string);
        String string2 = drawingActivity.getResources().getString(R.string.illustration);
        AbstractC6405j.m14277e(string2, "getString(...)");
        StyleSet styleSet2 = new StyleSet(string2);
        String string3 = drawingActivity.getResources().getString(R.string.pencil_drawing);
        AbstractC6405j.m14277e(string3, "getString(...)");
        StyleSet styleSet3 = new StyleSet(string3);
        String string4 = drawingActivity.getResources().getString(R.string.pop_art);
        AbstractC6405j.m14277e(string4, "getString(...)");
        StyleSet styleSet4 = new StyleSet(string4);
        String string5 = drawingActivity.getResources().getString(R.string.spinner_item_style_three_d_cartoon);
        AbstractC6405j.m14277e(string5, "getString(...)");
        this.f9310a = AbstractC7333p.m15780j(styleSet, styleSet2, styleSet3, styleSet4, new StyleSet(string5));
        this.f9311b = AbstractC7333p.m15780j("watercolor", "illustration", "pencil_drawing", "pop_art", "3D_cartoon");
        this.f9312c = AbstractC7333p.m15780j("watercolor", "3D_cartoon", "pencil_drawing", "animation", "realistic");
    }
}
