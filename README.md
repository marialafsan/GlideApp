# Glide App

Android image app built with **Kotlin** in **Android Studio** with the use of **XML** and the **Glide** library

Every time the user taps a button, a new random picture is downloaded from the internet and shown on screen. A switch lets the user choose whether the picture is displayed as a square or cropped into a circle, through a clean single-screen interface.

## Why

> Kotlin project developed in Android Studio to practice:
>
> - The use of the library **Glide**
> - Screen design using **XML layouts**
> - Use of UI components: **TextView**, **ImageView**, **Button** and **Switch**

## How it works

>### **Image loader** *MainActivity - Single screen*
>
>Contains a title, an **ImageView**, a **button** and the **Circular Crop** switch.
>
>When the button is tapped, the app builds the URL of a random picture from **Lorem Picsum**, adding the current time to the address so that every tap downloads a different picture. Then it checks the state of the switch:
>
> - If **Modo circular** is off, the picture is loaded with `cargarNormal()`
> - If **Modo circular** is on, the picture is loaded with `cargarCircle()`, which crops it into a circle with `circleCrop()`
>
> If the download fails (for example, with no internet connection), the **ImageView** turns red.

>### **Glide**
>
>[Glide](https://github.com/bumptech/glide) is an image-loading library for Android. It downloads the picture in the background, caches it and puts it into the **ImageView**.

## Layout

### Square image

![square image](app_screenshots/glide1.png)

### Circular image

![circular image](app_screenshots/glide2.png)
