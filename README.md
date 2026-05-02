# E-Commerce Android App

A native Android E-commerce application built using Kotlin and modern Android development practices.

## Features
- **Authentication**: Login and Sign Up screens.
- **Product Catalog**: Browse products using the [Fake Store API](https://fakestoreapi.com/).
- **Product Details**: View detailed information about specific products.
- **Cart Management**: Add items to the cart and review them before checkout.
- **Payment Simulation**: A mock payment screen to complete the user journey.

## Tech Stack
- **Language**: Kotlin
- **Architecture**: MVVM (Model-View-ViewModel)
- **Networking**: Retrofit2 & OkHttp3
- **Image Loading**: Glide
- **Local Persistence**: Room Database & DataStore Preferences
- **Asynchronous Programming**: Coroutines
- **Navigation**: Android Jetpack Navigation Component
- **UI**: ViewBinding, Material Design

## Project Structure
- `SplashActivity`: Initial loading screen.
- `LoginActivity` / `SignUpActivity`: User authentication flow.
- `HomeActivity`: Main product listing.
- `ProductDetailActivity`: Detailed view for individual products.
- `CartActivity`: User's shopping cart.
- `PaymentActivity`: Checkout and payment flow.

## Getting Started
1. Clone the repository.
2. Open the project in Android Studio.
3. Sync the Gradle files.
4. Build and run the app on an emulator or a physical device.

## API Integration
This application consumes the [Fake Store API](https://fakestoreapi.com/) to fetch product data (Base URL: `https://fakestoreapi.com/`). No private API keys are required to run this project.
