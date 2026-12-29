# PhoneTrack for Android

> **This is an unofficial fork** of [PhoneTrack for Android](https://gitlab.com/eneiluj/phonetrack-android) by Julien Veyssier (eneiluj).
> All credit for the app goes to its author and contributors.
> The changes in this fork are by [Fosco Ventura](https://github.com/foscone) and Claude (Anthropic's AI assistant).
> See [what changed in this fork](#changes-in-this-fork).

An android app to log locations to [PhoneTrack Nextcloud app](https://gitlab.com/eneiluj/phonetrack-oc) or any custom server.

[![Crowdin](https://d322cqt584bo4o.cloudfront.net/phonetrack/localized.svg)](https://crowdin.com/project/phonetrack)

This is still a beta version.

This app is originally a fork of [Nextcloud Notes for Android](https://github.com/stefan-niedermann/nextcloud-notes).
It is also largely insired by [µLogger for Android](https://github.com/bfabiszewski/ulogger-android) for the logging service part.
Many thanks to their developers :heart: !

What's different from other logging apps ?

PhoneTrack Android app can manage multiple configurations (called log jobs)
and log locations at different frequencies to different destinations in parallel.
This means you can simultaneously have :

* a low frequency log job which logs one point per hour (for example) to keep track of where you go
* a high frequency log job which logs one point every five seconds (for example) to record a hike and potentially share it for others to be able to see your position in real time
* a medium frequency log job which logs one point every five minutes (for example) to share with your friends to help them finding you if you got separated during a city walk

Log jobs are independent and can be individually activated.

PhoneTrack-Android can log to [PhoneTrack Nextcloud app](https://gitlab.com/eneiluj/phonetrack-oc) with a `PhoneTrack log job`
or to any server which can receive HTTP GET or POST requests with a `custom log job`.

This app is pretty simple so it has a low inpact on battery life. There has been a few comparisons with other loggers in [#8](https://gitlab.com/eneiluj/phonetrack-android/issues/8#note_130524605) and in [#175 of Nextcloud PhoneTrack](https://gitlab.com/eneiluj/phonetrack-oc/issues/175#note_130338568).

## Changes in this fork

Based on upstream `master` at commit [`8845e7c8`](https://gitlab.com/eneiluj/phonetrack-android/-/commit/8845e7c8) (February 2025).

### Added
* "One point per WiFi" option (off by default): while the phone stays connected to the same access point, a new point is only saved if you moved further than a configurable distance (100 m by default)

### Fixed
* Tracking service on Android 15+: it now runs as a `location` foreground service instead of `dataSync`, which Android 15 limits to 6 hours per day. It also stops cleanly if the location permission is missing
* Toolbars and page content no longer end up under the system bars on Android 15+
* Conscrypt updated to 2.5.3, for devices with 16 KB memory pages
* Italian texts of the battery saver and airplane mode options

### Security
* Unencrypted HTTP is disabled: **servers must be reachable over HTTPS**, including custom log job destinations
* App data is excluded from Android backups, because it contains locations and credentials
* Only the system can deliver SMS commands to the app, other apps can't forge them
* Session tokens, request contents, SMS contents and phone numbers are no longer written to the Android log

## Features
* Create multiple log jobs to run in the background to log positions to different places
* Send locations to PhoneTrack Nextcloud app
* Send locations to custom server with GET or POST requests
* Store positions when network is not available
* Remote control by SMS:
    * get position
    * activate alarm
    * start all logjobs
    * stop all logjobs
    * create a logjob
* Launch on system startup
* Display devices of a Nextcloud PhoneTrack session on a map
* Dark theme
* Translated in many languages on [Crowdin](https://crowdin.com/project/phonetrack)


## :link: Requirements
* Android >= 8.0

If you want to log to Nextcloud PhoneTrack :

* [Nextcloud](https://nextcloud.com/) instance running
* [Nextcloud PhoneTrack](https://gitlab.com/eneiluj/phonetrack-oc) app enabled

## User documentation

[Over there](https://gitlab.com/eneiluj/phonetrack-android/wikis/userdoc)

## Install

Download the APK of this fork from the [latest release](https://github.com/foscone/phonetrack-android/releases/latest).
A new release is published automatically every time the app changes.

It has the same application ID as the original app but a different signature, so uninstall the original app first. This deletes its local data.

The links below provide the **original app**, without the changes of this fork.

* APK Direct download : [builds in Gitlab CI artifacts](https://gitlab.com/eneiluj/phonetrack-android/pipelines)
* [![PhoneTrack App on fdroid.org](https://gitlab.com/eneiluj/phonetrack-android/wikis/uploads/57bb389a0c40f5cb81dc1ae21a314adb/fd.png)](https://f-droid.org/packages/net.eneiluj.nextcloud.phonetrack/)

## Build

If you want to build this app yourself, clone this repository :

``` bash
git clone https://github.com/foscone/phonetrack-android
```

or download [master branch latest archive](https://github.com/foscone/phonetrack-android/archive/refs/heads/master.zip).

Then open/import the project in Android studio and build it.

## Donate

Donations go to the author of the original project.

* [Donate with Liberapay : ![Donate with Liberapay](https://liberapay.com/assets/widgets/donate.svg)](https://liberapay.com/eneiluj/donate)
* [Donate with Paypal : <img src="https://gitlab.com/eneiluj/phonetrack-android/wikis/uploads/3ef4665a2c25662265681d6304f71b43/paypal-donate-button.png" width="80"/>](https://www.paypal.com/cgi-bin/webscr?cmd=_s-xclick&hosted_button_id=66PALMY8SF5JE)


## :eyes: Screenshots

[1<img src="https://gitlab.com/eneiluj/phonetrack-android/wikis/uploads/b29ea339fbb3a1dede386847e710fb49/1.png" width="300"/>](https://gitlab.com/eneiluj/phonetrack-android/wikis/uploads/b29ea339fbb3a1dede386847e710fb49/1.png)
[2<img src="https://gitlab.com/eneiluj/phonetrack-android/wikis/uploads/c21cf9f1c58bd2341073b9a910d0d5ae/2.png" width="300"/>](https://gitlab.com/eneiluj/phonetrack-android/wikis/uploads/c21cf9f1c58bd2341073b9a910d0d5ae/2.png)
[3<img src="https://gitlab.com/eneiluj/phonetrack-android/wikis/uploads/bfbbe80b0dd35303f81154a727b732d3/3.png" width="300"/>](https://gitlab.com/eneiluj/phonetrack-android/wikis/uploads/bfbbe80b0dd35303f81154a727b732d3/3.png)
[4<img src="https://gitlab.com/eneiluj/phonetrack-android/wikis/uploads/cd1110b94bcd634fbbb314a590a7e3e9/4.png" width="300"/>](https://gitlab.com/eneiluj/phonetrack-android/wikis/uploads/cd1110b94bcd634fbbb314a590a7e3e9/4.png)
[5<img src="https://gitlab.com/eneiluj/phonetrack-android/wikis/uploads/82ab4bba86fab9f3e09ace3875ed2e67/5.png" width="300"/>](https://gitlab.com/eneiluj/phonetrack-android/wikis/uploads/82ab4bba86fab9f3e09ace3875ed2e67/5.png)
[6<img src="https://gitlab.com/eneiluj/phonetrack-android/wikis/uploads/2cea3c089c828540629246dc6f394ad5/6.png" width="300"/>](https://gitlab.com/eneiluj/phonetrack-android/wikis/uploads/2cea3c089c828540629246dc6f394ad5/6.png)

## :notebook: License
This project is licensed under the [GNU GENERAL PUBLIC LICENSE](/LICENSE).

## :twisted_rightwards_arrows: Alternatives

You can log to PhoneTrack with other Android apps (and one IOS one). Check out the [list of compatible loggers in PhoneTrack wiki](https://gitlab.com/eneiluj/phonetrack-oc/wikis/userdoc#logging-methods)
