# FoxmosaWatchFace-AndroidWear

<img src="https://raw.githubusercontent.com/j796160836/FoxmosaWatchFace-AndroidWear/master/screenshot/banner.jpg" width="600">   
Foxmosa is mascot of Mozilla Taiwan Community.  
Mozilla produces many products such as the Firefox, Thunderbird, Firefox OS.  
Picture designed by ECBp + Tatit + Indigo + Irvin (cc:by-nc-sa)  
MozTW, Mozilla Taiwan Community  
  
<img src="https://raw.githubusercontent.com/j796160836/FoxmosaWatchFace-AndroidWear/master/screenshot/photo_rect.jpg" width="400">  
  
## Screenshots

Captured on the Wear OS 4 emulator (Watch Face Format).

| | Interactive | Ambient |
|---|---|---|
| Round | <img src="screenshot/wff_round.png" width="220"> | <img src="screenshot/wff_round_ambient.png" width="220"> |
| Square | <img src="screenshot/wff_square.png" width="220"> | <img src="screenshot/wff_square_ambient.png" width="220"> |

## Download
Apps is available on Google Play  
  
<a href="https://play.google.com/store/apps/details?id=com.johnnyworks.foxmosawatchface">
<img src="https://raw.githubusercontent.com/j796160836/FoxmosaWatchFace-AndroidWear/master/screenshot/play.png" alt="GooglePlay download"><br />
Download
</a>

## Build the code  

1. Clone the repository to your local machine.  

	```
git clone git@github.com:j796160836/FoxmosaWatchFace-AndroidWear.git
	```
2. Import project with Android Studio
3. Connect Android wear
	a. Connect via USB
	b. Connect via bluetooth by using [ConnectDebugWear.sh](https://gist.github.com/j796160836/9b135a8de4c44846fd82) script
4. Run `wear` module for watch  
	The watch face uses [Watch Face Format](https://developer.android.com/training/wearables/wff) (resource-only, no code) and requires Wear OS 4 (API 33) or later.  
	In the run configuration set **Launch Options → Launch** to **Nothing**, or install from the command line:

	```
./gradlew :wear:installDebug
	```
	Then long-press the current watch face on the watch and select **Foxmosa MozTW**.

## Validate the watch face

`./gradlew test` (or `./gradlew check`) runs Google's [Watch Face Format validator](https://github.com/google/watchface) on `wear/src/main/res/raw/*.xml` and fails the build if a file is invalid. To run only the validation:

```
./gradlew :wear:validateWatchFace
```
	

----
	
## Related Project

- FoxmosaWatchFace (AndroidWear)  
[https://github.com/j796160836/FoxmosaWatchFace-AndroidWear](https://github.com/j796160836/FoxmosaWatchFace-AndroidWear)

- FoxmosaWatchFace (Pebble)  
[https://github.com/j796160836/FoxmosaWatchFace-Pebble](https://github.com/j796160836/FoxmosaWatchFace-Pebble)

- FirefoxWatchFace (Pebble)  
[https://github.com/j796160836/FirefoxWatchFace-Pebble](https://github.com/j796160836/FirefoxWatchFace-Pebble) 

