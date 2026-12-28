package com.samsung.android.lib.episode;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.samsung.android.ocr.AbstractC2834b;
import java.io.InputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONObject;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
public abstract class EpisodeProvider extends ContentProvider {

    @Deprecated
    public static final String ERROR_TYPE_FEATURE = "FEATURE";

    @Deprecated
    public static final String ERROR_TYPE_INVALID_DATA = "INVALID_DATA";

    @Deprecated
    public static final String ERROR_TYPE_PERMISSION = "PERMISSION";

    @Deprecated
    public static final String ERROR_TYPE_STORAGE_FULL = "STORAGE_FULL";

    @Deprecated
    public static final String ERROR_TYPE_UNKNOWN = "UNKNOWN";

    @Deprecated
    public static final String ERROR_TYPE_UNSUPPORTED_DEVICE_TYPE = "UNSUPPORTED_DEVICE_TYPE";

    @Deprecated
    public static final String EXTRA_ACTION = "ACTION";

    @Deprecated
    public static final String EXTRA_CONVERT_DATA_SET = "convertDataSet";

    @Deprecated
    public static final String EXTRA_CONVERT_ERROR_CODE = "convertErrorCode";

    @Deprecated
    public static final String EXTRA_CONVERT_REQUEST_SIZE = "convertRequestSize";

    @Deprecated
    public static final String EXTRA_CONVERT_RESULT = "convertResult";

    @Deprecated
    public static final String EXTRA_CONVERT_RESULT_SET = "convertDataSet";

    @Deprecated
    public static final String EXTRA_CONVERT_SOURCE = "convertSource";

    @Deprecated
    public static final String EXTRA_CONVERT_TYPE = "convertType";

    @Deprecated
    public static final String EXTRA_EXPORT_SESSION_TIME = "EXPORT_SESSION_TIME";

    @Deprecated
    public static final String EXTRA_FILE_URI = "fileUri";

    @Deprecated
    public static final String EXTRA_SAVE_PATH = "SAVE_PATH";

    @Deprecated
    public static final String EXTRA_SECURITY_LEVEL = "SECURITY_LEVEL";

    @Deprecated
    public static final String EXTRA_SESSION_KEY = "SESSION_KEY";

    @Deprecated
    public static final String EXTRA_SOURCE = "SOURCE";
    private static final String TAG = "Eternal/EpisodeProvider";

    @Deprecated
    public static final String TYPE_SCLOUD = "sCloud";

    @Deprecated
    public static final String TYPE_SMART_SWITCH = "smartSwitch";

