package io.ionic.starter.plugins;

import android.app.Activity;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.JSObject;
import io.ionic.starter.MainActivity;

public class FlutterLauncherPlugin extends Plugin {
    @PluginMethod
    public void launchFlutter(PluginCall call) {
        Activity activity = getActivity();
        if (activity instanceof MainActivity) {
            ((MainActivity) activity).launchFlutter();
            call.resolve(new JSObject().put("success", true));
        } else {
            call.reject("Not running in MainActivity");
        }
    }
}
