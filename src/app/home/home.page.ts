import { Component } from '@angular/core';
import { registerPlugin } from '@capacitor/core';

interface FlutterLauncherPlugin {
  launchFlutter(): Promise<void>;
}
const FlutterLauncher = registerPlugin<FlutterLauncherPlugin>('FlutterLauncher');

@Component({
  selector: 'app-home',
  templateUrl: 'home.page.html',
  styleUrls: ['home.page.scss'],
  standalone: false,
})
export class HomePage {

  constructor() {}

  onButtonClick() {
      // Call the native plugin to launch Flutter
      FlutterLauncher.launchFlutter()
        .then(() => {})
        .catch((err: any) => alert('Failed to launch Flutter: ' + err));
  }

}
