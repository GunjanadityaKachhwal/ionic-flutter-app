import Foundation
import Capacitor

@objc(FlutterLauncherPlugin)
public class FlutterLauncherPlugin: CAPPlugin {
    @objc func launchFlutter(_ call: CAPPluginCall) {
        DispatchQueue.main.async {
            if let appDelegate = UIApplication.shared.delegate as? AppDelegate {
                appDelegate.presentFlutterScreen()
                call.resolve(["success": true])
            } else {
                call.reject("AppDelegate not found")
            }
        }
    }
}
