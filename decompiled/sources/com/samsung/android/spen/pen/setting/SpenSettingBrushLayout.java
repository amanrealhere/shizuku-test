package com.samsung.android.spen.pen.setting;

import android.content.Context;
import android.graphics.Rect;
import android.widget.RelativeLayout;
import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import com.samsung.android.scs.p069ai.sdkcommon.image.ImageConst;
import com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.WiggleAnimationConfig;
import com.samsung.android.spen.SpenLoader;
import com.samsung.android.spen.pen.SpenSettingPenInfo;
import com.samsung.android.spen.pen.setting.colorpalette.SpenColorLayout;
import com.samsung.android.spen.pen.setting.colorpalette.SpenHSVColor;
import com.samsung.android.spen.pen.setting.drawing.SpenBrushPenLayoutInterface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001:\u0002!\"B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fJ\u0006\u0010 \u001a\u00020\u001dR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000f\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0013\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0017\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001a\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0019¨\u0006#"}, m14256d2 = {"Lcom/samsung/android/spen/pen/setting/SpenSettingBrushLayout;", "Landroid/widget/RelativeLayout;", "context", "Landroid/content/Context;", "childInfo", "Lcom/samsung/android/spen/pen/setting/SpenBrushLayoutInfo;", "paletteList", "", "", "recentList", "Lcom/samsung/android/spen/pen/setting/colorpalette/SpenHSVColor;", "<init>", "(Landroid/content/Context;Lcom/samsung/android/spen/pen/setting/SpenBrushLayoutInfo;Ljava/util/List;Ljava/util/List;)V", "coreImpl", "Lcom/samsung/android/spen/pen/setting/ICoreSpenSettingBrushLayout;", "penView", "Lcom/samsung/android/spen/pen/setting/drawing/SpenBrushPenLayoutInterface;", "getPenView", "()Lcom/samsung/android/spen/pen/setting/drawing/SpenBrushPenLayoutInterface;", "colorView", "Lcom/samsung/android/spen/pen/setting/colorpalette/SpenColorLayout;", "getColorView", "()Lcom/samsung/android/spen/pen/setting/colorpalette/SpenColorLayout;", "penAlign", "getPenAlign", "()I", "colorAlign", "getColorAlign", "setChildLayoutChangedListener", "", "listener", "Lcom/samsung/android/spen/pen/setting/SpenSettingBrushLayout$ChildLayoutChangedListener;", ExtensionConst.VALUE_SCS_OP_CLOSE, "ChildLayoutChangedListener", "CoreBrushPenLayout", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public class SpenSettingBrushLayout extends RelativeLayout {
    private final ICoreSpenSettingBrushLayout coreImpl;

    @Metadata(m14255d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&¨\u0006\u000b"}, m14256d2 = {"Lcom/samsung/android/spen/pen/setting/SpenSettingBrushLayout$ChildLayoutChangedListener;", "", "onPenRectChanged", "", ImageConst.KEY_RECT, "Landroid/graphics/Rect;", "onColorRectSizeChanged", "onPenAlignChanged", "align", "", "onColorAlignChanged", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public interface ChildLayoutChangedListener {
        void onColorAlignChanged(int align);

        void onColorRectSizeChanged(Rect rect);

        void onPenAlignChanged(int align);

        void onPenRectChanged(Rect rect);
    }

    @Metadata(m14255d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u00020\u00072\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u0016J\u001a\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0010H\u0016J\b\u0010\u0012\u001a\u00020\u0010H\u0016J\b\u0010\u0013\u001a\u00020\u0007H\u0016J\u0012\u0010\u0014\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, m14256d2 = {"Lcom/samsung/android/spen/pen/setting/SpenSettingBrushLayout$CoreBrushPenLayout;", "Lcom/samsung/android/spen/pen/setting/drawing/SpenBrushPenLayoutInterface;", "coreImpl", "Lcom/samsung/android/spen/pen/setting/ICoreSpenBrushPenLayout;", "<init>", "(Lcom/samsung/android/spen/pen/setting/ICoreSpenBrushPenLayout;)V", "setPenInfoList", "", "penInfoList", "", "Lcom/samsung/android/spen/pen/SpenSettingPenInfo;", "setPenInfo", "", "penName", "", WiggleAnimationConfig.KEY_COLORINT, "", "getSelectedPenPosition", "getPenCount", ExtensionConst.VALUE_SCS_OP_CLOSE, "setActionListener", "listener", "Lcom/samsung/android/spen/pen/setting/drawing/SpenBrushPenLayoutInterface$OnActionListener;", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class CoreBrushPenLayout implements SpenBrushPenLayoutInterface {
        private final ICoreSpenBrushPenLayout coreImpl;

        public CoreBrushPenLayout(ICoreSpenBrushPenLayout coreImpl) {
            AbstractC6405j.m14278f(coreImpl, "coreImpl");
            this.coreImpl = coreImpl;
        }

        @Override // com.samsung.android.spen.pen.setting.drawing.SpenBrushPenLayoutInterface
        public void close() {
            this.coreImpl.close();
        }

        @Override // com.samsung.android.spen.pen.setting.drawing.SpenBrushPenLayoutInterface
        public int getPenCount() {
            return this.coreImpl.getPenCount();
        }

        @Override // com.samsung.android.spen.pen.setting.drawing.SpenBrushPenLayoutInterface
        public int getSelectedPenPosition() {
            return this.coreImpl.getSelectedPenPosition();
        }

        @Override // com.samsung.android.spen.pen.setting.drawing.SpenBrushPenLayoutInterface
        public void setActionListener(SpenBrushPenLayoutInterface.OnActionListener listener) {
            this.coreImpl.setActionListener(listener);
        }

        @Override // com.samsung.android.spen.pen.setting.drawing.SpenBrushPenLayoutInterface
        public boolean setPenInfo(String penName, int color) {
            return this.coreImpl.setPenInfo(penName, color);
        }

        @Override // com.samsung.android.spen.pen.setting.drawing.SpenBrushPenLayoutInterface
        public void setPenInfoList(List<SpenSettingPenInfo> penInfoList) {
            ArrayList arrayListM15766x0;
            ICoreSpenBrushPenLayout iCoreSpenBrushPenLayout = this.coreImpl;
            if (penInfoList != null) {
                ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(penInfoList, 10));
                Iterator<T> it = penInfoList.iterator();
                while (it.hasNext()) {
                    arrayList.add(((SpenSettingPenInfo) it.next()).ensureCoreImpl$SPenApi_release());
                }
                arrayListM15766x0 = AbstractC7332o.m15766x0(arrayList);
            } else {
                arrayListM15766x0 = null;
            }
            iCoreSpenBrushPenLayout.setPenInfoList(arrayListM15766x0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpenSettingBrushLayout(Context context, SpenBrushLayoutInfo childInfo, List<Integer> paletteList, List<SpenHSVColor> recentList) {
        super(context);
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(childInfo, "childInfo");
        AbstractC6405j.m14278f(paletteList, "paletteList");
        AbstractC6405j.m14278f(recentList, "recentList");
        ICoreSpenSettingBrushLayout iCoreSpenSettingBrushLayoutCreateSpenSettingBrushLayout = SpenLoader.INSTANCE.createSpenSettingBrushLayout(context, childInfo, paletteList, recentList);
        if (iCoreSpenSettingBrushLayoutCreateSpenSettingBrushLayout == null) {
            throw new IllegalStateException("SpenSettingBrushLayout core is not available");
        }
        this.coreImpl = iCoreSpenSettingBrushLayoutCreateSpenSettingBrushLayout;
        addView(iCoreSpenSettingBrushLayoutCreateSpenSettingBrushLayout.getView(), new RelativeLayout.LayoutParams(-1, -1));
    }

    public final void close() {
        this.coreImpl.close();
    }

    public final int getColorAlign() {
        return this.coreImpl.getColorAlign();
    }

    public final SpenColorLayout getColorView() {
        Context context = getContext();
        AbstractC6405j.m14277e(context, "getContext(...)");
        return new SpenColorLayout(context, this.coreImpl.getColorView());
    }

    public final int getPenAlign() {
        return this.coreImpl.getPenAlign();
    }

    public final SpenBrushPenLayoutInterface getPenView() {
        return new CoreBrushPenLayout(this.coreImpl.getPenView());
    }

    public final void setChildLayoutChangedListener(ChildLayoutChangedListener listener) {
        this.coreImpl.setChildLayoutChangedListener(listener);
    }
}
