package com.samsung.android.app.sdk.deepsky.textextraction.capsule.viewtable;

import android.content.res.Resources;
import com.samsung.android.app.sdk.deepsky.textextraction.R$dimen;
import com.samsung.android.app.sdk.deepsky.textextraction.R$fraction;
import com.samsung.android.app.sdk.deepsky.textextraction.R$integer;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p104dv.AbstractC4040a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b*\b\u0000\u0018\u0000 42\u00020\u0001:\u00014B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0010\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0012\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u000b¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000b¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000b¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010\u001e\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u001e\u0010\u0013R\u0014\u0010\u001f\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0017\u0010!\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b!\u0010 \u001a\u0004\b\"\u0010#R\u0017\u0010$\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b$\u0010 \u001a\u0004\b%\u0010#R\u0017\u0010&\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b&\u0010 \u001a\u0004\b'\u0010#R\u0014\u0010(\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010 R\u0014\u0010)\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010 R\u0017\u0010*\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0014\u0010.\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010 R\u0014\u0010/\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010 R\u0014\u00100\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010 R\u0014\u00101\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010 R\u0014\u00102\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010 R\u0014\u00103\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010 ¨\u00065"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/viewtable/TableAreaSpec;", "", "Landroid/content/res/Resources;", "resources", "<init>", "(Landroid/content/res/Resources;)V", "", "isPortrait", "", "minWidthRatio", "(Z)F", "", "screenWidthDp", "sideMarginPx", "(IZ)F", "iconSizePx", "tableStartPaddingPx", "(IZF)F", "coversStatusBar", "(IZ)Z", "screenHeightPx", "buttonAreaHeightPx", "bottomBarHeightPx", "bottomDefaultHeightPx", "(III)I", "screenWidthPx", "sideMinWidthPx", "(I)I", "sideMaxWidthPx", "(II)I", "hasFixedAreaWidth", "density", "F", "defaultSideMarginPx", "getDefaultSideMarginPx", "()F", "fixedAreaWidthPx", "getFixedAreaWidthPx", "landscapePanelWidthPx", "getLandscapePanelWidthPx", "portraitMinWidthRatio", "landscapeMinWidthRatio", "maxFitColumns", "I", "getMaxFitColumns", "()I", "percentMarginMinWidthPx", "fixedAreaMinWidthPx", "sideMarginRatio", "sideMinWidthRatio", "sideMaxWidthRatio", "bottomDefaultHeightRatio", "Companion", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class TableAreaSpec {
    private final float bottomDefaultHeightRatio;
    private final float defaultSideMarginPx;
    private final float density;
    private final float fixedAreaMinWidthPx;
    private final float fixedAreaWidthPx;
    private final float landscapeMinWidthRatio;
    private final float landscapePanelWidthPx;
    private final int maxFitColumns;
    private final float percentMarginMinWidthPx;
    private final float portraitMinWidthRatio;
    private final float sideMarginRatio;
    private final float sideMaxWidthRatio;
    private final float sideMinWidthRatio;

    public TableAreaSpec(Resources resources) {
        AbstractC6405j.m14278f(resources, "resources");
        this.density = resources.getDisplayMetrics().density;
        this.defaultSideMarginPx = resources.getDimension(R$dimen.view_table_side_margin);
        this.fixedAreaWidthPx = resources.getDimension(R$dimen.view_table_fixed_area_width);
        this.landscapePanelWidthPx = resources.getDimension(R$dimen.view_table_landscape_panel_width);
        this.portraitMinWidthRatio = resources.getFraction(R$fraction.view_table_min_column_width_ratio, 1, 1);
        this.landscapeMinWidthRatio = resources.getFraction(R$fraction.view_table_landscape_min_column_width_ratio, 1, 1);
        this.maxFitColumns = resources.getInteger(R$integer.view_table_max_fit_columns);
        this.percentMarginMinWidthPx = resources.getDimension(R$dimen.view_table_percent_margin_min_screen_width);
        this.fixedAreaMinWidthPx = resources.getDimension(R$dimen.view_table_fixed_area_min_screen_width);
        this.sideMarginRatio = resources.getFraction(R$fraction.view_table_side_margin_ratio, 1, 1);
        this.sideMinWidthRatio = resources.getFraction(R$fraction.view_table_side_min_width_ratio, 1, 1);
        this.sideMaxWidthRatio = resources.getFraction(R$fraction.view_table_side_max_width_ratio, 1, 1);
        this.bottomDefaultHeightRatio = resources.getFraction(R$fraction.view_table_bottom_default_height_ratio, 1, 1);
    }

    public final int bottomDefaultHeightPx(int screenHeightPx, int buttonAreaHeightPx, int bottomBarHeightPx) {
        return AbstractC4040a.m11465b(screenHeightPx * this.bottomDefaultHeightRatio) + buttonAreaHeightPx + bottomBarHeightPx;
    }

    public final boolean coversStatusBar(int screenWidthDp, boolean isPortrait) {
        return !isPortrait && ((float) screenWidthDp) * this.density < this.fixedAreaMinWidthPx;
    }

    public final float getFixedAreaWidthPx() {
        return this.fixedAreaWidthPx;
    }

    public final float getLandscapePanelWidthPx() {
        return this.landscapePanelWidthPx;
    }

    public final int getMaxFitColumns() {
        return this.maxFitColumns;
    }

    public final boolean hasFixedAreaWidth(int screenWidthDp, boolean isPortrait) {
        return isPortrait && ((float) screenWidthDp) * this.density >= this.fixedAreaMinWidthPx;
    }

    public final float minWidthRatio(boolean isPortrait) {
        return isPortrait ? this.portraitMinWidthRatio : this.landscapeMinWidthRatio;
    }

    public final float sideMarginPx(int screenWidthDp, boolean isPortrait) {
        float f11 = screenWidthDp * this.density;
        return (!isPortrait || f11 < this.percentMarginMinWidthPx || f11 >= this.fixedAreaMinWidthPx) ? this.defaultSideMarginPx : f11 * this.sideMarginRatio;
    }

    public final int sideMaxWidthPx(int screenWidthDp, int screenWidthPx) {
        return ((float) screenWidthDp) * this.density >= this.fixedAreaMinWidthPx ? AbstractC4040a.m11465b(this.fixedAreaWidthPx) : AbstractC4040a.m11465b(screenWidthPx * this.sideMaxWidthRatio);
    }

    public final int sideMinWidthPx(int screenWidthPx) {
        return AbstractC4040a.m11465b(screenWidthPx * this.sideMinWidthRatio);
    }

    public final float tableStartPaddingPx(int screenWidthDp, boolean isPortrait, float iconSizePx) {
        float fSideMarginPx = sideMarginPx(screenWidthDp, isPortrait) - iconSizePx;
        return isPortrait ? fSideMarginPx : Math.max(fSideMarginPx, this.density * 25.0f);
    }
}
