# 📲 PagerApp - ViewPager2 & TabLayout Demo (Kotlin)

> **An Android application demonstrating the implementation of swipeable tabs using `ViewPager2` and `TabLayout`. This app showcases how to integrate fragments with a ViewPager and customize tab labels.**

---

## 🚀 Features

- 📑 **Tabbed Navigation:** Uses `TabLayout` to display different sections or content.
- ↔️ **Swipeable Views:** Employs `ViewPager2` to allow users to swipe horizontally between fragments.
- 🧩 **Fragment Integration:**
    -   Uses multiple fragments (`FragmentOne`, `FragmentTwo`, `FragmentThree`) to display content for each tab.
    -   A custom 
`FragmentStateAdapter` (`MyPageAdapter.kt`) manages the lifecycle and supply of these fragments to the `ViewPager2`.
- 🔗 **TabLayout & ViewPager2 Synchronization:** `TabLayoutMediator` is used to link `TabLayout` with `ViewPager2`, ensuring tabs and pages stay in sync.
- 📝 **Custom Tab Labels:** Demonstrates how to set custom text for each tab.
- 📱 **Edge-to-Edge Display:** Implements edge-to-edge display for a modern look and feel.

---

## 🛠️ Tech Stack

- **Language:** Kotlin
- **UI:** XML
- **Core Components:** Android SDK (Activities, Fragments)
- **Jetpack Libraries:**
    -   `ViewPager2`: For swipeable views.
    -   `FragmentStateAdapter`: To provide fragments to `ViewPager2`.
    -   `Material Components` (`TabLayout`, `TabLayoutMediator`): For creating and managing tabs.
- **UI Elements:** `ConstraintLayout`, `ViewPager2`, `TabLayout`.

---

## 📁 Project Structure (Simplified)


'''
com.surajvanshsv.viewpagerapp/  
├── MainActivity.kt             # Main activity hosting ViewPager2 and TabLayout
├── MyPageAdapter.kt            # Custom adapter for ViewPager2
├── FragmentOne.kt              # Fragment for the first tab
├── FragmentTwo.kt              # Fragment for the second tab
├── FragmentThree.kt            # Fragment for the third tab
├── res/
│   ├── layout/
│   │   ├── activity_main.xml   # Layout for the main activity
│   │   ├── fragment_one.xml    # Layout for FragmentOne
│   │   ├── fragment_two.xml    # Layout for FragmentTwo
│   │   └── fragment_three.xml  # Layout for FragmentThree
│   └── values/                 # colors.xml, strings.xml, styles.xml
└── AndroidManifest.xml
'''



---

## ⚙️ Installation & Run

1.  **Clone this repo:**
    
'''
    git clone https://github.com/surajpsk12/PagerApp-TabLayout-Kotlin.git
    cd PagerApp-TabLayout-Kotlin
'''


2.  **Open 
in Android Studio.**

3.  **Run the app on an emulator or physical device.**

---

## ✨ Future Enhancements

*   ✅ Add more complex fragment layouts and functionalities.
*   ✅ Demonstrate dynamic addition/removal of tabs and fragments.
*   ✅ Implement different `ViewPager2.Orientation` (e.g., vertical).
*   ✅ Customize tab indicators and appearance further.
*   ✅ Use data binding or view binding in fragments.

---

## 🤝 Contribution

Pull requests are welcome! For major changes, please open an issue first to discuss what you would like to change or improve.

---

## 📜 License

MIT © 2024 [Suraj Kumar](https://github.com/surajpsk12)

---

## 🌐 Connect With Me

*   🔗 [LinkedIn - Suraj Kumar](https://www.linkedin.com/in/surajvansh12/)
*   💻 [GitHub - surajpsk12](https://github.com/surajpsk12)