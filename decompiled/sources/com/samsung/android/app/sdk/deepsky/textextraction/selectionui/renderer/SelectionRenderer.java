package com.samsung.android.app.sdk.deepsky.textextraction.selectionui.renderer;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import com.samsung.android.app.sdk.deepsky.textextraction.R$color;
import com.samsung.android.app.sdk.deepsky.textextraction.logger.LibLogger;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.data.SelectableBarcode;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.data.SelectableCharacter;
import com.samsung.android.scs.p069ai.sdkcommon.image.ImageConst;
import com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.WiggleAnimationConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p200hv.C5477f;
import p522w9.AbstractC11346v1;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ@\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u00102\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u0017J\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0010H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/renderer/SelectionRenderer;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "selectionPaint", "Landroid/graphics/Paint;", "setColor", "", WiggleAnimationConfig.KEY_COLORINT, "", "drawSelection", "canvas", "Landroid/graphics/Canvas;", "selectedCharacters", "", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/data/SelectableCharacter;", "selectedBarcodes", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/data/SelectableBarcode;", ImageConst.KEY_BOUNDARY, "Landroid/graphics/Rect;", "radius", "", "unionPaths", "Landroid/graphics/Path;", "paths", "Companion", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class SelectionRenderer {
    private final Context context;
    private final Paint selectionPaint;

    public SelectionRenderer(Context context) {
        AbstractC6405j.m14278f(context, "context");
        this.context = context;
        Paint paint = new Paint();
        paint.setFlags(1);
        paint.setColor(context.getColor(R$color.textextraction_selection_area_color));
        paint.setStyle(Paint.Style.FILL);
        this.selectionPaint = paint;
    }

    private final Path unionPaths(List<? extends Path> paths) {
        if (paths.size() == 1) {
            Path path = new Path();
            if (path.op(path, paths.get(0), Path.Op.UNION)) {
                return path;
            }
            return null;
        }
        while (paths.size() > 1) {
            ArrayList arrayList = new ArrayList((paths.size() + 1) / 2);
            C5477f c5477fM20599f = AbstractC11346v1.m20599f(AbstractC11346v1.m20600g(0, paths.size() - 1), 2);
            int i11 = c5477fM20599f.f25222a;
            int i12 = c5477fM20599f.f25223b;
            int i13 = c5477fM20599f.f25224c;
            if ((i13 > 0 && i11 <= i12) || (i13 < 0 && i12 <= i11)) {
                while (true) {
                    Path path2 = new Path();
                    if (!path2.op(paths.get(i11), paths.get(i11 + 1), Path.Op.UNION)) {
                        return null;
                    }
                    arrayList.add(path2);
                    if (i11 == i12) {
                        break;
                    }
                    i11 += i13;
                }
            }
            if (paths.size() % 2 == 1) {
                arrayList.add(AbstractC7332o.m15729Q(paths));
            }
            paths = arrayList;
        }
        return (Path) paths.get(0);
    }

    public final void drawSelection(Canvas canvas, List<SelectableCharacter> selectedCharacters, List<SelectableBarcode> selectedBarcodes, Rect boundary, float radius) {
        AbstractC6405j.m14278f(canvas, "canvas");
        AbstractC6405j.m14278f(selectedCharacters, "selectedCharacters");
        AbstractC6405j.m14278f(selectedBarcodes, "selectedBarcodes");
        if (!selectedCharacters.isEmpty()) {
            ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(selectedCharacters, 10));
            Iterator<T> it = selectedCharacters.iterator();
            while (it.hasNext()) {
                arrayList.add(((SelectableCharacter) it.next()).getPath());
            }
            Path pathUnionPaths = unionPaths(arrayList);
            if (pathUnionPaths == null) {
                pathUnionPaths = new Path();
                LibLogger.m5345w("SelectionRenderer", "drawSelection: pairwise union failed, fall back to sequential union");
                Iterator<SelectableCharacter> it2 = selectedCharacters.iterator();
                while (it2.hasNext()) {
                    pathUnionPaths.op(pathUnionPaths, it2.next().getPath(), Path.Op.UNION);
                }
            }
            if (boundary != null) {
                Path path = new Path();
                path.addRoundRect(new RectF(boundary), radius, radius, Path.Direction.CW);
                Path path2 = new Path();
                path2.op(pathUnionPaths, path, Path.Op.INTERSECT);
                pathUnionPaths = path2;
            }
            canvas.drawPath(pathUnionPaths, this.selectionPaint);
        }
        Iterator<SelectableBarcode> it3 = selectedBarcodes.iterator();
        while (it3.hasNext()) {
            canvas.drawPath(it3.next().getPath(), this.selectionPaint);
        }
    }

    public final void setColor(int color) {
        this.selectionPaint.setColor(color);
    }
}
