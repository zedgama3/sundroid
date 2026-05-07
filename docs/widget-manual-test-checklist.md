# Sundroid Widget Manual Test Checklist

Run this matrix before publishing the 6.0.0 revival release.

- Add each widget from the launcher: Sun, Moon, Moon Phase, and Sun & Moon.
- Configure each widget with a saved location; confirm the widget renders immediately.
- Add each widget without choosing a saved location when the launcher allows optional configuration; confirm it displays "TAP TO CHOOSE LOCATION".
- Tap each rendered widget; confirm the options dialog opens and Refresh, Settings, and Open Sundroid work.
- Reconfigure each widget from the launcher widget menu; confirm saved locations and appearance controls persist.
- Delete each widget; confirm its stored widget location and display preferences are removed.
- Reboot or force-stop/restart the app; confirm configured widgets render from saved locations without requesting always-on location access.
- Repeat on Android 12, 14, 15, and 16 launchers, plus one `sw600dp` tablet or foldable profile.
