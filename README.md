# Glide App

Android image app built with **Kotlin** in **Android Studio** with the use of **XML** and the **Glide** library

Every time the user taps a button, a new random picture is downloaded from the internet and shown on screen. A switch lets the user choose whether the picture is displayed as a square or cropped into a circle, through a clean single-screen interface.

## Why

> Kotlin project developed in Android Studio to practice:
>
> - Adding an **external library** to the project as a dependency in `build.gradle.kts` (**Glide 4.16.0**)
> - **Loading images from a URL** into an **ImageView** with Glide: `with()`, `load()` and `into()`
> - Showing a **placeholder** while the image downloads and an **error** image if it fails
> - Applying **transformations** to the image: `centerCrop()` and `circleCrop()`
> - Requesting the **INTERNET** and **ACCESS_NETWORK_STATE** permissions in the **AndroidManifest**
> - Designing the screen with **XML layouts**
> - Use of UI components: **TextView**, **ImageView**, **Button** and **Switch**
> - Defining the look of the app in resources: colours in `colors.xml`, texts in `strings.xml`, text **styles** in `style.xml` and custom **fonts** (*Nunito*)
> - Linking the views to the code with **findViewById** and handling user interaction with **click listeners**
> - Organizing the code into methods: `inicializarComponentes()`, `configurarEventos()`, `cargarNormal()` and `cargarCircle()`
> - **Version control** using Git and GitHub

## How it works

>### **Image loader** *MainActivity - Single screen*
>
>Contains a title, an **ImageView** of 300 × 300 dp, the **Cargar imagen** button and the **Modo circular** switch.
>
>When the button is tapped, the app builds the URL of a random picture from **Lorem Picsum** (`https://picsum.photos/300`), adding the current time to the address so that every tap downloads a different picture. Then it checks the state of the switch:
>
> - If **Modo circular** is off, the picture is loaded with `cargarNormal()`, which fills the square with `centerCrop()`
> - If **Modo circular** is on, the picture is loaded with `cargarCircle()`, which crops it into a circle with `circleCrop()`
>
>While the picture is downloading, Glide shows a white **placeholder**. If the download fails (for example, with no internet connection), the **ImageView** turns red.

>### **Glide**
>
>[Glide](https://github.com/bumptech/glide) is an image-loading library for Android. It downloads the picture in the background, caches it and puts it into the **ImageView**, all in a single chain of calls:
>
>```kotlin
>Glide.with(this)
>    .load(url)
>    .placeholder(ColorDrawable(Color.WHITE))
>    .error(ColorDrawable(Color.RED))
>    .circleCrop()
>    .into(imgFoto)
>```

## Layout

### Square image

![square image](app_screenshots/glide1.png)

### Circular image

![circular image](app_screenshots/glide2.png)