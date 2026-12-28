package com.samsung.android.app.sdk.deepsky.objectcapture.p056ui;

import android.R;
import android.content.Context;
import android.graphics.Rect;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.Window;
import com.samsung.android.app.sdk.deepsky.objectcapture.C2139R;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.capsule.GenerateStickersCapsule;
import com.samsung.android.scs.p069ai.sdkcommon.image.ImageConst;
import com.samsung.android.sdk.globalpostprocmgr.parameter.IParameterKey;
import com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.WiggleAnimationConfig;
import com.samsung.android.settings.external.ExternalSettingsProvider;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p021ay.C0901l;
import p464u.MenuC9947k;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0011\b\u0000\u0018\u0000 82\u00020\u0001:\u00018B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u000fJ\u0010\u0010\u001f\u001a\u00020\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u0019J\u000e\u0010!\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020\u000bJ\u0010\u0010#\u001a\u00020\u001d2\b\u0010$\u001a\u0004\u0018\u00010%J\u000e\u0010\u0010\u001a\u00020\u001d2\u0006\u0010\u0010\u001a\u00020\u0011J\u0014\u0010&\u001a\u00020\u001d2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00140(J\u0010\u0010)\u001a\u00020\u001d2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017J\u000e\u0010*\u001a\u00020\u00002\u0006\u0010+\u001a\u00020\rJ\u000e\u0010,\u001a\u00020\u00002\u0006\u0010-\u001a\u00020\u000fJ\u0006\u0010.\u001a\u00020\u001dJ\u0006\u0010/\u001a\u00020\u0000J\u000e\u00100\u001a\u00020\u001d2\u0006\u00101\u001a\u00020\u0011J\u0006\u00102\u001a\u00020\u001dJ\u0006\u00103\u001a\u00020\u001dJ\b\u00104\u001a\u00020\u001dH\u0002J\b\u00105\u001a\u00020\u001dH\u0003J\b\u00106\u001a\u00020\u001dH\u0002J\b\u00107\u001a\u00020\u001dH\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u00140\u0013j\b\u0012\u0004\u0012\u00020\u0014`\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00069"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/ObjectCaptureToolbar;", "", "window", "Landroid/view/Window;", "<init>", "(Landroid/view/Window;)V", "context", "Landroid/content/Context;", "popup", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/ObjectCapturePopup;", "customMenu", "Landroid/view/Menu;", "contentRect", "Landroid/graphics/Rect;", IParameterKey.SRC_ORIENT, "", "useDefaultMenu", "", "toolbarMenuItemList", "Ljava/util/ArrayList;", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/ToolbarMenuItem;", "Lkotlin/collections/ArrayList;", "menuItemClickListener", "Landroid/view/MenuItem$OnMenuItemClickListener;", "generateStickersCapsule", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/capsule/GenerateStickersCapsule;", "orientationChangeHandler", "Landroid/view/View$OnLayoutChangeListener;", "setMenuTitleColor", "", WiggleAnimationConfig.KEY_COLORINT, "setGenerateStickersCapsule", "capsule", "addMenu", ExternalSettingsProvider.EXTRA_MENU, "setToolbarActionListener", "listener", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/ToolbarActionListener;", "setToolbarMenuList", "list", "", "setOnMenuItemClickListener", "setContentRect", ImageConst.KEY_RECT, "setSuggestedWidth", "suggestedWidth", "show", "updateLayout", "updateFlexMode", "isFlexMode", "dismiss", "hide", "clearOnMenuItemClickListener", "doShow", "registerOrientationHandler", "unregisterOrientationHandler", "Companion", "deepsky-sdk-objectcapture-9.5.9_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class ObjectCaptureToolbar {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String TAG = "ObjectCaptureToolbar";
    private final Rect contentRect;
    private final Context context;
    private Menu customMenu;
    private GenerateStickersCapsule generateStickersCapsule;
    private MenuItem.OnMenuItemClickListener menuItemClickListener;
    private int orientation;
    private final View.OnLayoutChangeListener orientationChangeHandler;
    private final ObjectCapturePopup popup;
    private final ArrayList<ToolbarMenuItem> toolbarMenuItemList;
    private boolean useDefaultMenu;
    private final Window window;

    @Metadata(m14255d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0002R\u0010\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/ObjectCaptureToolbar$Companion;", "", "<init>", "()V", "TAG", "", "getVisibleAndEnabledMenuItems", "", "Landroid/view/MenuItem;", ExternalSettingsProvider.EXTRA_MENU, "Landroid/view/Menu;", "deepsky-sdk-objectcapture-9.5.9_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final List<MenuItem> getVisibleAndEnabledMenuItems(Menu menu) {
            ArrayList arrayList = new ArrayList();
            for (int i11 = 0; menu != null && i11 < menu.size(); i11++) {
                MenuItem item = menu.getItem(i11);
                if (item.isVisible() && item.isEnabled()) {
                    SubMenu subMenu = item.getSubMenu();
                    if (subMenu != null) {
                        arrayList.addAll(getVisibleAndEnabledMenuItems(subMenu));
                    } else {
                        arrayList.add(item);
                    }
                }
            }
            return arrayList;
        }

        private Companion() {
        }
    }

    public ObjectCaptureToolbar(Window window) {
        AbstractC6405j.m14278f(window, "window");
        Context context = window.getContext();
        AbstractC6405j.m14277e(context, "getContext(...)");
        this.context = context;
        this.window = window;
        View decorView = window.getDecorView();
        AbstractC6405j.m14277e(decorView, "getDecorView(...)");
        this.popup = new ObjectCapturePopup(context, decorView);
        this.contentRect = new Rect();
        this.useDefaultMenu = true;
        this.toolbarMenuItemList = new ArrayList<>();
        this.orientationChangeHandler = new View.OnLayoutChangeListener() { // from class: com.samsung.android.app.sdk.deepsky.objectcapture.ui.ObjectCaptureToolbar$orientationChangeHandler$1
            private final Rect mNewRect = new Rect();
            private final Rect mOldRect = new Rect();

            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int newLeft, int newRight, int newTop, int newBottom, int oldLeft, int oldRight, int oldTop, int oldBottom) {
                AbstractC6405j.m14278f(view, "view");
                int i11 = this.this$0.context.getResources().getConfiguration().orientation;
                if (this.this$0.orientation != i11) {
                    this.this$0.popup.setMovingStarted(false);
                }
                this.this$0.orientation = i11;
                this.mNewRect.set(newLeft, newRight, newTop, newBottom);
                this.mOldRect.set(oldLeft, oldRight, oldTop, oldBottom);
                if (this.this$0.popup.getIsDismissed() || AbstractC6405j.m14274b(this.mNewRect, this.mOldRect)) {
                    return;
                }
                this.this$0.popup.setWidthChanged(true);
                this.this$0.updateLayout();
            }
        };
    }

    private final void clearOnMenuItemClickListener() {
        this.popup.setOnMenuItemClickListener(null);
        this.menuItemClickListener = null;
    }

    private final void doShow() {
        ArrayList arrayList = new ArrayList();
        MenuC9947k menuC9947k = new MenuC9947k(this.context);
        menuC9947k.f40743l = 2;
        if (this.useDefaultMenu) {
            arrayList.add(menuC9947k.m19224a(0, 0, 0, this.context.getString(R.string.copy)));
            arrayList.add(menuC9947k.m19224a(0, 1, 0, this.context.getString(C2139R.string.object_capture_popup_main_item_share)));
            arrayList.add(menuC9947k.m19224a(0, 2, 0, this.context.getString(C2139R.string.object_capture_popup_main_item_save_as_image)));
            arrayList.addAll(INSTANCE.getVisibleAndEnabledMenuItems(this.customMenu));
        } else {
            this.toolbarMenuItemList.forEach(new C2157e(0, arrayList, menuC9947k));
            this.popup.setToolbarMenuItem(this.toolbarMenuItemList);
        }
        this.popup.show(arrayList, this.menuItemClickListener, this.contentRect);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void doShow$lambda$2(List list, MenuC9947k menuC9947k, ToolbarMenuItem o6) {
        AbstractC6405j.m14278f(o6, "o");
        if (o6.isEnabled()) {
            list.add(menuC9947k.m19224a(0, o6.getId(), o6.getOrder(), o6.getTitle()));
        }
    }

    private final void registerOrientationHandler() {
        unregisterOrientationHandler();
        this.window.getDecorView().addOnLayoutChangeListener(this.orientationChangeHandler);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setGenerateStickersCapsule$lambda$1$lambda$0(GenerateStickersCapsule generateStickersCapsule, Rect rect, Rect rect2, boolean z9) {
        generateStickersCapsule.updatePosition(rect, rect2, z9);
        return Unit.f28134a;
    }

    private final void unregisterOrientationHandler() {
        this.window.getDecorView().removeOnLayoutChangeListener(this.orientationChangeHandler);
    }

    public final ObjectCaptureToolbar addMenu(Menu menu) {
        AbstractC6405j.m14278f(menu, "menu");
        this.customMenu = menu;
        return this;
    }

    public final void dismiss() {
        unregisterOrientationHandler();
        clearOnMenuItemClickListener();
        this.popup.setToolbarPositionListener(null);
        if (this.popup.isShowing()) {
            GenerateStickersCapsule generateStickersCapsule = this.generateStickersCapsule;
            if (generateStickersCapsule != null) {
                generateStickersCapsule.dismiss(150L);
            }
        } else {
            GenerateStickersCapsule generateStickersCapsule2 = this.generateStickersCapsule;
            if (generateStickersCapsule2 != null) {
                generateStickersCapsule2.dismissImmediately();
            }
        }
        this.generateStickersCapsule = null;
        this.popup.dismiss();
    }

    public final void hide() {
        this.popup.hide();
    }

    public final ObjectCaptureToolbar setContentRect(Rect rect) {
        AbstractC6405j.m14278f(rect, "rect");
        this.contentRect.set(rect);
        return this;
    }

    public final void setGenerateStickersCapsule(GenerateStickersCapsule capsule) {
        GenerateStickersCapsule generateStickersCapsule = this.generateStickersCapsule;
        if (generateStickersCapsule != null) {
            GenerateStickersCapsule.dismiss$default(generateStickersCapsule, 0L, 1, null);
        }
        this.generateStickersCapsule = capsule;
        this.popup.setToolbarPositionListener(capsule != null ? new C0901l(1, capsule) : null);
    }

    public final void setMenuTitleColor(int color) {
        this.popup.setMenuTitleColor(color);
    }

    public final void setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener menuItemClickListener) {
        this.menuItemClickListener = menuItemClickListener;
    }

    public final ObjectCaptureToolbar setSuggestedWidth(int suggestedWidth) {
        this.popup.setSuggestedWidth(suggestedWidth);
        return this;
    }

    public final void setToolbarActionListener(ToolbarActionListener listener) {
        this.popup.setToolbarActionListener(listener);
    }

    public final void setToolbarMenuList(List<ToolbarMenuItem> list) {
        AbstractC6405j.m14278f(list, "list");
        this.toolbarMenuItemList.clear();
        this.toolbarMenuItemList.addAll(list);
    }

    public final void show() {
        registerOrientationHandler();
        doShow();
    }

    public final void updateFlexMode(boolean isFlexMode) {
        this.popup.setFlexMode(isFlexMode);
    }

    public final ObjectCaptureToolbar updateLayout() {
        if (this.popup.isShowing()) {
            doShow();
        }
        return this;
    }

    public final void useDefaultMenu(boolean useDefaultMenu) {
        this.useDefaultMenu = useDefaultMenu;
    }
}
