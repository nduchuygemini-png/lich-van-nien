package com.vn.lichvannien;

import android.app.WallpaperManager;
import android.content.ContentValues;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.util.Base64;
import android.webkit.JavascriptInterface;
import com.getcapacitor.BridgeActivity;
import java.io.OutputStream;

public class MainActivity extends BridgeActivity {
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (this.bridge != null && this.bridge.getWebView() != null) {
            this.bridge.getWebView().addJavascriptInterface(new LockScreenBridge(this), "AndroidWallpaper");
        }
    }

    public static class LockScreenBridge {
        private final Context ctx;

        public LockScreenBridge(Context ctx) {
            this.ctx = ctx;
        }

        private byte[] decodeBase64(String base64Data) {
            String clean = base64Data;
            int commaIdx = clean.indexOf(",");
            if (commaIdx != -1) {
                clean = clean.substring(commaIdx + 1);
            }
            return Base64.decode(clean, Base64.DEFAULT);
        }

        /**
         * target: 1 = Home screen, 2 = Lock screen, 3 = Both
         */
        @JavascriptInterface
        public String setWallpaper(String base64Data, int target) {
            try {
                byte[] bytes = decodeBase64(base64Data);
                Bitmap bmp = BitmapFactory.decodeByteArray(bytes, 0, bytes.length);
                if (bmp == null) {
                    return "ERR:Khong doc duoc anh";
                }
                WallpaperManager wm = WallpaperManager.getInstance(ctx);
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
                    int flag = WallpaperManager.FLAG_LOCK;
                    if (target == 1) {
                        flag = WallpaperManager.FLAG_SYSTEM;
                    } else if (target == 3) {
                        flag = WallpaperManager.FLAG_SYSTEM | WallpaperManager.FLAG_LOCK;
                    }
                    wm.setBitmap(bmp, null, true, flag);
                } else {
                    wm.setBitmap(bmp);
                }
                bmp.recycle();
                return "OK";
            } catch (Exception e) {
                return "ERR:" + e.getMessage();
            }
        }

        @JavascriptInterface
        public String saveToGallery(String base64Data, String fileName) {
            try {
                byte[] bytes = decodeBase64(base64Data);
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                    ContentValues values = new ContentValues();
                    values.put(MediaStore.Images.Media.DISPLAY_NAME, fileName);
                    values.put(MediaStore.Images.Media.MIME_TYPE, "image/png");
                    values.put(MediaStore.Images.Media.RELATIVE_PATH, Environment.DIRECTORY_PICTURES + "/LichVanNien");
                    Uri uri = ctx.getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values);
                    if (uri == null) {
                        return "ERR:Khong tao duoc file anh";
                    }
                    try (OutputStream out = ctx.getContentResolver().openOutputStream(uri)) {
                        if (out == null) return "ERR:Khong mo duoc file";
                        out.write(bytes);
                    }
                    return "OK";
                } else {
                    return "ERR:Android cu khong ho tro luu truc tiep, hay dung nut Dat lam man hinh khoa";
                }
            } catch (Exception e) {
                return "ERR:" + e.getMessage();
            }
        }
    }
}
