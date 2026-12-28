package com.samsung.android.spen.pen.recogengine.interfaces;

import com.samsung.android.spen.pen.plugin.interfaces.SpenRecognizerResultInterface;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001:\u0001\u000fJ\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0003H&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0003H&J \u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b2\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0003H&J\u0018\u0010\r\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0003H&J\u0018\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b2\u0006\u0010\b\u001a\u00020\u0003H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0010"}, m14256d2 = {"Lcom/samsung/android/spen/pen/recogengine/interfaces/SpenRecognizerResultDocumentInterface;", "Lcom/samsung/android/spen/pen/plugin/interfaces/SpenRecognizerResultInterface;", "groupCount", "", "getGroupCount", "()I", "getGroupType", "Lcom/samsung/android/spen/pen/recogengine/interfaces/SpenRecognizerResultDocumentInterface$GroupType;", "groupId", "getSubGroupCount", "getSubGroupStroke", "", "subGroupId", "getSubGroupStrokeCount", "getGroupStroke", "GroupType", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public interface SpenRecognizerResultDocumentInterface extends SpenRecognizerResultInterface {

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/spen/pen/recogengine/interfaces/SpenRecognizerResultDocumentInterface$GroupType;", "", "<init>", "(Ljava/lang/String;I)V", "TEXT", "OTHER", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public enum GroupType {
        TEXT,
        OTHER;

        private static final /* synthetic */ EnumEntries $ENTRIES = AbstractC11664aa.m20951a(values());

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }
    }

    int getGroupCount();

    List<Integer> getGroupStroke(int groupId);

    GroupType getGroupType(int groupId);

    int getSubGroupCount(int groupId);

    List<Integer> getSubGroupStroke(int groupId, int subGroupId);

    int getSubGroupStrokeCount(int groupId, int subGroupId);
}
