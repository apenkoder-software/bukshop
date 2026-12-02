#!/usr/bin/env bash
set -euo pipefail

serial=${1:?Pass the Android device serial}
apk=${2:-app/build/outputs/apk/debug/app-debug.apk}
adb=(adb -s "$serial")

timeout 300 bash -c '
    until [[ "$(adb -s "$1" shell getprop sys.boot_completed 2>/dev/null | tr -d "\r")" == 1 ]]; do
        sleep 3
    done
' _ "$serial"
"${adb[@]}" install -r "$apk"
launch=$("${adb[@]}" shell am start -W -S -n com.apenkoder.vitabu/.CatalogActivity)
printf '%s\n' "$launch"
[[ "$launch" == *"Status: ok"* ]]
"${adb[@]}" shell input keyevent KEYCODE_WAKEUP
"${adb[@]}" shell wm dismiss-keyguard
"${adb[@]}" shell uiautomator dump /sdcard/vitabu-smoke.xml
screen=$("${adb[@]}" shell cat /sdcard/vitabu-smoke.xml)
[[ "$screen" == *"Vitabu Bookshop"* && "$screen" == *"The River Between"* ]]
