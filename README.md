# AndroidVersions App

An Android application built with **Java**, **ViewBinding**, and **RecyclerView** for **Mobile App Development 1 (Assignment 2)**, showcasing 12 Android version releases from **Donut (1.6)** to **Oreo (8.0 – 8.1)**.

## Implemented Features
- **RecyclerView & LinearLayoutManager:** Vertical scrollable list of Android versions.
- **Custom Card Layout:** Built with `CardView` as root and `ConstraintLayout` inside each item, displaying the version logo (`ImageView`), code name (`TextView`), and version number (`TextView`).
- **Data Model & Adapter:** `AndroidVersion` model class paired with a custom `VersionAdapter` using `ViewBinding`.
- **Item Click Interaction:** Clicking any item displays a `Toast` message with the selected code name and version.
- **Alternating Row Colors:** Distinct background colors for even and odd rows for clear readability.
- **Sorting Feature:** Button to sort the list by code name or version number and update the `RecyclerView`.
- **Responsive Layout:** Flexible constraints in `ConstraintLayout` for different screen sizes.

## Tech Stack
- **Language:** Java
- **UI & Binding:** XML Layouts, ViewBinding, CardView, ConstraintLayout, RecyclerView
- **IDE:** Android Studio
