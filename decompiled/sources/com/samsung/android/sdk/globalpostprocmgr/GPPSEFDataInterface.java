package com.samsung.android.sdk.globalpostprocmgr;

import com.samsung.android.sdk.globalpostprocmgr.parameter.GPPInterfaceKey;
import com.samsung.android.sdk.globalpostprocmgr.util.Log;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class GPPSEFDataInterface {
    private static final String TAG = "GPPSEFDataInterface";
    private static ArrayList<GPPSEFData> mSefDataList = new ArrayList<>();

    public static boolean addSEFData(String str, String str2, byte[] bArr, int i11, int i12) {
        return mSefDataList.add(new GPPSEFData(str, str2, "", bArr, i11, i12, false));
    }

    public static JSONObject convertSEFDataListToJson(ArrayList<GPPSEFData> arrayList) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (arrayList != null) {
            JSONArray jSONArray = new JSONArray();
            for (GPPSEFData gPPSEFData : arrayList) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(GPPInterfaceKey.JSON_KEY_SEF_SOURCE_FILE_PATH, gPPSEFData.getFileName());
                jSONObject2.put("key", gPPSEFData.getKeyName());
                jSONObject2.put(GPPInterfaceKey.JSON_KEY_SEF_DATA_FILE_PATH, gPPSEFData.getDataFileName());
                jSONObject2.put("data", new String(gPPSEFData.getData(), StandardCharsets.UTF_8));
                jSONObject2.put(GPPInterfaceKey.JSON_KEY_DATA_TYPE, gPPSEFData.getDataType());
                jSONObject2.put(GPPInterfaceKey.JSON_KEY_OPTION, gPPSEFData.getOption());
                jSONObject2.put(GPPInterfaceKey.JSON_KEY_IS_FILE_INSERT, gPPSEFData.isFileInsert());
                Log.m8546e(TAG, "Set Data Size: " + gPPSEFData.getData().length, new Object[0]);
                jSONArray.put(jSONObject2);
            }
            jSONObject.put(GPPInterfaceKey.JSON_KEY_SEF_INFO_LIST, jSONArray);
            arrayList.clear();
        }
        return jSONObject;
    }

    public static ArrayList<GPPSEFData> getSEFDataArrayList() {
        return mSefDataList;
    }

    public static ArrayList<GPPSEFData> requestByteToSEFDataList(byte[] bArr) {
        ArrayList<GPPSEFData> arrayList = new ArrayList<>();
        try {
            String str = TAG;
            Charset charset = StandardCharsets.UTF_8;
            Log.m8546e(str, "TEST : ".concat(new String(bArr, charset)), new Object[0]);
            JSONArray jSONArray = new JSONObject(new String(bArr, charset)).getJSONArray(GPPInterfaceKey.JSON_KEY_SEF_INFO_LIST);
            for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i11);
                GPPSEFData gPPSEFData = new GPPSEFData();
                gPPSEFData.setFileName(jSONObject.getString(GPPInterfaceKey.JSON_KEY_SEF_SOURCE_FILE_PATH));
                gPPSEFData.setKeyName(jSONObject.getString("key"));
                gPPSEFData.setDataFileName(jSONObject.getString(GPPInterfaceKey.JSON_KEY_SEF_DATA_FILE_PATH));
                gPPSEFData.setData(jSONObject.getString("data").getBytes(StandardCharsets.UTF_8));
                gPPSEFData.setDataType(jSONObject.getInt(GPPInterfaceKey.JSON_KEY_DATA_TYPE));
                gPPSEFData.setOption(jSONObject.getInt(GPPInterfaceKey.JSON_KEY_OPTION));
                gPPSEFData.setFileInsert(jSONObject.getBoolean(GPPInterfaceKey.JSON_KEY_IS_FILE_INSERT));
                Log.m8546e(TAG, "Get Data Size: " + gPPSEFData.getData().length, new Object[0]);
                arrayList.add(gPPSEFData);
            }
            return arrayList;
        } catch (JSONException e2) {
            Log.m8546e(TAG, "Json Object Error: " + e2, new Object[0]);
            return arrayList;
        }
    }

    public static boolean addSEFData(String str, String str2, String str3, int i11, int i12) {
        return mSefDataList.add(new GPPSEFData(str, str2, str3, null, i11, i12, true));
    }
}
