package com.samsung.android.app.sdk.deepsky.textextraction.selectionui.renderer;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import com.samsung.android.app.sdk.deepsky.textextraction.R$color;
import com.samsung.android.app.sdk.deepsky.textextraction.entity.EntityType;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.data.SelectableCharacter;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.data.SelectableEntity;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.util.TextExtractionState;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\b\"\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/renderer/EntityRenderer;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "isEntityAreaVisible", "", "()Z", "setEntityAreaVisible", "(Z)V", "underlinePaint", "Landroid/graphics/Paint;", "drawEntities", "", "canvas", "Landroid/graphics/Canvas;", "textExtractionState", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/util/TextExtractionState;", "selectableEntities", "", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/data/SelectableEntity;", "Companion", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class EntityRenderer {
    private static final List<EntityType> ENTITY_TYPE_ALLOWLIST = AbstractC7333p.m15780j(EntityType.PHONE, EntityType.EMAIL, EntityType.URL, EntityType.UNIT, EntityType.ADDRESS);
    private final Context context;
    private boolean isEntityAreaVisible;
    private final Paint underlinePaint;

    public EntityRenderer(Context context) {
        AbstractC6405j.m14278f(context, "context");
        this.context = context;
        this.isEntityAreaVisible = true;
        Paint paint = new Paint();
        paint.setFlags(1);
        paint.setColor(context.getColor(R$color.textextraction_entity_area_color));
        paint.setStyle(Paint.Style.FILL);
        this.underlinePaint = paint;
    }

    public final void drawEntities(Canvas canvas, TextExtractionState textExtractionState, List<SelectableEntity> selectableEntities) {
        AbstractC6405j.m14278f(canvas, "canvas");
        AbstractC6405j.m14278f(textExtractionState, "textExtractionState");
        AbstractC6405j.m14278f(selectableEntities, "selectableEntities");
        if (this.isEntityAreaVisible && textExtractionState == TextExtractionState.START_BY_BUTTON) {
            HashSet hashSet = new HashSet();
            ArrayList arrayList = new ArrayList();
            for (Object obj : selectableEntities) {
                if (hashSet.add(((SelectableEntity) obj).getData())) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : arrayList) {
                if (ENTITY_TYPE_ALLOWLIST.contains(((SelectableEntity) obj2).getType())) {
                    arrayList2.add(obj2);
                }
            }
            ArrayList arrayList3 = new ArrayList(AbstractC7333p.m15774d(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                List<SelectableCharacter> selectableCharacters = ((SelectableEntity) it.next()).getSelectableCharacters();
                ArrayList arrayList4 = new ArrayList(AbstractC7333p.m15774d(selectableCharacters, 10));
                Iterator<T> it2 = selectableCharacters.iterator();
                while (it2.hasNext()) {
                    arrayList4.add(((SelectableCharacter) it2.next()).getPath());
                }
                arrayList3.add(arrayList4);
            }
            Iterator it3 = AbstractC7333p.m15776f(arrayList3).iterator();
            while (it3.hasNext()) {
                canvas.drawPath((Path) it3.next(), this.underlinePaint);
            }
        }
    }

    /* JADX INFO: renamed from: isEntityAreaVisible, reason: from getter */
    public final boolean getIsEntityAreaVisible() {
        return this.isEntityAreaVisible;
    }

    public final void setEntityAreaVisible(boolean z9) {
        this.isEntityAreaVisible = z9;
    }
}
