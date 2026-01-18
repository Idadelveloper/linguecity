# LingueCity 🌍

**Tagline:** "Don't just learn the language. Survive the city."

## 1. Executive Summary

LingueCity is a first-of-its-kind Language Survival RPG (Role-Playing Game). Unlike traditional apps like Duolingo that focus on academic vocabulary drills, LingueCity focuses on functional immersion. The app drops users into a "digital twin" of a real city (starting with Paris and Yaoundé) and challenges them to complete real-world objectives—like buying medicine, negotiating a taxi fare, or ordering food—using only the target language.

The entire experience is powered by Generative AI (xAI Grok), which creates unique scenarios, dynamic conversations, and photo-realistic visuals in real-time, ensuring no two learning sessions are ever the same.

## 2. Core Features

### A. The "QuestGen" Engine (The Brain)
Instead of static lessons, the app generates missions based on user intent.
- **Infinite Scenarios**: A user says, "I want to visit the Eiffel Tower." The engine instantly creates a multi-step mission: 1. Buy a Metro ticket at Gare du Nord. 2. Ask for directions at Trocadéro. 3. Order a crêpe.
- **Adaptive Difficulty**: Beginners get patient NPCs, while advanced users face fast-talking locals who use slang.

### B. The "Imagi-Scene" System (The Visuals)
Using xAI's image generation, the app visualizes the world in real-time.
- **Dynamic Backgrounds**: Entering a "shop" on the map generates a first-person view of that location, from a clean Paris bakery to a vibrant Yaoundé street stall.
- **Visual Context**: Users learn by seeing. Tapping on objects in the generated image (e.g., a loaf of bread) reveals its name ("Le pain") and relevant verbs.

### C. The Open-World Map (The Game Board)
Integrated with a maps SDK, the city is the game board.
- **Real Geography**: Quests take place at real coordinates.
- **Fog of War**: Users must explore and complete conversations to reveal new neighborhoods.

### D. Survival Mechanics (The Stakes)
To gamify the learning process, users manage resources:
- **Confidence Meter**: Acts as a health bar. Mistakes lower confidence.
- **Street Cred**: Points earned for using local slang or correct etiquette.
- **Inventory (Backpack)**: Users collect digital items (e.g., a bus ticket) needed for future quests.

## 3. UI/UX Design System

- **Vibe**: Cyber-Urban, Kinetic, High-Contrast. Think *Watch Dogs* meets *Duolingo*.
- **Color Palette**:
    - **Global Base**: `#121212` (Void Black)
    - **Primary Action**: `#00FF94` (Neon Mint)
    - **Regional Themes**: Paris (Metro Blue) & Yaoundé (Laterite Red).
- **Typography**:
    - **Headers**: Space Grotesk (Bold, technical)
    - **Body Text**: Inter (Clean, readable)
    - **Annotations**: Permanent Marker (Handwritten notes from the AI)

## 4. Technical Architecture

The app uses a hybrid agent stack to deliver a complex AI experience on a mobile device.

### Frontend (Android)
- **Language**: Kotlin
- **UI Framework**: Jetpack Compose
- **Maps**: Mapbox SDK for Android (3D)
- **Local Database**: Room for offline caching of missions and progress.

### Backend (The Intelligence Layer)
- **Server**: Python (FastAPI) hosting the xAI SDK.
- **AI Model**: `grok-4-1-fast`.
- **Agents**: A modular system of AI agents for mission generation, NPC roleplaying, and feedback evaluation.
- **Database**: Firebase Firestore for user progress, inventory, and chat history.
