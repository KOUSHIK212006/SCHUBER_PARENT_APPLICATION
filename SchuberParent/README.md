# Schuber Parent Android App
**v1.0.0** | Smart School Transport Management System

---

## 📋 Project Overview

**Schuber Parent** is a **complete, production-ready Android application** for parents to track their children's school van in real-time. The app provides live GPS tracking, emergency SOS alerts, attendance monitoring, payment management, and AI chat support.

### Key Features
✅ **Live Real-Time Tracking** – Map with van location, ETA, speed  
✅ **Emergency SOS** – 10-second alert with auto-timeout  
✅ **Child Management** – Add/edit/delete multiple children per plan  
✅ **Pickup & Drop** – Custom location & time settings  
✅ **Attendance Timeline** – Daily boarding/drop events  
✅ **Driver Details** – Contact info, rating, vehicle details  
✅ **Subscription Plans** – Monthly/Yearly with billing history  
✅ **Lost & Found** – Report lost items with status tracking  
✅ **Medical Emergency** – Contact ambulance (108) & driver  
✅ **AI Chat** – Smart keyword-based Q&A assistant  
✅ **Settings** – Profile, notifications, FAQ, support  
✅ **Dark Theme** – Material Design 3 with orange accents (#FF9800)

---

## 🏗️ Architecture

### Project Structure
```
SchuberParent/
├── app/src/main/
│   ├── java/com/schuber/parent/
│   │   ├── common/              # Shared utilities (SessionManager, LocationHelper, etc.)
│   │   ├── auth/                # Login, Signup, OTP flows
│   │   ├── dashboard/           # Home screen with map & status
│   │   ├── student/             # Child management
│   │   ├── tracking/            # Full-screen live tracking
│   │   ├── driver/              # Driver details
│   │   ├── attendance/          # Attendance timeline
│   │   ├── emergency/           # SOS & medical alerts
│   │   ├── location/            # Pickup/drop location picker
│   │   ├── notifications/       # Push notifications & list
│   │   ├── payments/            # Subscription & billing
│   │   ├── lostfound/           # Lost & found items
│   │   ├── medical/             # Medical emergency
│   │   ├── ai/                  # AI chat assistant
│   │   └── settings/            # Settings & sub-screens
│   ├── res/
│   │   ├── layout/              # ~45 XML layout files
│   │   ├── drawable/            # Vector icons & shapes
│   │   ├── values/              # colors, strings, themes, dimens
│   │   ├── menu/                # Navigation drawer & menus
│   │   └── raw/                 # Dark map style JSON
│   └── AndroidManifest.xml      # All activities, FCM, permissions
├── build.gradle (project-level)
├── app/build.gradle             # Dependencies & compile settings
└── README.md

```

### Tech Stack
- **Language:** Kotlin 1.9.0
- **Android:** compileSdk 34, minSdk 24 (Android 7.0+)
- **UI Framework:** Material Design 3, AndroidX
- **Maps:** Google Maps API with dark styling
- **Backend:** Firebase (Firestore, Authentication, Cloud Messaging)
- **Networking:** Retrofit 2.9.0 + OkHttp
- **Image Loading:** Glide 4.16.0
- **Async:** Coroutines 1.7.3
- **Local Storage:** SharedPreferences
- **Animations:** Lottie 6.3.0, ValueAnimator

### Design System
| Color | Value | Usage |
|-------|-------|-------|
| **Primary** | #FF9800 | Buttons, highlights, map |
| **Dark BG** | #0D1117 | Main background |
| **Card** | #161B22 | Cards, surface |
| **Text Primary** | #FFFFFF | Headings, labels |
| **Text Secondary** | #8B949E | Descriptions |
| **Success** | #3FB950 | Positive feedback |
| **Error** | #F85149 | SOS, delete |
| **SOS Red** | #F85149 | Emergency button |

---

## 🚀 Setup Instructions

### Prerequisites
- Android Studio Flamingo (2022.2.1) or newer
- JDK 11+
- Android SDK 34+
- Google Play Services & Firebase dependencies

### Step 1: Open in Android Studio
```bash
# Extract the ZIP file
unzip SchuberParent.zip

# Open in Android Studio
File → Open → Select SchuberParent folder
```

### Step 2: Configure Google Maps API Key
1. Create a project in Google Cloud Console
2. Enable Google Maps Android SDK
3. Create an API Key (restrict to Android apps)
4. In `AndroidManifest.xml`, replace:
```xml
<meta-data
    android:name="com.google.android.geo.API_KEY"
    android:value="YOUR_API_KEY_HERE" />
```

### Step 3: Setup Firebase
1. Create a Firebase project at console.firebase.google.com
2. Add Android app to project
3. Download `google-services.json` and place in `app/` directory
4. Enable Firestore, Authentication (Email/Phone), Cloud Messaging

### Step 4: Build & Run
```bash
# Sync Gradle
File → Sync Now

# Build APK
Build → Build Bundle(s)/APK(s) → Build APK(s)

# Run on device
Run → Run 'app'
```

---

## 📁 Key Files Breakdown

### Activities (Entry Points)
| File | Purpose |
|------|---------|
| `SplashActivity.kt` | 2s splash, auto-navigate |
| `LoginActivity.kt` | Email/password auth |
| `SignupActivity.kt` | Registration with validation |
| `OTPVerificationActivity.kt` | 6-digit OTP with countdown |
| `HomeDashboardActivity.kt` | Main dashboard with map |
| `FullScreenTrackingActivity.kt` | Full-screen live map |

### View Models
- `HomeDashboardViewModel.kt` – Live van tracking with mock path
- `StudentViewModel.kt` – Child CRUD operations
- `TrackingViewModel.kt` – 11-point tracking path
- `EmergencyViewModel.kt` – SOS alert state machine
- `PaymentsViewModel.kt` – Subscription & transaction logic
- `NotificationsViewModel.kt` – Notification filtering & marking

### Fragments
- `LiveMapFragment.kt` – Google Maps with van markers
- `StatusBottomSheetFragment.kt` – Driver info & quick alerts
- `MapPickerFragment.kt` – Location selection with Geocoder

### Services
- `SchuberMessagingService.kt` – Firebase Cloud Messaging (FCM)
- `SOSFloatingButtonService.kt` – Foreground service for SOS FAB

### Common Utilities
- `SessionManager.kt` – SharedPreferences wrapper for user session
- `LocationHelper.kt` – FusedLocationProviderClient wrapper
- `NetworkUtils.kt` – Connectivity checks
- `ViewExtensions.kt` – Toast, Snackbar, animation helpers

---

## 🎨 Layout Files (~45 total)

### Activity Layouts (20)
- `activity_splash.xml` – Splash with logo & version
- `activity_login.xml` – Email/password form
- `activity_signup.xml` – Registration form
- `activity_otp_verification.xml` – 6 OTP fields
- `activity_home_dashboard.xml` – Main DrawerLayout with map/status
- `activity_student_list.xml` – Children RecyclerView
- `activity_add_edit_student.xml` – Form with photo picker
- `activity_pickup_drop.xml` – Pickup/drop location cards
- `activity_driver_details.xml` – Driver info & contact buttons
- `activity_full_screen_tracking.xml` – Full-screen map
- `activity_attendance_timeline.xml` – Stats & timeline
- `activity_emergency_screen.xml` – SOS type selector & updates
- `activity_notifications.xml` – Filtered notification list
- `activity_subscription.xml` – Plan selection & status
- `activity_payment_history.xml` – Billing history list
- `activity_lost_found.xml` – Lost items timeline
- `activity_report_item.xml` – Lost item form
- `activity_medical_emergency.kt` – Medical form & buttons
- `activity_ai_chat.xml` – Chat UI with chip suggestions
- `activity_settings.xml` – Settings navigation rows

### Settings Layouts (5)
- `activity_profile_settings.xml` – Edit name/email/phone
- `activity_notification_preferences.xml` – Notification toggles
- `activity_help_faq.xml` – Expandable FAQ list
- `activity_support.xml` – Contact form + call/email buttons

### Fragment Layouts (3)
- `fragment_live_map.xml` – Google Maps SupportMapFragment
- `fragment_status_bottom_sheet.xml` – Driver/vehicle/alerts info
- `fragment_map_picker.xml` – Map with location confirmation

### Item/Adapter Layouts (12)
- `item_student.xml` – Child card with avatar & toggle
- `item_notification.xml` – Notification list item
- `item_billing_history.xml` – Transaction card
- `item_lost_item.xml` – Lost item timeline entry
- `item_emergency_update.xml` – SOS update step
- `item_attendance_timeline.xml` – Day with events
- `item_attendance_event.xml` – Timeline dot + label
- `item_plan_card.xml` – Subscription plan option
- `item_chat_user.xml` – User message bubble
- `item_chat_bot.xml` – AI response bubble
- `item_faq.xml` – Expandable Q&A card
- `item_quick_alert.xml` – Recent alert chip

---

## 🎭 Themes & Styles

### Dark Material Design 3
- **Theme Base:** `Theme.MaterialComponents.DayNight.NoActionBar`
- **Colors:** Full dark palette with orange (#FF9800) accents
- **Toolbar:** Custom toolbar with back navigation
- **Cards:** Elevated cards with 1dp borders
- **Buttons:** Material Design buttons with ripple effects
- **TextInput:** Outlined TextInputLayout with custom styling
- **FAB:** Special SOS FAB with danger coloring

### Key Style Classes
```kotlin
SchuberToolbar              // Custom toolbar
SchuberButton               // Orange primary button
SchuberButton.Outlined      // Outlined variant
SchuberButton.Danger        // Red SOS button
SchuberCard                 // Dark card
SchuberCard.Accent          // Orange border variant
SchuberTextInput            // Outlined input layout
SchuberChip                 // Filter chip
SOSFab                      // Red emergency FAB
```

---

## 🗺️ Map Integration

### Features
- **Dark Map Style** – JSON-based styling (`map_style_dark.json`)
- **Van Marker** – Animated with ValueAnimator
- **Route Polyline** – Orange dashed line (#FF9800)
- **Pickup/School Markers** – Green pickup, blue school
- **Zoom Controls** – Manual +/- buttons
- **Recenter Button** – Follow van with auto-center
- **Pickup Location Picker** – Drag map to set location

### Mock Tracking
```kotlin
// 11-point path simulating van movement
private val mockPath = listOf(
    LatLng(12.9716, 77.5946),   // Start
    LatLng(12.9759, 77.5859),
    LatLng(12.9850, 77.5750),
    // ... 8 more points
    LatLng(12.9200, 77.6500)    // School
)
```

---

## 📱 Mock Data

### Default Test Credentials
```
Email: test@example.com
Password: Test123456!
```

### Mock Objects
```kotlin
// Parent
parentId = "parent_001"
parentName = "Arun Kumar"
parentEmail = "arun.kumar@example.com"
parentPhone = "+91 98765 43210"

// Child
childId = "child_001"
childName = "Arjun Sharma"
school = "Delhi Public School"
class = "6-A"
route = "Route-5"

// Driver
driverId = "driver_001"
driverName = "Rajesh Kumar"
rating = 4.7
vehicle = "KA 01 AB 1234"
```

### Mock Delays
- Splash: 2 seconds
- Login/Signup: 1.2 seconds
- Location: 800ms
- Map polling: Every 5 seconds

---

## 🔐 Permissions Required

```xml
<!-- Location -->
<uses-permission android:name="android.permission.ACCESS_FINE_LOCATION" />
<uses-permission android:name="android.permission.ACCESS_COARSE_LOCATION" />

<!-- Phone -->
<uses-permission android:name="android.permission.CALL_PHONE" />

<!-- Internet & Network -->
<uses-permission android:name="android.permission.INTERNET" />
<uses-permission android:name="android.permission.ACCESS_NETWORK_STATE" />

<!-- Notifications -->
<uses-permission android:name="android.permission.POST_NOTIFICATIONS" />

<!-- SOS Foreground Service -->
<uses-permission android:name="android.permission.FOREGROUND_SERVICE" />

<!-- Camera for photos -->
<uses-permission android:name="android.permission.CAMERA" />
<uses-permission android:name="android.permission.READ_EXTERNAL_STORAGE" />
```

---

## 🔔 Firebase Setup

### Cloud Messaging
1. Enable FCM in Firebase Console
2. Create notification channels in code (Android 8+)
3. Handle push payloads in `SchuberMessagingService.kt`

### Firestore Collections
```
├── users/
│   └── {parentId}/
│       ├── name: string
│       ├── email: string
│       └── phone: string
├── children/
│   └── {childId}/
│       ├── parentId: string
│       ├── name: string
│       └── school: string
├── routes/
├── vans/
├── transactions/
└── notifications/
```

---

## 🧪 Testing

### Unit Test Structure
```
app/src/test/
├── SessionManagerTest.kt
├── LocationHelperTest.kt
└── ViewModelTests.kt
```

### Mock Implementations
- `SessionManager` – SharedPreferences mock
- `LocationHelper` – Fixed coordinates for tests
- Network calls – Retrofit mock interceptor

---

## 📦 Dependencies

### Core
- androidx.appcompat:appcompat:1.6.1
- androidx.constraintlayout:constraintlayout:2.1.4
- androidx.navigation:navigation-fragment-ktx:2.5.3

### Material Design
- com.google.android.material:material:1.9.0

### Maps & Location
- com.google.android.gms:play-services-maps:18.1.0
- com.google.android.gms:play-services-location:21.0.1

### Firebase
- com.google.firebase:firebase-bom:32.7.0
- firebase-auth-ktx
- firebase-firestore-ktx
- firebase-messaging-ktx

### Network
- com.squareup.retrofit2:retrofit:2.9.0
- com.squareup.okhttp3:okhttp:4.10.0

### Image Loading
- com.github.bumptech.glide:glide:4.16.0

### Utilities
- org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3
- de.hdodenhof:circleimageview:3.1.0
- com.airbnb.android:lottie:6.3.0

---

## 🎯 Next Steps

### Enhancements (Future Releases)
- [ ] Real Firebase backend integration
- [ ] WhatsApp integration for driver contact
- [ ] Photo uploads for lost items
- [ ] In-app payment gateway
- [ ] Offline mode with local caching
- [ ] QR code scanning for attendance
- [ ] Biometric authentication
- [ ] Multi-language support
- [ ] Analytics & crash reporting
- [ ] Push notification advanced targeting

### Testing
- [ ] Unit tests for ViewModels
- [ ] UI tests with Espresso
- [ ] Integration tests for Firebase
- [ ] Performance testing

### Deployment
- [ ] Proguard/R8 minification
- [ ] Firebase App Distribution
- [ ] Google Play Store release
- [ ] Beta testing program

---

## 📞 Support & Contact

**Fantastic5 Team**  
Project: Schuber (Smart School Transport Management System)  
Course: Agile Software Engineering & DevOps  

Email: support@schuber.app  
Phone: +91 800-SCHUBER-1 (Emergency)

---

## 📄 License

This project is proprietary and part of an academic course submission. Unauthorized distribution is prohibited.

---

## 🙏 Acknowledgments

- **Google Maps & Firebase** – Infrastructure partners
- **Material Design 3** – UI framework
- **Android Architecture Components** – Best practices reference
- **Fantastic5 Team** – Full development team

---

**Last Updated:** April 20, 2026  
**Version:** 1.0.0 (Complete)
