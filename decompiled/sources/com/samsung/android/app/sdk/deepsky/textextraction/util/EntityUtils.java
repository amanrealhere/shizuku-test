package com.samsung.android.app.sdk.deepsky.textextraction.util;

import android.app.RemoteAction;
import android.os.Bundle;
import android.view.textclassifier.TextClassification;
import com.samsung.android.app.sdk.deepsky.textextraction.entity.EntityType;
import com.samsung.android.sdk.command.CommandContract;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import mu.AbstractC7332o;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0015¨\u0006\u0016"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/util/EntityUtils;", "", "<init>", "()V", "getEntityExtras", "Landroid/os/Bundle;", "classification", "Landroid/view/textclassifier/TextClassification;", CommandContract.KEY_ACTION, "Landroid/app/RemoteAction;", "getEntityStartIndex", "", "getEntityEndIndex", "getEntityText", "", "getEntityTypeId", "getEntityActionId", "getEntityIsPoiEntity", "", "isDateTimeEntity", "entityType", "Lcom/samsung/android/app/sdk/deepsky/textextraction/entity/EntityType;", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class EntityUtils {
    public static final EntityUtils INSTANCE = new EntityUtils();

    private EntityUtils() {
    }

    private final Bundle getEntityExtras(TextClassification classification, RemoteAction action) {
        Integer numM15708y;
        int[] intArray = classification.getExtras().getIntArray("entity-index");
        int iIntValue = (intArray == null || (numM15708y = AbstractC7329l.m15708y(classification.getActions().indexOf(action), intArray)) == null) ? 0 : numM15708y.intValue();
        ArrayList parcelableArrayList = classification.getExtras().getParcelableArrayList("entities");
        if (parcelableArrayList != null) {
            return (Bundle) AbstractC7332o.m15723K(iIntValue, parcelableArrayList);
        }
        return null;
    }

    public final String getEntityActionId(TextClassification classification, RemoteAction action) {
        String string;
        AbstractC6405j.m14278f(classification, "classification");
        AbstractC6405j.m14278f(action, "action");
        Bundle entityExtras = getEntityExtras(classification, action);
        return (entityExtras == null || (string = entityExtras.getString("action-id", "")) == null) ? "" : string;
    }

    public final int getEntityEndIndex(TextClassification classification, RemoteAction action) {
        AbstractC6405j.m14278f(classification, "classification");
        AbstractC6405j.m14278f(action, "action");
        Bundle entityExtras = getEntityExtras(classification, action);
        if (entityExtras != null) {
            return entityExtras.getInt("end-index", 0);
        }
        return 0;
    }

    public final boolean getEntityIsPoiEntity(TextClassification classification, RemoteAction action) {
        AbstractC6405j.m14278f(classification, "classification");
        AbstractC6405j.m14278f(action, "action");
        Bundle entityExtras = getEntityExtras(classification, action);
        if (entityExtras != null) {
            return entityExtras.getBoolean("is-poi-entity", false);
        }
        return false;
    }

    public final int getEntityStartIndex(TextClassification classification, RemoteAction action) {
        AbstractC6405j.m14278f(classification, "classification");
        AbstractC6405j.m14278f(action, "action");
        Bundle entityExtras = getEntityExtras(classification, action);
        if (entityExtras != null) {
            return entityExtras.getInt("start-index", 0);
        }
        return 0;
    }

    public final String getEntityText(TextClassification classification, RemoteAction action) {
        String string;
        AbstractC6405j.m14278f(classification, "classification");
        AbstractC6405j.m14278f(action, "action");
        Bundle entityExtras = getEntityExtras(classification, action);
        return (entityExtras == null || (string = entityExtras.getString("text", "")) == null) ? "" : string;
    }

    public final String getEntityTypeId(TextClassification classification, RemoteAction action) {
        String string;
        AbstractC6405j.m14278f(classification, "classification");
        AbstractC6405j.m14278f(action, "action");
        Bundle entityExtras = getEntityExtras(classification, action);
        return (entityExtras == null || (string = entityExtras.getString("entity-type", "")) == null) ? "" : string;
    }

    public final boolean isDateTimeEntity(EntityType entityType) {
        AbstractC6405j.m14278f(entityType, "entityType");
        return entityType == EntityType.DATE || entityType == EntityType.DATE_TIME;
    }
}