    /* JADX INFO: renamed from: com.samsung.android.lib.episode.EpisodeProvider$1 */
    public static /* synthetic */ class C27791 {
        static final /* synthetic */ int[] $SwitchMap$com$samsung$android$lib$episode$SceneResult$ErrorType;

        static {
            int[] iArr = new int[SceneResult.ErrorType.values().length];
            $SwitchMap$com$samsung$android$lib$episode$SceneResult$ErrorType = iArr;
            try {
                iArr[SceneResult.ErrorType.INVALID_DATA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$samsung$android$lib$episode$SceneResult$ErrorType[SceneResult.ErrorType.STORAGE_FULL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$samsung$android$lib$episode$SceneResult$ErrorType[SceneResult.ErrorType.UNKNOWN_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$samsung$android$lib$episode$SceneResult$ErrorType[SceneResult.ErrorType.NOT_SUPPORTED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$samsung$android$lib$episode$SceneResult$ErrorType[SceneResult.ErrorType.NO_PERMISSION.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$samsung$android$lib$episode$SceneResult$ErrorType[SceneResult.ErrorType.DEVICE_TYPE_MISMATCH.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    private float getEpisodeVersion(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0.0f;
        }
        try {
            return Float.valueOf(str).floatValue();
        } catch (NumberFormatException unused) {
            return 0.0f;
        }
    }

    private List<Scene> getErrorSceneList(List<SceneResult> list) {
        ArrayList arrayList = new ArrayList();
        for (SceneResult sceneResult : list) {
            if (sceneResult.hasError()) {
                Scene.Builder builder = new Scene.Builder(sceneResult.getKey());
                builder.addAttribute("errorType", migrationErrorType(sceneResult.getErrorType()));
                arrayList.add(builder.build());
            }
        }
        return arrayList;
    }

    private Cursor getLoggingData() {
        return null;
    }

    private String getMappingTableData() {
        try {
            InputStream inputStreamOpenRawResource = getContext().getResources().openRawResource(C2780R.raw.action_key_map);
            try {
                String uid = getUID();
                int iAvailable = inputStreamOpenRawResource.available();
                if (iAvailable < 1) {
                    Log.e(TAG, "getMappingTable() - inputStream is empty");
                } else {
                    byte[] bArr = new byte[iAvailable];
                    inputStreamOpenRawResource.read(bArr);
                    JSONObject jSONObject = new JSONObject(new String(bArr)).getJSONObject(uid);
                    if (jSONObject != null) {
                        String string = jSONObject.toString();
                        inputStreamOpenRawResource.close();
                        return string;
                    }
                    Log.e(TAG, "[" + uid + "] getMappingTableData() uidKeyMap is null");
                }
                inputStreamOpenRawResource.close();
                return null;
            } catch (Throwable th2) {
                if (inputStreamOpenRawResource != null) {
                    try {
                        inputStreamOpenRawResource.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    private List<Scene> getSceneListFromBundle(Bundle bundle) {
        ArrayList arrayList = new ArrayList();
        for (String str : bundle.keySet()) {
            Scene.Builder builder = new Scene.Builder(str);
            builder.setBundle(bundle.getBundle(str));
            arrayList.add(builder.build());
        }
        return arrayList;
    }

    private SourceInfo getSourceInfoFromBundle(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("version");
        String string = bundle2 != null ? bundle2.getString("version") : null;
        Bundle bundle3 = bundle.getBundle(EternalContract.EXTRA_DEVICE_TYPE);
        String string2 = bundle3 != null ? bundle3.getString("value") : null;
        bundle.remove("version");
        bundle.remove(EternalContract.EXTRA_DEVICE_TYPE);
        return new SourceInfo(string2, string, "");
    }

    private String migrationErrorType(SceneResult.ErrorType errorType) {
        switch (C27791.$SwitchMap$com$samsung$android$lib$episode$SceneResult$ErrorType[errorType.ordinal()]) {
            case 1:
                return "INVALID_DATA";
            case 2:
                return "STORAGE_FULL";
            case 3:
                return "UNKNOWN";
            case 4:
                return "FEATURE";
            case 5:
                return "PERMISSION";
            case 6:
                return "UNSUPPORTED_DEVICE_TYPE";
            default:
                return "";
        }
    }

    /* JADX WARN: Code duplicated, block: B:209:0x045a  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.content.ContentProvider
    public Bundle call(String str, String str2, Bundle bundle) {
        Bundle bundle2;
        List<String> keySet;
        Bundle bundle3;
        List<Scene> parcelableArrayList;
        SourceInfo sourceInfo;
        String uid = getUID();
        if (str == null) {
            Log.e(TAG, "[" + uid + "] method is null");
            return null;
        }
        if (!verifyCallingPackage(str)) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z9 = getEpisodeVersion(str2) < 2.0f;
        byte b9 = -1;
        switch (str.hashCode()) {
            case -1515060057:
                if (str.equals(EternalContract.METHOD_GET_ENTRIES)) {
                    b9 = 0;
                }
                break;
            case -1421272810:
                if (str.equals(EternalContract.METHOD_VALIDATE)) {
                    b9 = 1;
                }
                break;
            case -1330909223:
                if (str.equals(EternalContract.METHOD_IS_SUPPORTED)) {
                    b9 = 2;
                }
                break;
            case -1239295463:
                if (str.equals(EternalContract.METHOD_IS_OPENABLE)) {
                    b9 = 3;
                }
                break;
            case -603375628:
                if (str.equals(EternalContract.METHOD_GET_MAPPING_TABLE)) {
                    b9 = 4;
                }
                break;
            case -250548182:
                if (str.equals(EternalContract.METHOD_GET_VALUE_ALL)) {
                    b9 = 5;
                }
                break;
            case -74782745:
                if (str.equals(EternalContract.METHOD_GET_UID)) {
                    b9 = 6;
                }
                break;
            case 3417674:
                if (str.equals(EternalContract.METHOD_OPEN)) {
                    b9 = 7;
                }
                break;
            case 161146323:
                if (str.equals(EternalContract.METHOD_GET_OSMOSIS_VALUES)) {
                    b9 = 8;
                }
                break;
            case 428121327:
                if (str.equals(EternalContract.METHOD_GET_VERSION)) {
                    b9 = 9;
                }
                break;
            case 523583030:
                if (str.equals(EternalContract.METHOD_SET_VALUE_ALL)) {
                    b9 = 10;
                }
                break;
            case 852817933:
                if (str.equals(EternalContract.METHOD_GET_TEST_VALUES)) {
                    b9 = 11;
                }
                break;
            case 934305620:
                if (str.equals(EternalContract.METHOD_SET_VALUES)) {
                    b9 = 12;
                }
                break;
            case 1081179975:
                if (str.equals(EternalContract.METHOD_SET_OSMOSIS_VALUES)) {
                    b9 = 13;
                }
                break;
            case 1139677387:
                if (str.equals(EternalContract.METHOD_GET_KEY_SET)) {
                    b9 = 14;
                }
                break;
            case 1148922696:
                if (str.equals(EternalContract.METHOD_GET_VALUES)) {
                    b9 = 15;
                }
                break;
            case 1432154463:
                if (str.equals(EternalContract.METHOD_PREPARE_OSMOSIS)) {
                    b9 = 16;
                }
                break;
            case 2048848591:
                if (str.equals(EternalContract.METHOD_GET_DTD_VER)) {
                    b9 = 17;
                }
                break;
        }
        boolean z11 = z9;
        switch (b9) {
            case 0:
                bundle2 = new Bundle();
                HashMap<Object, Object> entries = getEntries(bundle.getString(EternalContract.EXTRA_KEY_LIST));
                if (entries != null) {
                    bundle2.putSerializable("entries", entries);
                }
                break;
            case 1:
                if (bundle == null) {
                    Log.e(TAG, AbstractC2834b.m8494k("[", uid, "]", str, " extra is empty"));
                } else {
                    try {
                        bundle.setClassLoader(Scene.class.getClassLoader());
                        ArrayList parcelableArrayList2 = bundle.getParcelableArrayList(EternalContract.EXTRA_SCENE_LIST);
                        if (parcelableArrayList2 != null || parcelableArrayList2.size() >= 2) {
                            bundle2 = new Bundle();
                            try {
                                bundle2.putBoolean("value", isValid((Scene) parcelableArrayList2.get(0), (Scene) parcelableArrayList2.get(1)));
                            } catch (Exception e2) {
                                e = e2;
                                e.printStackTrace();
                            }
                        }
                    } catch (Exception e11) {
                        e = e11;
                        bundle2 = null;
                    }
                }
                bundle2 = null;
                break;
            case 2:
                bundle2 = new Bundle();
                String string = bundle.getString(EternalContract.EXTRA_KEY_LIST);
                SceneResult.Builder builder = new SceneResult.Builder(string);
                if (isSupported(string)) {
                    builder.setResult(SceneResult.ResultType.RESULT_OK);
                } else {
                    builder.setResult(SceneResult.ResultType.RESULT_FAIL).setErrorType(SceneResult.ErrorType.NOT_SUPPORTED);
                }
                bundle2.putParcelable(EternalContract.EXTRA_SCENE_RESULT, builder.build());
                break;
            case 3:
                bundle2 = new Bundle();
                bundle2.putParcelable(EternalContract.EXTRA_SCENE_RESULT, isOpenable(bundle.getString(EternalContract.EXTRA_KEY_LIST)));
                break;
            case 4:
                bundle2 = new Bundle();
                String mappingTableData = getMappingTableData();
                if (TextUtils.isEmpty(mappingTableData)) {
                    Log.e(TAG, AbstractC2834b.m8494k("[", uid, "]", str, " mappingTableData is empty"));
                } else {
                    bundle2.putString(EternalContract.EXTRA_KEY_LIST, mappingTableData);
                }
                break;
            case 5:
            case 15:
                SourceInfo sourceInfo2 = new SourceInfo(bundle);
                if (bundle == null || bundle.isEmpty()) {
                    Log.e(TAG, "[" + uid + "] extra is empty");
                    keySet = getKeySet();
                } else if (z11) {
                    keySet = new ArrayList<>(bundle.keySet());
                } else {
                    try {
                        keySet = (List) bundle.getSerializable(EternalContract.EXTRA_KEY_LIST);
                    } catch (Exception e12) {
                        e12.printStackTrace();
                        keySet = null;
                    }
                }
                StringBuilder sbM17555p = AbstractC8471a.m17555p("[", uid, "]", str, " keyList size = ");
                sbM17555p.append(keySet == null ? 0 : keySet.size());
                Log.d(TAG, sbM17555p.toString());
                List<Scene> values = getValues(keySet, sourceInfo2);
                StringBuilder sbM17555p2 = AbstractC8471a.m17555p("[", uid, "]", str, " count = ");
                sbM17555p2.append(values == null ? 0 : values.size());
                Log.d(TAG, sbM17555p2.toString());
                if (values == null || values.isEmpty()) {
                    bundle2 = null;
                } else {
                    bundle2 = new Bundle();
                    if (z11) {
                        for (Scene scene : values) {
                            bundle2.putBundle(scene.getKey(), scene.getBundle());
                        }
                    } else {
                        bundle2.putParcelableArrayList(EternalContract.EXTRA_SCENE_LIST, (ArrayList) values);
                        bundle2.putString("version", getVersion());
                        bundle2.putString("dtd_version", EpisodeConstant.DTD_VERSION);
                    }
                }
                break;
            case 6:
                bundle2 = new Bundle();
                bundle2.putString(EternalContract.EXTRA_UID, uid);
                break;
            case 7:
                open(bundle.getString(EternalContract.EXTRA_KEY_LIST));
                bundle2 = null;
                break;
            case 8:
                if (bundle == null) {
                    Log.e(TAG, AbstractC2834b.m8494k("[", uid, "]", str, " extra is null"));
                    bundle2 = null;
                } else {
                    bundle3 = new Bundle();
                    String string2 = bundle.getString(EternalContract.EXTRA_OSMOSIS_DATA_CLASS);
                    byte[] byteArray = bundle.getByteArray(EternalContract.EXTRA_OSMOSIS_VALUES);
                    byte[] oSmosisValue = getOSmosisValue(string2, byteArray);
                    StringBuilder sbM17555p3 = AbstractC8471a.m17555p("[", uid, "] dataClass : ", string2, " / method : ");
                    sbM17555p3.append(str);
                    sbM17555p3.append("previousBackupData size : ");
                    sbM17555p3.append(byteArray != null ? byteArray.length : 0);
                    sbM17555p3.append(" validationValues size : ");
                    sbM17555p3.append(oSmosisValue != null ? oSmosisValue.length : 0);
                    Log.e(TAG, sbM17555p3.toString());
                    bundle3.putByteArray(EternalContract.EXTRA_OSMOSIS_VALUES, oSmosisValue);
                    bundle2 = bundle3;
                }
                break;
            case 9:
                bundle2 = new Bundle();
                bundle2.putString("version", getVersion());
                break;
            case 10:
            case 12:
                if (bundle == null) {
                    Log.e(TAG, AbstractC2834b.m8494k("[", uid, "]", str, " extra is null"));
                } else {
                    try {
                        if (z11) {
                            sourceInfo = getSourceInfoFromBundle(bundle);
                            parcelableArrayList = getSceneListFromBundle(bundle);
                        } else {
                            bundle.setClassLoader(Scene.class.getClassLoader());
                            parcelableArrayList = bundle.getParcelableArrayList(EternalContract.EXTRA_SCENE_LIST);
                            sourceInfo = new SourceInfo(bundle);
                        }
                        List<SceneResult> values2 = setValues(sourceInfo, parcelableArrayList);
                        StringBuilder sb2 = new StringBuilder("[");
                        sb2.append(uid);
                        sb2.append("]");
                        sb2.append(str);
                        sb2.append(" count = ");
                        sb2.append(parcelableArrayList == null ? 0 : parcelableArrayList.size());
                        sb2.append(" / result count = ");
                        sb2.append(values2 == null ? 0 : values2.size());
                        Log.d(TAG, sb2.toString());
                        if (values2 != null && !values2.isEmpty()) {
                            bundle3 = new Bundle();
                            try {
                                if (z11) {
                                    for (Scene scene2 : getErrorSceneList(values2)) {
                                        bundle3.putBundle(scene2.getKey(), scene2.getBundle());
                                    }
                                } else {
                                    bundle3.putParcelableArrayList(EternalContract.EXTRA_SCENE_RESULT, (ArrayList) values2);
                                }
                                bundle2 = bundle3;
                            } catch (Exception e13) {
                                e = e13;
                                bundle2 = bundle3;
                                e.printStackTrace();
                            }
                            break;
                        }
                    } catch (Exception e14) {
                        e = e14;
                        bundle2 = null;
                    }
                }
                bundle2 = null;
                break;
            case 11:
                List<Scene> testScenes = getTestScenes(bundle.getString(EternalContract.EXTRA_KEY_LIST));
                if (testScenes == null || testScenes.isEmpty()) {
                    bundle2 = null;
                } else {
                    bundle2 = new Bundle();
                    bundle2.putParcelableArrayList(EternalContract.EXTRA_SCENE_LIST, (ArrayList) testScenes);
                    bundle2.putString("version", getVersion());
                    bundle2.putString("dtd_version", EpisodeConstant.DTD_VERSION);
                }
                break;
            case 13:
                if (bundle == null) {
                    Log.e(TAG, AbstractC2834b.m8494k("[", uid, "]", str, " extra is null"));
                    bundle2 = null;
                } else {
                    bundle3 = new Bundle();
                    String string3 = bundle.getString(EternalContract.EXTRA_OSMOSIS_DATA_CLASS);
                    byte[] byteArray2 = bundle.getByteArray(EternalContract.EXTRA_OSMOSIS_VALUES);
                    ArrayList<String> stringArrayList = bundle.getStringArrayList(EternalContract.EXTRA_RESTORE_RESTRICTED_KEYS);
                    if (byteArray2 == null || byteArray2.length == 0) {
                        Log.e(TAG, AbstractC2834b.m8494k("[", uid, "]", str, " osmosisValues is null"));
                    } else {
                        List<SceneResult> oSmosisValue2 = setOSmosisValue(string3, byteArray2, stringArrayList);
                        StringBuilder sbM17555p4 = AbstractC8471a.m17555p("[", uid, "] dataClass : ", string3, " / method : ");
                        sbM17555p4.append(str);
                        sbM17555p4.append("restoreResults size : ");
                        sbM17555p4.append(oSmosisValue2 != null ? oSmosisValue2.size() : 0);
                        Log.e(TAG, sbM17555p4.toString());
                        if (oSmosisValue2 != null && !oSmosisValue2.isEmpty()) {
                            bundle2 = new Bundle();
                            bundle2.putParcelableArrayList(EternalContract.EXTRA_SCENE_RESULT, (ArrayList) oSmosisValue2);
                            break;
                        }
                    }
                    bundle2 = bundle3;
                }
                break;
            case 14:
                bundle2 = new Bundle();
                if (z11) {
                    bundle2.putSerializable("value", (Serializable) getKeySet());
                } else {
                    bundle2.putSerializable(EternalContract.EXTRA_KEY_LIST, (Serializable) getKeySet());
                }
                break;
            case 16:
                bundle2 = prepareOSmosis();
                break;
            case 17:
                bundle2 = new Bundle();
                bundle2.putString("dtd_version", EpisodeConstant.DTD_VERSION);
                break;
            default:
                Log.e(TAG, "Unsupported method called : ".concat(str));
                bundle2 = null;
                break;
        }
        StringBuilder sbM17555p5 = AbstractC8471a.m17555p("[", uid, "]", str, " took time : ");
        sbM17555p5.append(System.currentTimeMillis() - jCurrentTimeMillis);
        Log.d(TAG, sbM17555p5.toString());
        return bundle2;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    public HashMap<Object, Object> getEntries(String str) {
        return null;
    }

    public abstract List<String> getKeySet();

    public byte[] getOSmosisValue(String str, byte[] bArr) {
        return bArr;
    }

    public List<Scene> getTestScenes(String str) {
        return null;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    public abstract String getUID();

    public abstract List<Scene> getValues(List<String> list);

    public List<Scene> getValues(List<String> list, SourceInfo sourceInfo) {
        return getValues(list);
    }

    public abstract String getVersion();

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    @Deprecated
    public SceneResult isOpenable(String str) {
        return null;
    }

    public boolean isSupported(String str) {
        return true;
    }

    public abstract boolean isValid(Scene scene, Scene scene2);

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    @Deprecated
    public void open(String str) {
    }

    public Bundle prepareOSmosis() {
        return null;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    public List<SceneResult> setOSmosisValue(String str, byte[] bArr, List<String> list) {
        return null;
    }

    public abstract List<SceneResult> setValues(SourceInfo sourceInfo, List<Scene> list);

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }

    public boolean verifyCallingPackage(String str) {
        String callingPackage = getCallingPackage();
        if (!TextUtils.isEmpty(callingPackage)) {
            for (String str2 : EternalContract.WELL_KNOWN_CALLING_PACKAGES) {
                if (callingPackage.equalsIgnoreCase(str2)) {
                    return true;
                }
            }
            Log.i(TAG, AbstractC2834b.m8494k("[", callingPackage, "]", str, " rejected"));
        }
        return false;
    }
}
