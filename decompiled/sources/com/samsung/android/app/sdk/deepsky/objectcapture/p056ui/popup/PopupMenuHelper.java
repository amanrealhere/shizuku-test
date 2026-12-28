package com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.popup;

import af.ViewOnClickListenerC0248f;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.app.sdk.deepsky.objectcapture.logger.LibLogger;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.ObjectCapturePopup;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.ToolbarActionListener;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.ToolbarMenuItem;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0014\b\u0000\u0018\u0000 (2\u00020\u0001:\u0001(B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u000eJ\u001e\u0010\u0019\u001a\u00020\u00172\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0010J\u0010\u0010\u001d\u001a\u00020\u00172\b\u0010\u001e\u001a\u0004\u0018\u00010\u0010J\u0016\u0010\u001f\u001a\u00020\u00172\u0006\u0010 \u001a\u00020!2\u0006\u0010\u0018\u001a\u00020\u000eJ\u0010\u0010\"\u001a\u00020\u00172\b\u0010#\u001a\u0004\u0018\u00010\nJ\u0014\u0010$\u001a\u00020\u00172\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\b0\u001bJ\u0014\u0010&\u001a\u00020'2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0015¨\u0006)"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/popup/PopupMenuHelper;", "", "popup", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/ObjectCapturePopup;", "<init>", "(Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/ObjectCapturePopup;)V", "toolbarMenuItems", "", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/ToolbarMenuItem;", "toolbarActionListener", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/ToolbarActionListener;", "menuItemsMap", "", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/popup/MenuItemDao;", "Landroid/view/MenuItem;", "onMenuItemClickListener", "Landroid/view/MenuItem$OnMenuItemClickListener;", "menuItemButtonOnClickListener", "Landroid/view/View$OnClickListener;", "accessibilityDelegate", "com/samsung/android/app/sdk/deepsky/objectcapture/ui/popup/PopupMenuHelper$accessibilityDelegate$1", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/popup/PopupMenuHelper$accessibilityDelegate$1;", "onMenuItemClick", "", "menuItem", "updateMenuItems", "menuItems", "", "menuItemClickListener", "setOnMenuItemClickListener", "clickListener", "setButtonTagAndClickListener", "menuItemButton", "Landroid/view/View;", "setToolbarActionListener", "listener", "setToolbarMenuItem", "list", "isLayoutRequired", "", "Companion", "deepsky-sdk-objectcapture-9.5.9_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class PopupMenuHelper {
    private static final String TAG = "PopupMenuHelper";
    private final PopupMenuHelper$accessibilityDelegate$1 accessibilityDelegate;
    private final View.OnClickListener menuItemButtonOnClickListener;
    private final Map<MenuItemDao, MenuItem> menuItemsMap;
    private MenuItem.OnMenuItemClickListener onMenuItemClickListener;
    private final ObjectCapturePopup popup;
    private ToolbarActionListener toolbarActionListener;
    private final List<ToolbarMenuItem> toolbarMenuItems;

    /* JADX WARN: Type inference failed for: r2v4, types: [com.samsung.android.app.sdk.deepsky.objectcapture.ui.popup.PopupMenuHelper$accessibilityDelegate$1] */
    public PopupMenuHelper(ObjectCapturePopup popup) {
        AbstractC6405j.m14278f(popup, "popup");
        this.popup = popup;
        this.toolbarMenuItems = new ArrayList();
        this.menuItemsMap = new LinkedHashMap();
        this.menuItemButtonOnClickListener = new ViewOnClickListenerC0248f(5, this);
        this.accessibilityDelegate = new View.AccessibilityDelegate() { // from class: com.samsung.android.app.sdk.deepsky.objectcapture.ui.popup.PopupMenuHelper$accessibilityDelegate$1
            @Override // android.view.View.AccessibilityDelegate
            public boolean performAccessibilityAction(View host, int action, Bundle args) {
                AbstractC6405j.m14278f(host, "host");
                if (action == 16) {
                    return false;
                }
                return super.performAccessibilityAction(host, action, args);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void menuItemButtonOnClickListener$lambda$0(PopupMenuHelper popupMenuHelper, View v5) {
        MenuItem menuItem;
        AbstractC6405j.m14278f(v5, "v");
        if (popupMenuHelper.onMenuItemClickListener != null && !popupMenuHelper.popup.getIsDiscardTouch()) {
            Object tag = v5.getTag();
            MenuItemDao menuItemDao = tag instanceof MenuItemDao ? (MenuItemDao) tag : null;
            if (menuItemDao == null || (menuItem = popupMenuHelper.menuItemsMap.get(menuItemDao)) == null) {
                return;
            }
            popupMenuHelper.onMenuItemClick(menuItem);
            return;
        }
        LibLogger.m5253w(TAG, "menu item click skipped: " + popupMenuHelper.onMenuItemClickListener + ArcCommonLog.TAG_COMMA + popupMenuHelper.popup.getIsDiscardTouch());
    }

    public final boolean isLayoutRequired(List<? extends MenuItem> menuItems) {
        AbstractC6405j.m14278f(menuItems, "menuItems");
        return !MenuItemDao.INSTANCE.collectionEquals(menuItems, this.menuItemsMap.values());
    }

    public final void onMenuItemClick(MenuItem menuItem) {
        AbstractC6405j.m14278f(menuItem, "menuItem");
        List<ToolbarMenuItem> list = this.toolbarMenuItems;
        if (list == null || !list.isEmpty()) {
            for (ToolbarMenuItem toolbarMenuItem : list) {
                if (toolbarMenuItem.getId() == menuItem.getItemId() && toolbarMenuItem.getUseDefaultOption()) {
                    LibLogger.m5249d(TAG, "onMenuItemClick click : " + menuItem.getItemId() + ", listeners = " + this.toolbarActionListener + ArcCommonLog.TAG_COMMA + this.onMenuItemClickListener);
                    switch (menuItem.getItemId()) {
                        case 0:
                            ToolbarActionListener toolbarActionListener = this.toolbarActionListener;
                            if (toolbarActionListener != null) {
                                toolbarActionListener.copy();
                            }
                            break;
                        case 1:
                            ToolbarActionListener toolbarActionListener2 = this.toolbarActionListener;
                            if (toolbarActionListener2 != null) {
                                toolbarActionListener2.share();
                            }
                            break;
                        case 2:
                            ToolbarActionListener toolbarActionListener3 = this.toolbarActionListener;
                            if (toolbarActionListener3 != null) {
                                toolbarActionListener3.saveAsImage();
                            }
                            break;
                        case 3:
                            ToolbarActionListener toolbarActionListener4 = this.toolbarActionListener;
                            if (toolbarActionListener4 != null) {
                                toolbarActionListener4.saveAsSticker();
                            }
                            break;
                        case 4:
                            ToolbarActionListener toolbarActionListener5 = this.toolbarActionListener;
                            if (toolbarActionListener5 != null) {
                                toolbarActionListener5.edit();
                            }
                            break;
                        case 5:
                            ToolbarActionListener toolbarActionListener6 = this.toolbarActionListener;
                            if (toolbarActionListener6 != null) {
                                toolbarActionListener6.selectAll();
                            }
                            break;
                        case 6:
                            ToolbarActionListener toolbarActionListener7 = this.toolbarActionListener;
                            if (toolbarActionListener7 != null) {
                                toolbarActionListener7.saveAsGif();
                            }
                            break;
                    }
                    MenuItem.OnMenuItemClickListener onMenuItemClickListener = this.onMenuItemClickListener;
                    if (onMenuItemClickListener != null) {
                        onMenuItemClickListener.onMenuItemClick(menuItem);
                        return;
                    }
                    return;
                }
            }
        }
        LibLogger.m5253w(TAG, "Not useDefaultOption: onMenuItemClick return");
        MenuItem.OnMenuItemClickListener onMenuItemClickListener2 = this.onMenuItemClickListener;
        if (onMenuItemClickListener2 != null) {
            onMenuItemClickListener2.onMenuItemClick(menuItem);
        }
    }

    public final void setButtonTagAndClickListener(View menuItemButton, MenuItem menuItem) {
        AbstractC6405j.m14278f(menuItemButton, "menuItemButton");
        AbstractC6405j.m14278f(menuItem, "menuItem");
        menuItemButton.setTag(MenuItemDao.INSTANCE.m5281of(menuItem));
        menuItemButton.setAccessibilityDelegate(this.accessibilityDelegate);
        menuItemButton.setOnClickListener(this.menuItemButtonOnClickListener);
    }

    public final void setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener clickListener) {
        this.onMenuItemClickListener = clickListener;
    }

    public final void setToolbarActionListener(ToolbarActionListener listener) {
        this.toolbarActionListener = listener;
    }

    public final void setToolbarMenuItem(List<ToolbarMenuItem> list) {
        AbstractC6405j.m14278f(list, "list");
        this.toolbarMenuItems.clear();
        this.toolbarMenuItems.addAll(list);
    }

    public final void updateMenuItems(List<? extends MenuItem> menuItems, MenuItem.OnMenuItemClickListener menuItemClickListener) {
        AbstractC6405j.m14278f(menuItems, "menuItems");
        this.menuItemsMap.clear();
        for (MenuItem menuItem : menuItems) {
            this.menuItemsMap.put(MenuItemDao.INSTANCE.m5281of(menuItem), menuItem);
        }
        this.onMenuItemClickListener = menuItemClickListener;
    }
}
