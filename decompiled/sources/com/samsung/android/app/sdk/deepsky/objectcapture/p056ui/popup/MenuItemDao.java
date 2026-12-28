package com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.popup;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.MenuItem;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.settings.external.DynamicActionBar.DynamicActionBarProvider;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\t\b\u0080\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0012\u001a\u00020\u0003H\u0016J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\bHÆ\u0003J5\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\t\u0010\u001b\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/popup/MenuItemDao;", "", "itemId", "", "groupId", "title", "", "icon", "Landroid/graphics/drawable/Drawable;", "<init>", "(IILjava/lang/String;Landroid/graphics/drawable/Drawable;)V", "getItemId", "()I", "getGroupId", DynamicActionBarProvider.METHOD_GET_DATA, "()Ljava/lang/String;", "getIcon", "()Landroid/graphics/drawable/Drawable;", "hashCode", "equals", "", "o", "component1", "component2", "component3", "component4", "copy", "toString", "Companion", "deepsky-sdk-objectcapture-9.5.9_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final /* data */ class MenuItemDao {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final int groupId;
    private final Drawable icon;
    private final int itemId;
    private final String title;

    @Metadata(m14255d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u001e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J$\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u000bH\u0007¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/popup/MenuItemDao$Companion;", "", "<init>", "()V", "of", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/popup/MenuItemDao;", "menuItem", "Landroid/view/MenuItem;", "collectionEquals", "", "menuItems1", "", "menuItems2", "deepsky-sdk-objectcapture-9.5.9_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean collectionEquals(Collection<? extends MenuItem> menuItems1, Collection<? extends MenuItem> menuItems2) {
            AbstractC6405j.m14278f(menuItems1, "menuItems1");
            AbstractC6405j.m14278f(menuItems2, "menuItems2");
            if (menuItems1.size() != menuItems2.size()) {
                return false;
            }
            Iterator<? extends MenuItem> it = menuItems2.iterator();
            Iterator<? extends MenuItem> it2 = menuItems1.iterator();
            while (it2.hasNext()) {
                if (!m5281of(it2.next()).equals(m5281of(it.next()))) {
                    return false;
                }
            }
            return true;
        }

        /* JADX INFO: renamed from: of */
        public final MenuItemDao m5281of(MenuItem menuItem) {
            AbstractC6405j.m14278f(menuItem, "menuItem");
            int itemId = menuItem.getItemId();
            int groupId = menuItem.getGroupId();
            CharSequence title = menuItem.getTitle();
            return new MenuItemDao(itemId, groupId, title != null ? title.toString() : null, menuItem.getIcon());
        }

        private Companion() {
        }
    }

    public MenuItemDao(int i11, int i12, String str, Drawable drawable) {
        this.itemId = i11;
        this.groupId = i12;
        this.title = str;
        this.icon = drawable;
    }

    public static final boolean collectionEquals(Collection<? extends MenuItem> collection, Collection<? extends MenuItem> collection2) {
        return INSTANCE.collectionEquals(collection, collection2);
    }

    public static /* synthetic */ MenuItemDao copy$default(MenuItemDao menuItemDao, int i11, int i12, String str, Drawable drawable, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = menuItemDao.itemId;
        }
        if ((i13 & 2) != 0) {
            i12 = menuItemDao.groupId;
        }
        if ((i13 & 4) != 0) {
            str = menuItemDao.title;
        }
        if ((i13 & 8) != 0) {
            drawable = menuItemDao.icon;
        }
        return menuItemDao.copy(i11, i12, str, drawable);
    }

    /* JADX INFO: renamed from: of */
    public static final MenuItemDao m5280of(MenuItem menuItem) {
        return INSTANCE.m5281of(menuItem);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getItemId() {
        return this.itemId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getGroupId() {
        return this.groupId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Drawable getIcon() {
        return this.icon;
    }

    public final MenuItemDao copy(int itemId, int groupId, String title, Drawable icon) {
        return new MenuItemDao(itemId, groupId, title, icon);
    }

    public boolean equals(Object o6) {
        if (o6 == this) {
            return true;
        }
        if (!(o6 instanceof MenuItemDao)) {
            return false;
        }
        MenuItemDao menuItemDao = (MenuItemDao) o6;
        return this.itemId == menuItemDao.itemId && this.groupId == menuItemDao.groupId && TextUtils.equals(this.title, menuItemDao.title) && AbstractC6405j.m14274b(this.icon, menuItemDao.icon);
    }

    public final int getGroupId() {
        return this.groupId;
    }

    public final Drawable getIcon() {
        return this.icon;
    }

    public final int getItemId() {
        return this.itemId;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.itemId), Integer.valueOf(this.groupId), this.title, this.icon);
    }

    public String toString() {
        int i11 = this.itemId;
        int i12 = this.groupId;
        String str = this.title;
        Drawable drawable = this.icon;
        StringBuilder sbM8502s = AbstractC2834b.m8502s("MenuItemDao(itemId=", ", groupId=", ", title=", i11, i12);
        sbM8502s.append(str);
        sbM8502s.append(", icon=");
        sbM8502s.append(drawable);
        sbM8502s.append(")");
        return sbM8502s.toString();
    }
}
