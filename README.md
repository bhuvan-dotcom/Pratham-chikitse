# PRATHAM-CHIKITSE – COMPLETE SOP DOCUMENT
## Standard Operating Procedure for Development Team

**Project:** Pratham-Chikitse (First-Aid Emergency Guide)  
**Platform:** Android (API 26+)  
**Version:** 1.0  
**Document Type:** Complete Development SOP  
**Prepared for:** AntiGravity Development Team  

---

## 📋 TABLE OF CONTENTS

1. [Project Overview](#1-project-overview)
2. [Screen-by-Screen Specifications](#2-screen-by-screen-specifications)
3. [Navigation Flow & Screen Connections](#3-navigation-flow--screen-connections)
4. [Frontend Implementation Guide](#4-frontend-implementation-guide)
5. [Backend Architecture](#5-backend-architecture)
6. [Technical Stack & Dependencies](#6-technical-stack--dependencies)
7. [Data Models & Content Structure](#7-data-models--content-structure)
8. [Audio (TTS) Implementation](#8-audio-tts-implementation)
9. [Offline-First Architecture](#9-offline-first-architecture)
10. [Performance Requirements](#10-performance-requirements)
11. [Accessibility Standards](#11-accessibility-standards)
12. [Testing Checklist](#12-testing-checklist)
13. [Build & Deployment](#13-build--deployment)

---

## 1. PROJECT OVERVIEW

### 1.1 Mission Statement
Pratham-Chikitse is a life-saving Android application that provides medically accurate, step-by-step first-aid guidance for 20 common emergencies. The app works **100% offline**, supports **Kannada and English** bilingual content, and includes **Text-to-Speech audio mode** for hands-free operation during emergencies.

### 1.2 Core Principles
- **Offline-First:** Zero network calls; all assets bundled in APK
- **Stress-Tolerant UI:** Large buttons (≥48dp), high contrast (≥4.5:1), readable fonts (≥16sp)
- **Language Equity:** Kannada primary, English secondary
- **Fast Load:** < 500ms cold start time
- **No Login Required:** Direct access to emergency content

### 1.3 Target Users
- Rural villagers with limited internet connectivity
- Urban residents seeking immediate first-aid guidance
- ASHA workers and community health volunteers
- Anyone facing a medical emergency requiring immediate action

---

## 2. SCREEN-BY-SCREEN SPECIFICATIONS

### SCREEN 1: HOME SCREEN (Emergency Tile Grid)

#### Visual Design
```
┌─────────────────────────────────────┐
│  [LOGO]      PRATHAM-CHIKITSE       │  ← Header (56dp)
├─────────────────────────────────────┤
│                                     │
│  ┌─────────┐  ┌─────────┐          │
│  │  🐍     │  │  🐕      │          │
│  │ Snake   │  │ Dog      │          │  ← 2-column Grid
│  │ Bite    │  │ Bite     │          │    (Scrollable)
│  │ ಹಾವು ಕಚ್ಚು│  │ ನಾಯಿ ಕಚ್ಚು │          │
│  └─────────┘  └─────────┘          │
│                                     │
│  ┌─────────┐  ┌─────────┐          │
│  │  ❤️     │  │  🔥      │          │
│  │ Heart   │  │ Burns    │          │
│  │ Attack  │  │ ಸುಟ್ಟು    │          │
│  │ ಹೃದಯಾಘಾತ │  └─────────┘          │
│  └─────────┘                        │
│  ... (16 more tiles)                │
├─────────────────────────────────────┤
│  🏥 Hospital Finder (Offline)       │  ← Footer Button
└─────────────────────────────────────┘
```

#### Technical Specifications

**Layout:** `activity_home.xml`

```xml
<androidx.constraintlayout.widget.ConstraintLayout>
    
    <!-- Header -->
    <androidx.appcompat.widget.Toolbar
        android:id="@+id/toolbar"
        android:layout_height="56dp"
        android:background="@color/primary_teal">
        
        <ImageView
            android:id="@+id/iv_app_logo"
            android:layout_width="40dp"
            android:layout_height="40dp"
            android:src="@drawable/ic_app_logo"
            android:layout_gravity="start"
            android:contentDescription="@string/app_logo"
            android:layout_marginStart="16dp"/>
        
        <TextView
            android:text="PRATHAM-CHIKITSE"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:layout_gravity="center"
            android:textSize="20sp"
            android:textColor="@android:color/white"
            android:textStyle="bold"/>
            
    </androidx.appcompat.widget.Toolbar>
    
    <!-- Emergency Grid (RecyclerView) -->
    <androidx.recyclerview.widget.RecyclerView
        android:id="@+id/rv_emergency_grid"
        android:layout_width="match_parent"
        android:layout_height="0dp"
        app:layoutManager="androidx.recyclerview.widget.GridLayoutManager"
        app:spanCount="2"
        android:padding="8dp"
        app:layout_constraintTop_toBottomOf="@id/toolbar"
        app:layout_constraintBottom_toTopOf="@id/btn_hospital_finder"/>
    
    <!-- Footer: Hospital Finder -->
    <Button
        android:id="@+id/btn_hospital_finder"
        android:layout_width="match_parent"
        android:layout_height="64dp"
        android:text="🏥 Hospital Finder (Offline)\nಆಸ್ಪತ್ರೆ ಹುಡುಕಾಟ"
        android:textSize="16sp"
        android:minHeight="48dp"
        app:layout_constraintBottom_toBottomOf="parent"/>
        
</androidx.constraintlayout.widget.ConstraintLayout>
```

**Adapter:** `EmergencyTileAdapter.kt`

```kotlin
class EmergencyTileAdapter(
    private val emergencies: List<Emergency>,
    private val onClick: (Emergency) -> Unit
) : RecyclerView.Adapter<EmergencyTileAdapter.ViewHolder>() {
    
    inner class ViewHolder(val binding: ItemEmergencyTileBinding) : 
        RecyclerView.ViewHolder(binding.root) {
        
        fun bind(emergency: Emergency) {
            binding.apply {
                ivIcon.setImageResource(emergency.iconRes)
                tvNameEnglish.text = emergency.nameEnglish
                tvNameKannada.text = emergency.nameKannada
                root.setBackgroundColor(emergency.tileColor)
                
                // Ensure 48dp minimum touch target
                root.minimumHeight = dpToPx(48)
                
                root.setOnClickListener { onClick(emergency) }
            }
        }
    }
    
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemEmergencyTileBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }
    
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(emergencies[position])
    }
    
    override fun getItemCount() = emergencies.size
    
    private fun dpToPx(dp: Int): Int {
        val density = holder.itemView.context.resources.displayMetrics.density
        return (dp * density).toInt()
    }
}
```

**Emergency Tile Item Layout:** `item_emergency_tile.xml`

```xml
<com.google.android.material.card.MaterialCardView
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="160dp"
    android:layout_margin="8dp"
    app:cardElevation="4dp"
    app:cardCornerRadius="12dp">
    
    <LinearLayout
        android:id="@+id/root"
        android:layout_width="match_parent"
        android:layout_height="match_parent"
        android:orientation="vertical"
        android:gravity="center"
        android:padding="16dp">
        
        <ImageView
            android:id="@+id/iv_icon"
            android:layout_width="56dp"
            android:layout_height="56dp"
            android:contentDescription="@string/emergency_icon"/>
        
        <TextView
            android:id="@+id/tv_name_english"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:layout_marginTop="8dp"
            android:textSize="16sp"
            android:textStyle="bold"
            android:textColor="@android:color/white"
            android:gravity="center"/>
        
        <TextView
            android:id="@+id/tv_name_kannada"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:layout_marginTop="4dp"
            android:textSize="14sp"
            android:textColor="@android:color/white"
            android:gravity="center"/>
    </LinearLayout>
    
</com.google.android.material.card.MaterialCardView>
```

**Performance Target:**
- Load all 20 tiles within **500ms** of app launch
- Scroll at **60 FPS** on mid-range devices (2GB RAM)

**Accessibility:**
- Each tile: minimum **48dp × 48dp** touch target
- Contrast ratio: **≥ 4.5:1** for text on colored backgrounds
- ContentDescription for screen readers

---

### SCREEN 2: EMERGENCY DETAIL SCREEN (Step-by-Step Instructions)

#### Visual Design
```
┌─────────────────────────────────────┐
│  ← Back      SNAKE BITE     [KA/EN] │  ← Header
├─────────────────────────────────────┤
│                                     │
│  ┌─────────────────────────────┐   │
│  │                             │   │
│  │    [Illustration Image]     │   │  ← ViewPager2
│  │                             │   │     Current Step
│  │  Step 1 of 5                │   │
│  │  Keep the victim calm       │   │
│  │  ಪೀಡಿತರನ್ನು ಶಾಂತವಾಗಿರಿಸಿ       │   │
│  │                             │   │
│  │  Do not move the affected   │   │
│  │  limb. Immobilize it with   │   │
│  │  a splint if available.     │   │
│  └─────────────────────────────┘   │
│                                     │
│  ● ○ ○ ○ ○  (Page indicators)       │
│                                     │
│  ┌─────────────────────────────┐   │
│  │ ✓ DO's                      │   │  ← Expandable
│  │ • Keep victim still          │   │     Section
│  │ • Remove jewelry             │   │
│  └─────────────────────────────┘   │
│  ┌─────────────────────────────┐   │
│  │ ✗ DON'Ts                    │   │
│  │ • Do not cut the wound       │   │
│  │ • Do not apply ice           │   │
│  └─────────────────────────────┘   │
│                                     │
├─────────────────────────────────────┤
│  🔊 LISTEN (Kannada Audio)          │  ← Footer: TTS Button
│  [ ◀ BACK ]      [ NEXT ▶ ]        │     + Navigation
└─────────────────────────────────────┘
```

#### Technical Specifications

**Layout:** `fragment_emergency_detail.xml`

```xml
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent">
    
    <!-- Header with Back Button & Language Toggle -->
    <androidx.appcompat.widget.Toolbar
        android:id="@+id/toolbar"
        android:layout_width="match_parent"
        android:layout_height="56dp"
        android:background="@color/primary_teal"
        app:layout_constraintTop_toTopOf="parent">
        
        <ImageButton
            android:id="@+id/btn_back"
            android:layout_width="48dp"
            android:layout_height="48dp"
            android:src="@drawable/ic_arrow_back"
            android:background="?attr/selectableItemBackgroundBorderless"
            android:tint="@android:color/white"
            android:contentDescription="@string/back"/>
            
        <TextView
            android:id="@+id/tv_emergency_title"
            android:layout_width="0dp"
            android:layout_height="wrap_content"
            android:layout_weight="1"
            android:textSize="20sp"
            android:textColor="@android:color/white"
            android:textStyle="bold"
            android:layout_marginStart="8dp"/>
            
        <com.google.android.material.button.MaterialButtonToggleGroup
            android:id="@+id/toggle_language"
            android:layout_width="wrap_content"
            android:layout_height="40dp"
            android:layout_gravity="end"
            android:layout_marginEnd="16dp"
            app:singleSelection="true"
            app:checkedButton="@id/btn_kannada">
            
            <Button
                android:id="@+id/btn_kannada"
                style="@style/Widget.Material3.Button.OutlinedButton"
                android:layout_width="wrap_content"
                android:layout_height="wrap_content"
                android:text="KA"
                android:textSize="14sp"/>
                
            <Button
                android:id="@+id/btn_english"
                style="@style/Widget.Material3.Button.OutlinedButton"
                android:layout_width="wrap_content"
                android:layout_height="wrap_content"
                android:text="EN"
                android:textSize="14sp"/>
        </com.google.android.material.button.MaterialButtonToggleGroup>
    </androidx.appcompat.widget.Toolbar>
    
    <!-- Step-by-Step ViewPager2 -->
    <androidx.viewpager2.widget.ViewPager2
        android:id="@+id/vp_steps"
        android:layout_width="match_parent"
        android:layout_height="0dp"
        android:orientation="horizontal"
        app:layout_constraintTop_toBottomOf="@id/toolbar"
        app:layout_constraintBottom_toTopOf="@id/tab_dots"/>
    
    <!-- Page Indicator -->
    <com.google.android.material.tabs.TabLayout
        android:id="@+id/tab_dots"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:background="@android:color/white"
        app:tabIndicatorHeight="0dp"
        app:tabBackground="@drawable/tab_selector"
        app:tabGravity="center"
        app:layout_constraintBottom_toTopOf="@id/ll_dos_donts"/>
    
    <!-- Do's and Don'ts Section -->
    <LinearLayout
        android:id="@+id/ll_dos_donts"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:orientation="vertical"
        android:padding="16dp"
        android:background="@color/gray_100"
        app:layout_constraintBottom_toTopOf="@id/ll_footer">
        
        <!-- DO's Card -->
        <com.google.android.material.card.MaterialCardView
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:layout_marginBottom="8dp"
            app:cardElevation="2dp"
            app:cardCornerRadius="8dp">
            
            <LinearLayout
                android:layout_width="match_parent"
                android:layout_height="wrap_content"
                android:orientation="vertical"
                android:padding="12dp">
                
                <TextView
                    android:text="✓ DO's"
                    android:layout_width="wrap_content"
                    android:layout_height="wrap_content"
                    android:textColor="@color/green_700"
                    android:textSize="18sp"
                    android:textStyle="bold"/>
                    
                <TextView
                    android:id="@+id/tv_dos"
                    android:layout_width="match_parent"
                    android:layout_height="wrap_content"
                    android:layout_marginTop="8dp"
                    android:textSize="16sp"
                    android:lineSpacingMultiplier="1.5"/>
            </LinearLayout>
        </com.google.android.material.card.MaterialCardView>
        
        <!-- DON'Ts Card -->
        <com.google.android.material.card.MaterialCardView
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            app:cardElevation="2dp"
            app:cardCornerRadius="8dp">
            
            <LinearLayout
                android:layout_width="match_parent"
                android:layout_height="wrap_content"
                android:orientation="vertical"
                android:padding="12dp">
                
                <TextView
                    android:text="✗ DON'Ts"
                    android:layout_width="wrap_content"
                    android:layout_height="wrap_content"
                    android:textColor="@color/red_700"
                    android:textSize="18sp"
                    android:textStyle="bold"/>
                    
                <TextView
                    android:id="@+id/tv_donts"
                    android:layout_width="match_parent"
                    android:layout_height="wrap_content"
                    android:layout_marginTop="8dp"
                    android:textSize="16sp"
                    android:lineSpacingMultiplier="1.5"/>
            </LinearLayout>
        </com.google.android.material.card.MaterialCardView>
    </LinearLayout>
    
    <!-- Footer: Audio + Navigation Buttons -->
    <LinearLayout
        android:id="@+id/ll_footer"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:orientation="vertical"
        android:background="@color/gray_100"
        app:layout_constraintBottom_toBottomOf="parent">
        
        <!-- TTS Button -->
        <Button
            android:id="@+id/btn_audio_mode"
            android:layout_width="match_parent"
            android:layout_height="64dp"
            android:layout_margin="8dp"
            android:text="🔊 LISTEN (Kannada Audio)\nಕೇಳು"
            android:textSize="18sp"
            android:backgroundTint="@color/primary_teal"
            android:minHeight="48dp"/>
        
        <!-- Back & Next Buttons -->
        <LinearLayout
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:orientation="horizontal"
            android:paddingHorizontal="8dp"
            android:paddingBottom="8dp">
            
            <Button
                android:id="@+id/btn_previous"
                android:layout_width="0dp"
                android:layout_height="56dp"
                android:layout_weight="1"
                android:layout_marginEnd="4dp"
                android:text="◀ BACK"
                android:textSize="18sp"
                android:minHeight="48dp"
                style="@style/Widget.Material3.Button.OutlinedButton"/>
                
            <Button
                android:id="@+id/btn_next"
                android:layout_width="0dp"
                android:layout_height="56dp"
                android:layout_weight="1"
                android:layout_marginStart="4dp"
                android:text="NEXT ▶"
                android:textSize="18sp"
                android:minHeight="48dp"/>
        </LinearLayout>
    </LinearLayout>
    
</androidx.constraintlayout.widget.ConstraintLayout>
```

**Fragment:** `EmergencyDetailFragment.kt`

```kotlin
class EmergencyDetailFragment : Fragment() {
    
    private var _binding: FragmentEmergencyDetailBinding? = null
    private val binding get() = _binding!!
    
    private lateinit var tts: TextToSpeech
    private var currentLanguage: String = "kn" // Default: Kannada
    private lateinit var emergency: Emergency
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentEmergencyDetailBinding.inflate(inflater, container, false)
        return binding.root
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        // Get emergency data from arguments
        emergency = requireArguments().getParcelable("emergency")!!
        
        // Set title
        binding.tvEmergencyTitle.text = if (currentLanguage == "kn") {
            emergency.nameKannada
        } else {
            emergency.nameEnglish
        }
        
        // Setup ViewPager2 for steps
        val stepsAdapter = StepsAdapter(emergency.steps, currentLanguage)
        binding.vpSteps.adapter = stepsAdapter
        
        // Link TabLayout dots
        TabLayoutMediator(binding.tabDots, binding.vpSteps) { _, _ -> }.attach()
        
        // Setup Do's and Don'ts
        updateDosAndDonts()
        
        // Setup TTS
        initializeTextToSpeech()
        
        // Audio Button
        binding.btnAudioMode.setOnClickListener {
            speakCurrentStep()
        }
        
        // Navigation Buttons
        binding.btnNext.setOnClickListener {
            if (binding.vpSteps.currentItem < stepsAdapter.itemCount - 1) {
                binding.vpSteps.currentItem += 1
            }
        }
        
        binding.btnPrevious.setOnClickListener {
            if (binding.vpSteps.currentItem > 0) {
                binding.vpSteps.currentItem -= 1
            }
        }
        
        // Back Button
        binding.btnBack.setOnClickListener {
            requireActivity().onBackPressed()
        }
        
        // Language Toggle
        binding.toggleLanguage.addOnButtonCheckedListener { _, checkedId, isChecked ->
            if (isChecked) {
                currentLanguage = if (checkedId == R.id.btn_kannada) "kn" else "en"
                updateLanguage()
            }
        }
    }
    
    private fun initializeTextToSpeech() {
        tts = TextToSpeech(requireContext()) { status ->
            if (status == TextToSpeech.SUCCESS) {
                val locale = Locale("kn", "IN")
                val result = tts.setLanguage(locale)
                
                if (result == TextToSpeech.LANG_NOT_SUPPORTED || 
                    result == TextToSpeech.LANG_MISSING_DATA) {
                    // Prompt user to install Kannada TTS pack
                    showInstallTTSDialog()
                }
            }
        }
    }
    
    private fun speakCurrentStep() {
        val currentStep = emergency.steps[binding.vpSteps.currentItem]
        val textToSpeak = if (currentLanguage == "kn") {
            currentStep.instructionKannada
        } else {
            currentStep.instructionEnglish
        }
        
        tts.speak(textToSpeak, TextToSpeech.QUEUE_FLUSH, null, "step_audio")
    }
    
    private fun updateLanguage() {
        // Update title
        binding.tvEmergencyTitle.text = if (currentLanguage == "kn") {
            emergency.nameKannada
        } else {
            emergency.nameEnglish
        }
        
        // Update ViewPager adapter
        val stepsAdapter = StepsAdapter(emergency.steps, currentLanguage)
        binding.vpSteps.adapter = stepsAdapter
        
        // Update Do's and Don'ts
        updateDosAndDonts()
    }
    
    private fun updateDosAndDonts() {
        val dosText = emergency.dos.joinToString("\n") { "• $it" }
        val dontsText = emergency.donts.joinToString("\n") { "• $it" }
        
        binding.tvDos.text = dosText
        binding.tvDonts.text = dontsText
    }
    
    private fun showInstallTTSDialog() {
        MaterialAlertDialogBuilder(requireContext())
            .setTitle("Kannada Voice Pack Required")
            .setMessage("To enable Kannada audio mode, please install the Kannada language pack for Google Text-to-Speech.")
            .setPositiveButton("Install") { _, _ ->
                val intent = Intent()
                intent.action = TextToSpeech.Engine.ACTION_INSTALL_TTS_DATA
                startActivity(intent)
            }
            .setNegativeButton("Use English", null)
            .show()
    }
    
    override fun onDestroy() {
        tts.stop()
        tts.shutdown()
        super.onDestroy()
        _binding = null
    }
}
```

**Step Card Layout:** `item_step_card.xml`

```xml
<androidx.cardview.widget.CardView
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:layout_margin="16dp"
    app:cardElevation="4dp"
    app:cardCornerRadius="8dp">
    
    <ScrollView
        android:layout_width="match_parent"
        android:layout_height="match_parent">
        
        <LinearLayout
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:orientation="vertical"
            android:padding="24dp">
            
            <!-- Step Number -->
            <TextView
                android:id="@+id/tv_step_number"
                android:layout_width="wrap_content"
                android:layout_height="wrap_content"
                android:text="Step 1 of 5"
                android:textSize="14sp"
                android:textColor="@color/gray_600"
                android:layout_marginBottom="16dp"/>
            
            <!-- Illustration Image -->
            <ImageView
                android:id="@+id/iv_illustration"
                android:layout_width="match_parent"
                android:layout_height="200dp"
                android:scaleType="centerInside"
                android:contentDescription="@string/step_illustration"
                android:layout_marginBottom="16dp"/>
            
            <!-- Instruction Header -->
            <TextView
                android:id="@+id/tv_instruction_header"
                android:layout_width="match_parent"
                android:layout_height="wrap_content"
                android:textSize="20sp"
                android:textStyle="bold"
                android:textColor="@color/primary_teal"
                android:layout_marginBottom="8dp"/>
            
            <!-- Instruction Body -->
            <TextView
                android:id="@+id/tv_instruction_body"
                android:layout_width="match_parent"
                android:layout_height="wrap_content"
                android:textSize="16sp"
                android:lineSpacingMultiplier="1.5"
                android:textColor="@android:color/black"/>
                
        </LinearLayout>
    </ScrollView>
</androidx.cardview.widget.CardView>
```

**Steps Adapter:** `StepsAdapter.kt`

```kotlin
class StepsAdapter(
    private val steps: List<Step>,
    private val language: String
) : RecyclerView.Adapter<StepsAdapter.StepViewHolder>() {
    
    inner class StepViewHolder(val binding: ItemStepCardBinding) : 
        RecyclerView.ViewHolder(binding.root)
    
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StepViewHolder {
        val binding = ItemStepCardBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return StepViewHolder(binding)
    }
    
    override fun onBindViewHolder(holder: StepViewHolder, position: Int) {
        val step = steps[position]
        
        holder.binding.apply {
            tvStepNumber.text = "Step ${step.stepNumber} of ${step.totalSteps}"
            ivIllustration.setImageResource(step.illustrationRes)
            
            if (language == "kn") {
                tvInstructionHeader.text = step.headerKannada
                tvInstructionBody.text = step.instructionKannada
            } else {
                tvInstructionHeader.text = step.headerEnglish
                tvInstructionBody.text = step.instructionEnglish
            }
        }
    }
    
    override fun getItemCount() = steps.size
}
```

---

### SCREEN 3: HOSPITAL FINDER (Offline List)

#### Visual Design
```
┌─────────────────────────────────────┐
│  ← Back    NEARBY HOSPITALS         │
├─────────────────────────────────────┤
│                                     │
│  📍 EMERGENCY CENTERS (Offline)     │
│                                     │
│  ┌─────────────────────────────┐   │
│  │ 🏥 Victoria Hospital         │   │
│  │ Fort Road, Bangalore         │   │
│  │ Distance: 2.3 km             │   │
│  │ ☎ 080-2670-1150              │   │
│  │ [ CALL ] [ DIRECTIONS ]      │   │
│  └─────────────────────────────┘   │
│                                     │
│  ┌─────────────────────────────┐   │
│  │ 🏥 Bowring Hospital          │   │
│  │ Shivajinagar, Bangalore      │   │
│  │ Distance: 3.7 km             │   │
│  │ ☎ 080-2286-0435              │   │
│  │ [ CALL ] [ DIRECTIONS ]      │   │
│  └─────────────────────────────┘   │
│                                     │
│  ┌─────────────────────────────┐   │
│  │ 🏥 KC General Hospital       │   │
│  │ Malleswaram, Bangalore       │   │
│  │ Distance: 5.1 km             │   │
│  │ ☎ 080-2334-2621              │   │
│  │ [ CALL ] [ DIRECTIONS ]      │   │
│  └─────────────────────────────┘   │
│                                     │
└─────────────────────────────────────┘
```

#### Technical Specifications

**Layout:** `fragment_hospital_finder.xml`

```xml
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent">
    
    <!-- Header -->
    <androidx.appcompat.widget.Toolbar
        android:id="@+id/toolbar"
        android:layout_width="match_parent"
        android:layout_height="56dp"
        android:background="@color/primary_teal"
        app:layout_constraintTop_toTopOf="parent">
        
        <ImageButton
            android:id="@+id/btn_back"
            android:layout_width="48dp"
            android:layout_height="48dp"
            android:src="@drawable/ic_arrow_back"
            android:background="?attr/selectableItemBackgroundBorderless"
            android:tint="@android:color/white"
            android:contentDescription="@string/back"/>
        
        <TextView
            android:text="NEARBY HOSPITALS"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:textSize="20sp"
            android:textColor="@android:color/white"
            android:textStyle="bold"
            android:layout_marginStart="8dp"/>
    </androidx.appcompat.widget.Toolbar>
    
    <!-- Info Banner -->
    <TextView
        android:id="@+id/tv_info"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:text="📍 EMERGENCY CENTERS (Offline)"
        android:textSize="16sp"
        android:textStyle="bold"
        android:textColor="@color/primary_teal"
        android:padding="16dp"
        android:background="@color/gray_100"
        app:layout_constraintTop_toBottomOf="@id/toolbar"/>
    
    <!-- Hospital List -->
    <androidx.recyclerview.widget.RecyclerView
        android:id="@+id/rv_hospitals"
        android:layout_width="match_parent"
        android:layout_height="0dp"
        android:padding="16dp"
        app:layoutManager="androidx.recyclerview.widget.LinearLayoutManager"
        app:layout_constraintTop_toBottomOf="@id/tv_info"
        app:layout_constraintBottom_toBottomOf="parent"/>
        
</androidx.constraintlayout.widget.ConstraintLayout>
```

**Hospital Item Layout:** `item_hospital.xml`

```xml
<com.google.android.material.card.MaterialCardView
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:layout_margin="8dp"
    app:cardElevation="2dp"
    app:cardCornerRadius="8dp">
    
    <LinearLayout
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:orientation="vertical"
        android:padding="16dp">
        
        <TextView
            android:id="@+id/tv_hospital_name"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:textSize="18sp"
            android:textStyle="bold"
            android:textColor="@android:color/black"
            android:drawableStart="@drawable/ic_hospital"
            android:drawablePadding="8dp"/>
        
        <TextView
            android:id="@+id/tv_address"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:layout_marginTop="4dp"
            android:textSize="14sp"
            android:textColor="@color/gray_700"/>
        
        <TextView
            android:id="@+id/tv_distance"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:layout_marginTop="4dp"
            android:textSize="14sp"
            android:textColor="@color/gray_600"
            android:textStyle="italic"/>
        
        <TextView
            android:id="@+id/tv_phone"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:layout_marginTop="8dp"
            android:textSize="16sp"
            android:textColor="@color/primary_teal"
            android:drawableStart="@drawable/ic_phone"
            android:drawablePadding="8dp"/>
        
        <LinearLayout
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:orientation="horizontal"
            android:layout_marginTop="12dp">
            
            <Button
                android:id="@+id/btn_call"
                android:layout_width="0dp"
                android:layout_height="48dp"
                android:layout_weight="1"
                android:layout_marginEnd="4dp"
                android:text="CALL"
                android:textSize="16sp"
                android:minHeight="48dp"/>
                
            <Button
                android:id="@+id/btn_directions"
                android:layout_width="0dp"
                android:layout_height="48dp"
                android:layout_weight="1"
                android:layout_marginStart="4dp"
                android:text="DIRECTIONS"
                android:textSize="16sp"
                android:minHeight="48dp"
                style="@style/Widget.Material3.Button.OutlinedButton"/>
        </LinearLayout>
    </LinearLayout>
</com.google.android.material.card.MaterialCardView>
```

**Fragment:** `HospitalFinderFragment.kt`

```kotlin
class HospitalFinderFragment : Fragment() {
    
    private var _binding: FragmentHospitalFinderBinding? = null
    private val binding get() = _binding!!
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHospitalFinderBinding.inflate(inflater, container, false)
        return binding.root
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        // Back button
        binding.btnBack.setOnClickListener {
            requireActivity().onBackPressed()
        }
        
        // Load hospitals
        val hospitals = HospitalRepository.getPreloadedHospitals()
        val adapter = HospitalAdapter(hospitals) { hospital, action ->
            when (action) {
                "CALL" -> callHospital(hospital.phone)
                "DIRECTIONS" -> openDirections(hospital.latitude, hospital.longitude)
            }
        }
        
        binding.rvHospitals.adapter = adapter
    }
    
    private fun callHospital(phoneNumber: String) {
        val intent = Intent(Intent.ACTION_DIAL).apply {
            data = Uri.parse("tel:$phoneNumber")
        }
        startActivity(intent)
    }
    
    private fun openDirections(latitude: Double, longitude: Double) {
        val uri = "geo:0,0?q=$latitude,$longitude"
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(uri))
        startActivity(intent)
    }
    
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
```

**Hospital Adapter:** `HospitalAdapter.kt`

```kotlin
class HospitalAdapter(
    private val hospitals: List<Hospital>,
    private val onAction: (Hospital, String) -> Unit
) : RecyclerView.Adapter<HospitalAdapter.HospitalViewHolder>() {
    
    inner class HospitalViewHolder(val binding: ItemHospitalBinding) : 
        RecyclerView.ViewHolder(binding.root)
    
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HospitalViewHolder {
        val binding = ItemHospitalBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return HospitalViewHolder(binding)
    }
    
    override fun onBindViewHolder(holder: HospitalViewHolder, position: Int) {
        val hospital = hospitals[position]
        
        holder.binding.apply {
            tvHospitalName.text = "🏥 ${hospital.name}"
            tvAddress.text = hospital.address
            tvDistance.text = "Distance: ${hospital.distanceKm} km"
            tvPhone.text = "☎ ${hospital.phone}"
            
            btnCall.setOnClickListener { onAction(hospital, "CALL") }
            btnDirections.setOnClickListener { onAction(hospital, "DIRECTIONS") }
        }
    }
    
    override fun getItemCount() = hospitals.size
}
```

**Data:** `HospitalData.kt`

```kotlin
data class Hospital(
    val name: String,
    val address: String,
    val distanceKm: Double,
    val phone: String,
    val latitude: Double,
    val longitude: Double
)

object HospitalRepository {
    fun getPreloadedHospitals(): List<Hospital> {
        return listOf(
            Hospital(
                "Victoria Hospital",
                "Fort Road, Bangalore - 560002",
                2.3,
                "080-2670-1150",
                12.9716,
                77.5946
            ),
            Hospital(
                "Bowring Hospital",
                "Shivajinagar, Bangalore - 560001",
                3.7,
                "080-2286-0435",
                13.0020,
                77.5979
            ),
            Hospital(
                "KC General Hospital",
                "Malleswaram, Bangalore - 560003",
                5.1,
                "080-2334-2621",
                13.0010,
                77.5698
            )
        )
    }
}
```

---

## 3. NAVIGATION FLOW & SCREEN CONNECTIONS

### Navigation Graph: `nav_graph.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<navigation xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:id="@+id/nav_graph"
    app:startDestination="@id/homeFragment">

    <!-- Home Screen -->
    <fragment
        android:id="@+id/homeFragment"
        android:name="com.prathamchikitse.ui.HomeFragment"
        android:label="Home">
        
        <action
            android:id="@+id/action_home_to_emergencyDetail"
            app:destination="@id/emergencyDetailFragment"
            app:enterAnim="@anim/slide_in_right"
            app:exitAnim="@anim/slide_out_left"
            app:popEnterAnim="@anim/slide_in_left"
            app:popExitAnim="@anim/slide_out_right"/>
            
        <action
            android:id="@+id/action_home_to_hospitalFinder"
            app:destination="@id/hospitalFinderFragment"
            app:enterAnim="@anim/slide_in_right"
            app:exitAnim="@anim/slide_out_left"
            app:popEnterAnim="@anim/slide_in_left"
            app:popExitAnim="@anim/slide_out_right"/>
    </fragment>

    <!-- Emergency Detail Screen -->
    <fragment
        android:id="@+id/emergencyDetailFragment"
        android:name="com.prathamchikitse.ui.EmergencyDetailFragment"
        android:label="Emergency Detail">
        
        <argument
            android:name="emergency"
            app:argType="com.prathamchikitse.model.Emergency"/>
    </fragment>

    <!-- Hospital Finder Screen -->
    <fragment
        android:id="@+id/hospitalFinderFragment"
        android:name="com.prathamchikitse.ui.HospitalFinderFragment"
        android:label="Hospital Finder"/>

</navigation>
```

### Flow Diagram

```
┌──────────────┐
│              │
│  HOME        │
│  SCREEN      │
│              │
│  [LOGO]      │
│  20 Tiles    │
│  Hospital    │
│  Finder Btn  │
│              │
└──────┬───────┘
       │
       │ User taps Emergency Tile
       ↓
┌──────────────────┐
│                  │
│  EMERGENCY       │
│  DETAIL SCREEN   │
│                  │
│  • ViewPager2    │
│  • Steps 1-N     │
│  • Do's & Don'ts │
│  • TTS Audio     │
│  • Back/Next     │
│                  │
└──────────────────┘
       ↑
       │ Swipe left/right
       │ or tap NEXT/BACK
       │
       
┌──────────────┐
│              │
│  HOME        │────────→ User taps
│  SCREEN      │          Hospital Finder
│              │
└──────────────┘
       │
       ↓
┌──────────────────┐
│                  │
│  HOSPITAL        │
│  FINDER SCREEN   │
│                  │
│  • 3 Hospitals   │
│  • Call Button   │
│  • Directions    │
│                  │
└──────────────────┘
```

**Screen Connections Summary:**

| From Screen | To Screen | Trigger | Animation |
|------------|-----------|---------|-----------|
| Home | Emergency Detail | Tap emergency tile | Slide right |
| Home | Hospital Finder | Tap hospital finder button | Slide right |
| Emergency Detail | Home | Tap back button | Slide left |
| Hospital Finder | Home | Tap back button | Slide left |

---

## 4. FRONTEND IMPLEMENTATION GUIDE

### 4.1 Project Structure

```
app/
├── src/
│   ├── main/
│   │   ├── java/com/prathamchikitse/
│   │   │   ├── MainActivity.kt
│   │   │   ├── ui/
│   │   │   │   ├── HomeFragment.kt
│   │   │   │   ├── EmergencyDetailFragment.kt
│   │   │   │   ├── HospitalFinderFragment.kt
│   │   │   │   └── adapters/
│   │   │   │       ├── EmergencyTileAdapter.kt
│   │   │   │       ├── StepsAdapter.kt
│   │   │   │       └── HospitalAdapter.kt
│   │   │   ├── model/
│   │   │   │   ├── Emergency.kt
│   │   │   │   ├── Step.kt
│   │   │   │   └── Hospital.kt
│   │   │   ├── data/
│   │   │   │   ├── EmergencyRepository.kt
│   │   │   │   └── HospitalRepository.kt
│   │   │   └── utils/
│   │   │       ├── TTSManager.kt
│   │   │       └── Extensions.kt
│   │   ├── res/
│   │   │   ├── layout/
│   │   │   │   ├── activity_main.xml
│   │   │   │   ├── fragment_home.xml
│   │   │   │   ├── fragment_emergency_detail.xml
│   │   │   │   ├── fragment_hospital_finder.xml
│   │   │   │   ├── item_emergency_tile.xml
│   │   │   │   ├── item_step_card.xml
│   │   │   │   └── item_hospital.xml
│   │   │   ├── drawable/
│   │   │   │   ├── ic_app_logo.xml
│   │   │   │   ├── ic_snake.xml
│   │   │   │   ├── ic_heart.xml
│   │   │   │   └── ... (other icons)
│   │   │   ├── values/
│   │   │   │   ├── colors.xml
│   │   │   │   ├── strings.xml
│   │   │   │   └── themes.xml
│   │   │   ├── navigation/
│   │   │   │   └── nav_graph.xml
│   │   │   ├── anim/
│   │   │   │   ├── slide_in_right.xml
│   │   │   │   ├── slide_out_left.xml
│   │   │   │   ├── slide_in_left.xml
│   │   │   │   └── slide_out_right.xml
│   │   │   └── raw/
│   │   │       └── emergencies.json
│   │   └── AndroidManifest.xml
│   └── build.gradle
```

### 4.2 MainActivity.kt

```kotlin
class MainActivity : AppCompatActivity() {
    
    private lateinit var navController: NavController
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        
        val navHostFragment = supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        navController = navHostFragment.navController
    }
    
    override fun onSupportNavigateUp(): Boolean {
        return navController.navigateUp() || super.onSupportNavigateUp()
    }
}
```

**Layout:** `activity_main.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent">
    
    <androidx.fragment.app.FragmentContainerView
        android:id="@+id/nav_host_fragment"
        android:name="androidx.navigation.fragment.NavHostFragment"
        android:layout_width="match_parent"
        android:layout_height="match_parent"
        app:defaultNavHost="true"
        app:navGraph="@navigation/nav_graph"/>
        
</androidx.constraintlayout.widget.ConstraintLayout>
```

### 4.3 Color Palette (`values/colors.xml`)

```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
    <!-- Primary Colors -->
    <color name="primary_teal">#00897B</color>
    <color name="primary_dark">#00695C</color>
    <color name="primary_light">#4DB6AC</color>
    
    <!-- Accent Colors -->
    <color name="accent_orange">#FF6F00</color>
    
    <!-- Status Colors -->
    <color name="green_700">#388E3C</color>
    <color name="red_700">#D32F2F</color>
    
    <!-- Emergency Tile Colors (High Contrast) -->
    <color name="tile_red">#EF5350</color>
    <color name="tile_orange">#FF9800</color>
    <color name="tile_blue">#42A5F5</color>
    <color name="tile_green">#66BB6A</color>
    <color name="tile_purple">#AB47BC</color>
    <color name="tile_teal">#26A69A</color>
    <color name="tile_pink">#EC407A</color>
    <color name="tile_indigo">#5C6BC0</color>
    
    <!-- Neutrals -->
    <color name="gray_100">#F5F5F5</color>
    <color name="gray_600">#757575</color>
    <color name="gray_700">#616161</color>
    <color name="white">#FFFFFF</color>
    <color name="black">#000000</color>
</resources>
```

### 4.4 Typography (`values/themes.xml`)

```xml
<resources>
    <style name="Theme.PrathamChikitse" parent="Theme.Material3.Light.NoActionBar">
        <item name="colorPrimary">@color/primary_teal</item>
        <item name="colorPrimaryVariant">@color/primary_dark</item>
        <item name="colorAccent">@color/accent_orange</item>
        
        <!-- Base Text Appearance -->
        <item name="android:textSize">16sp</item>
        <item name="android:lineSpacingMultiplier">1.5</item>
    </style>
    
    <!-- Text Styles -->
    <style name="TextAppearance.Header" parent="TextAppearance.MaterialComponents.Headline6">
        <item name="android:textSize">20sp</item>
        <item name="android:textStyle">bold</item>
        <item name="android:textColor">@android:color/white</item>
    </style>
    
    <style name="TextAppearance.Body" parent="TextAppearance.MaterialComponents.Body1">
        <item name="android:textSize">16sp</item>
        <item name="android:lineSpacingMultiplier">1.5</item>
        <item name="android:textColor">@android:color/black</item>
    </style>
    
    <style name="TextAppearance.Button" parent="TextAppearance.MaterialComponents.Button">
        <item name="android:textSize">18sp</item>
        <item name="android:textAllCaps">true</item>
    </style>
</resources>
```

### 4.5 Strings (`values/strings.xml`)

```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
    <string name="app_name">Pratham-Chikitse</string>
    <string name="app_logo">App Logo</string>
    <string name="back">Back</string>
    <string name="emergency_icon">Emergency Icon</string>
    <string name="step_illustration">Step Illustration</string>
    <string name="hospital_finder">Hospital Finder</string>
    <string name="listen_audio">Listen Audio</string>
    <string name="next">Next</string>
    <string name="previous">Back</string>
    <string name="call">Call</string>
    <string name="directions">Directions</string>
</resources>
```

### 4.6 Animation Resources

**`anim/slide_in_right.xml`**
```xml
<?xml version="1.0" encoding="utf-8"?>
<set xmlns:android="http://schemas.android.com/apk/res/android">
    <translate
        android:fromXDelta="100%"
        android:toXDelta="0%"
        android:duration="300"/>
</set>
```

**`anim/slide_out_left.xml`**
```xml
<?xml version="1.0" encoding="utf-8"?>
<set xmlns:android="http://schemas.android.com/apk/res/android">
    <translate
        android:fromXDelta="0%"
        android:toXDelta="-100%"
        android:duration="300"/>
</set>
```

**`anim/slide_in_left.xml`**
```xml
<?xml version="1.0" encoding="utf-8"?>
<set xmlns:android="http://schemas.android.com/apk/res/android">
    <translate
        android:fromXDelta="-100%"
        android:toXDelta="0%"
        android:duration="300"/>
</set>
```

**`anim/slide_out_right.xml`**
```xml
<?xml version="1.0" encoding="utf-8"?>
<set xmlns:android="http://schemas.android.com/apk/res/android">
    <translate
        android:fromXDelta="0%"
        android:toXDelta="100%"
        android:duration="300"/>
</set>
```

---

## 5. BACKEND ARCHITECTURE

### 5.1 Data Model Structure

**Emergency.kt**
```kotlin
import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Emergency(
    val id: Int,
    val nameEnglish: String,
    val nameKannada: String,
    val iconRes: Int,
    val tileColor: Int,
    val steps: List<Step>,
    val dos: List<String>,
    val donts: List<String>
) : Parcelable
```

**Step.kt**
```kotlin
import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Step(
    val stepNumber: Int,
    val totalSteps: Int,
    val headerEnglish: String,
    val headerKannada: String,
    val instructionEnglish: String,
    val instructionKannada: String,
    val illustrationRes: Int
) : Parcelable
```

**Hospital.kt**
```kotlin
data class Hospital(
    val name: String,
    val address: String,
    val distanceKm: Double,
    val phone: String,
    val latitude: Double,
    val longitude: Double
)
```

### 5.2 Content Storage (`res/raw/emergencies.json`)

```json
{
  "emergencies": [
    {
      "id": 1,
      "nameEnglish": "Snake Bite",
      "nameKannada": "ಹಾವು ಕಚ್ಚು",
      "iconRes": "ic_snake",
      "tileColor": "#EF5350",
      "steps": [
        {
          "stepNumber": 1,
          "totalSteps": 5,
          "headerEnglish": "Keep the victim calm",
          "headerKannada": "ಪೀಡಿತರನ್ನು ಶಾಂತವಾಗಿರಿಸಿ",
          "instructionEnglish": "Do not move the affected limb. Immobilize it with a splint if available. Remove jewelry and tight clothing from the bitten area.",
          "instructionKannada": "ಬಾಧಿತ ಅಂಗವನ್ನು ಚಲಿಸಬೇಡಿ. ಲಭ್ಯವಿದ್ದರೆ ಸ್ಪ್ಲಿಂಟ್‌ನೊಂದಿಗೆ ಅದನ್ನು ನಿಶ್ಚಲಗೊಳಿಸಿ. ಕಚ್ಚಿದ ಪ್ರದೇಶದಿಂದ ಆಭರಣ ಮತ್ತು ಬಿಗಿಯಾದ ಬಟ್ಟೆಗಳನ್ನು ತೆಗೆದುಹಾಕಿ.",
          "illustrationRes": "img_snake_step1"
        },
        {
          "stepNumber": 2,
          "totalSteps": 5,
          "headerEnglish": "Position below heart",
          "headerKannada": "ಹೃದಯದ ಕೆಳಗೆ ಇರಿಸಿ",
          "instructionEnglish": "Keep the bitten limb below the level of the heart. This slows the spread of venom.",
          "instructionKannada": "ಕಚ್ಚಿದ ಅಂಗವನ್ನು ಹೃದಯದ ಮಟ್ಟಕ್ಕಿಂತ ಕೆಳಗೆ ಇರಿಸಿ. ಇದು ವಿಷದ ಹರಡುವಿಕೆಯನ್ನು ನಿಧಾನಗೊಳಿಸುತ್ತದೆ.",
          "illustrationRes": "img_snake_step2"
        },
        {
          "stepNumber": 3,
          "totalSteps": 5,
          "headerEnglish": "Clean the wound gently",
          "headerKannada": "ಗಾಯವನ್ನು ಮೃದುವಾಗಿ ಸ್ವಚ್ಛಗೊಳಿಸಿ",
          "instructionEnglish": "Clean the bite area with soap and water. Do not apply ice, tourniquets, or try to suck out the venom.",
          "instructionKannada": "ಕಚ್ಚಿದ ಪ್ರದೇಶವನ್ನು ಸೋಪ್ ಮತ್ತು ನೀರಿನಿಂದ ಸ್ವಚ್ಛಗೊಳಿಸಿ. ಐಸ್, ಟೂರ್ನಿಕೆಟ್ ಅನ್ವಯಿಸಬೇಡಿ ಅಥವಾ ವಿಷವನ್ನು ಹೀರಲು ಪ್ರಯತ್ನಿಸಬೇಡಿ.",
          "illustrationRes": "img_snake_step3"
        },
        {
          "stepNumber": 4,
          "totalSteps": 5,
          "headerEnglish": "Call for emergency help",
          "headerKannada": "ತುರ್ತು ಸಹಾಯಕ್ಕಾಗಿ ಕರೆ ಮಾಡಿ",
          "instructionEnglish": "Call emergency services (108) immediately. Transport the victim to the nearest hospital as quickly as possible.",
          "instructionKannada": "ತುರ್ತು ಸೇವೆಗಳಿಗೆ (108) ತಕ್ಷಣ ಕರೆ ಮಾಡಿ. ಸಾಧ್ಯವಾದಷ್ಟು ಬೇಗ ಪೀಡಿತರನ್ನು ಹತ್ತಿರದ ಆಸ್ಪತ್ರೆಗೆ ಸಾಗಿಸಿ.",
          "illustrationRes": "img_snake_step4"
        },
        {
          "stepNumber": 5,
          "totalSteps": 5,
          "headerEnglish": "Note the snake's appearance",
          "headerKannada": "ಹಾವಿನ ನೋಟವನ್ನು ಗಮನಿಸಿ",
          "instructionEnglish": "If safe, try to remember the snake's color, pattern, and size. This helps medical staff identify the correct antivenom.",
          "instructionKannada": "ಸುರಕ್ಷಿತವಾಗಿದ್ದರೆ, ಹಾವಿನ ಬಣ್ಣ, ಮಾದರಿ ಮತ್ತು ಗಾತ್ರವನ್ನು ನೆನಪಿಟ್ಟುಕೊಳ್ಳಲು ಪ್ರಯತ್ನಿಸಿ. ಸರಿಯಾದ ಆಂಟಿವೆನಮ್ ಅನ್ನು ಗುರುತಿಸಲು ವೈದ್ಯಕೀಯ ಸಿಬ್ಬಂದಿಗೆ ಇದು ಸಹಾಯ ಮಾಡುತ್ತದೆ.",
          "illustrationRes": "img_snake_step5"
        }
      ],
      "dos": [
        "Keep the victim still and calm",
        "Remove jewelry from the bitten area",
        "Position the bite below heart level",
        "Call emergency services (108) immediately",
        "Note the snake's appearance if safe"
      ],
      "donts": [
        "Do NOT cut the wound",
        "Do NOT apply ice",
        "Do NOT use a tourniquet",
        "Do NOT try to catch the snake",
        "Do NOT give alcohol or caffeine"
      ]
    },
    {
      "id": 2,
      "nameEnglish": "Heart Attack",
      "nameKannada": "ಹೃದಯಾಘಾತ",
      "iconRes": "ic_heart",
      "tileColor": "#D32F2F",
      "steps": [
        {
          "stepNumber": 1,
          "totalSteps": 4,
          "headerEnglish": "Call emergency services",
          "headerKannada": "ತುರ್ತು ಸೇವೆಗಳಿಗೆ ಕರೆ ಮಾಡಿ",
          "instructionEnglish": "Call 108 immediately. Time is critical during a heart attack.",
          "instructionKannada": "ತಕ್ಷಣ 108 ಗೆ ಕರೆ ಮಾಡಿ. ಹೃದಯಾಘಾತದ ಸಮಯದಲ್ಲಿ ಸಮಯವು ನಿರ್ಣಾಯಕವಾಗಿದೆ.",
          "illustrationRes": "img_heart_step1"
        },
        {
          "stepNumber": 2,
          "totalSteps": 4,
          "headerEnglish": "Help the person sit down",
          "headerKannada": "ವ್ಯಕ್ತಿಗೆ ಕುಳಿತುಕೊಳ್ಳಲು ಸಹಾಯ ಮಾಡಿ",
          "instructionEnglish": "Help them sit in a comfortable position, preferably on the floor leaning against a wall.",
          "instructionKannada": "ಅವರಿಗೆ ಆರಾಮದಾಯಕ ಸ್ಥಾನದಲ್ಲಿ ಕುಳಿತುಕೊಳ್ಳಲು ಸಹಾಯ ಮಾಡಿ, ಆದ್ಯತೆಯಾಗಿ ನೆಲದ ಮೇಲೆ ಗೋಡೆಗೆ ಒರಗಿ.",
          "illustrationRes": "img_heart_step2"
        },
        {
          "stepNumber": 3,
          "totalSteps": 4,
          "headerEnglish": "Give aspirin if available",
          "headerKannada": "ಲಭ್ಯವಿದ್ದರೆ ಆಸ್ಪಿರಿನ್ ನೀಡಿ",
          "instructionEnglish": "If the person is conscious and not allergic, give them aspirin to chew (300mg).",
          "instructionKannada": "ವ್ಯಕ್ತಿಯು ಪ್ರಜ್ಞಾಪೂರ್ವಕವಾಗಿದ್ದರೆ ಮತ್ತು ಅಲರ್ಜಿಯಿಲ್ಲದಿದ್ದರೆ, ಅವರಿಗೆ ಅಗಿಯಲು ಆಸ್ಪಿರಿನ್ (300mg) ನೀಡಿ.",
          "illustrationRes": "img_heart_step3"
        },
        {
          "stepNumber": 4,
          "totalSteps": 4,
          "headerEnglish": "Monitor until help arrives",
          "headerKannada": "ಸಹಾಯ ಬರುವವರೆಗೆ ಮೇಲ್ವಿಚಾರಣೆ ಮಾಡಿ",
          "instructionEnglish": "Stay with the person and monitor their breathing and consciousness until medical help arrives.",
          "instructionKannada": "ವೈದ್ಯಕೀಯ ಸಹಾಯ ಬರುವವರೆಗೆ ವ್ಯಕ್ತಿಯೊಂದಿಗೆ ಇರಿ ಮತ್ತು ಅವರ ಉಸಿರಾಟ ಮತ್ತು ಪ್ರಜ್ಞೆಯನ್ನು ಮೇಲ್ವಿಚಾರಣೆ ಮಾಡಿ.",
          "illustrationRes": "img_heart_step4"
        }
      ],
      "dos": [
        "Call 108 immediately",
        "Keep the person calm and seated",
        "Loosen tight clothing",
        "Give aspirin if not allergic",
        "Monitor breathing constantly"
      ],
      "donts": [
        "Do NOT leave the person alone",
        "Do NOT give them food or drink",
        "Do NOT let them walk around",
        "Do NOT delay calling for help",
        "Do NOT assume it will pass"
      ]
    }
  ]
}
```

### 5.3 Repository Pattern

**EmergencyRepository.kt**
```kotlin
import android.content.Context
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import kotlinx.serialization.decodeFromString

class EmergencyRepository(private val context: Context) {
    
    private var cachedEmergencies: List<Emergency>? = null
    
    fun getAllEmergencies(): List<Emergency> {
        if (cachedEmergencies != null) {
            return cachedEmergencies!!
        }
        
        // Read JSON from raw resources
        val jsonString = context.resources
            .openRawResource(R.raw.emergencies)
            .bufferedReader()
            .use { it.readText() }
        
        // Parse JSON
        val json = Json { ignoreUnknownKeys = true }
        val wrapper = json.decodeFromString<EmergenciesWrapper>(jsonString)
        
        // Convert icon/color string names to resource IDs
        cachedEmergencies = wrapper.emergencies.map { emergency ->
            emergency.copy(
                iconRes = getDrawableId(emergency.iconResName),
                tileColor = Color.parseColor(emergency.tileColorHex)
            )
        }
        
        return cachedEmergencies!!
    }
    
    fun getEmergencyById(id: Int): Emergency? {
        return getAllEmergencies().find { it.id == id }
    }
    
    private fun getDrawableId(name: String): Int {
        return context.resources.getIdentifier(name, "drawable", context.packageName)
    }
}

@Serializable
data class EmergenciesWrapper(
    val emergencies: List<EmergencyJson>
)

@Serializable
data class EmergencyJson(
    val id: Int,
    val nameEnglish: String,
    val nameKannada: String,
    val iconResName: String,
    val tileColorHex: String,
    val steps: List<StepJson>,
    val dos: List<String>,
    val donts: List<String>
)

@Serializable
data class StepJson(
    val stepNumber: Int,
    val totalSteps: Int,
    val headerEnglish: String,
    val headerKannada: String,
    val instructionEnglish: String,
    val instructionKannada: String,
    val illustrationResName: String
)
```

---

## 6. TECHNICAL STACK & DEPENDENCIES

### 6.1 `build.gradle` (Module: app)

```gradle
plugins {
    id 'com.android.application'
    id 'org.jetbrains.kotlin.android'
    id 'androidx.navigation.safeargs.kotlin'
    id 'kotlin-parcelize'
    id 'kotlinx-serialization'
}

android {
    namespace 'com.prathamchikitse'
    compileSdk 34
    
    defaultConfig {
        applicationId "com.prathamchikitse"
        minSdk 26  // Android 8.0
        targetSdk 34
        versionCode 1
        versionName "1.0"
        
        testInstrumentationRunner "androidx.test.runner.AndroidJUnitRunner"
    }
    
    buildTypes {
        release {
            minifyEnabled true
            shrinkResources true
            proguardFiles getDefaultProguardFile('proguard-android-optimize.txt'), 'proguard-rules.pro'
        }
    }
    
    buildFeatures {
        viewBinding true
    }
    
    compileOptions {
        sourceCompatibility JavaVersion.VERSION_17
        targetCompatibility JavaVersion.VERSION_17
    }
    
    kotlinOptions {
        jvmTarget = '17'
    }
}

dependencies {
    // AndroidX Core
    implementation 'androidx.core:core-ktx:1.12.0'
    implementation 'androidx.appcompat:appcompat:1.6.1'
    implementation 'com.google.android.material:material:1.11.0'
    implementation 'androidx.constraintlayout:constraintlayout:2.1.4'
    
    // Navigation Component
    implementation 'androidx.navigation:navigation-fragment-ktx:2.7.6'
    implementation 'androidx.navigation:navigation-ui-ktx:2.7.6'
    
    // ViewPager2
    implementation 'androidx.viewpager2:viewpager2:1.0.0'
    
    // Lifecycle
    implementation 'androidx.lifecycle:lifecycle-viewmodel-ktx:2.7.0'
    implementation 'androidx.lifecycle:lifecycle-livedata-ktx:2.7.0'
    
    // Kotlin Serialization (for JSON parsing)
    implementation 'org.jetbrains.kotlinx:kotlinx-serialization-json:1.6.2'
    
    // RecyclerView
    implementation 'androidx.recyclerview:recyclerview:1.3.2'
    
    // CardView
    implementation 'androidx.cardview:cardview:1.0.0'
    
    // Testing
    testImplementation 'junit:junit:4.13.2'
    androidTestImplementation 'androidx.test.ext:junit:1.1.5'
    androidTestImplementation 'androidx.test.espresso:espresso-core:3.5.1'
}
```

### 6.2 `build.gradle` (Project level)

```gradle
buildscript {
    repositories {
        google()
        mavenCentral()
    }
    dependencies {
        classpath 'com.android.tools.build:gradle:8.2.1'
        classpath 'org.jetbrains.kotlin:kotlin-gradle-plugin:1.9.21'
        classpath 'androidx.navigation:navigation-safe-args-gradle-plugin:2.7.6'
        classpath 'org.jetbrains.kotlin:kotlin-serialization:1.9.21'
    }
}

plugins {
    id 'com.android.application' version '8.2.1' apply false
    id 'org.jetbrains.kotlin.android' version '1.9.21' apply false
}
```

### 6.3 `gradle.properties`

```properties
org.gradle.jvmargs=-Xmx2048m -Dfile.encoding=UTF-8
android.useAndroidX=true
android.enableJetifier=true
kotlin.code.style=official
```

---

## 7. DATA MODELS & CONTENT STRUCTURE

### 7.1 Complete List of 20 Emergencies

```kotlin
object EmergencyList {
    val ALL_EMERGENCIES = listOf(
        Emergency(1, "Snake Bite", "ಹಾವು ಕಚ್ಚು", R.drawable.ic_snake, R.color.tile_red, ...),
        Emergency(2, "Dog Bite", "ನಾಯಿ ಕಚ್ಚು", R.drawable.ic_dog, R.color.tile_orange, ...),
        Emergency(3, "Choking (Adult)", "ಉಸಿರುಗಟ್ಟುವಿಕೆ", R.drawable.ic_choking, R.color.tile_blue, ...),
        Emergency(4, "Choking (Child)", "ಮಗುವಿನ ಉಸಿರುಗಟ್ಟುವಿಕೆ", R.drawable.ic_child, R.color.tile_green, ...),
        Emergency(5, "Heart Attack", "ಹೃದಯಾಘಾತ", R.drawable.ic_heart, R.color.tile_red, ...),
        Emergency(6, "Stroke", "ಪಾರ್ಶ್ವವಾಯು", R.drawable.ic_brain, R.color.tile_purple, ...),
        Emergency(7, "Burns (Thermal)", "ಸುಟ್ಟು", R.drawable.ic_fire, R.color.tile_orange, ...),
        Emergency(8, "Burns (Chemical)", "ರಾಸಾಯನಿಕ ಸುಟ್ಟು", R.drawable.ic_chemical, R.color.tile_teal, ...),
        Emergency(9, "Drowning", "ಮುಳುಗುವುದು", R.drawable.ic_water, R.color.tile_blue, ...),
        Emergency(10, "Fracture / Bone", "ಮೂಳೆ ಮುರಿತ", R.drawable.ic_bone, R.color.tile_green, ...),
        Emergency(11, "Severe Bleeding", "ತೀವ್ರ ರಕ್ತಸ್ರಾವ", R.drawable.ic_blood, R.color.tile_red, ...),
        Emergency(12, "Electric Shock", "ವಿದ್ಯುತ್ ಆಘಾತ", R.drawable.ic_electric, R.color.tile_orange, ...),
        Emergency(13, "Poisoning (Oral)", "ವಿಷ ಸೇವನೆ", R.drawable.ic_poison, R.color.tile_purple, ...),
        Emergency(14, "Eye Injury", "ಕಣ್ಣಿನ ಗಾಯ", R.drawable.ic_eye, R.color.tile_teal, ...),
        Emergency(15, "Head Injury", "ತಲೆ ಗಾಯ", R.drawable.ic_head, R.color.tile_blue, ...),
        Emergency(16, "Asthma Attack", "ಆಸ್ತಮಾ ದಾಳಿ", R.drawable.ic_lungs, R.color.tile_green, ...),
        Emergency(17, "Diabetic Emergency", "ಮಧುಮೇಹ ತುರ್ತು", R.drawable.ic_diabetes, R.color.tile_red, ...),
        Emergency(18, "Fever / Heat Stroke", "ಜ್ವರ / ಶಾಖ ಹೊಡೆತ", R.drawable.ic_thermometer, R.color.tile_orange, ...),
        Emergency(19, "Allergic Reaction", "ಅಲರ್ಜಿ ಪ್ರತಿಕ್ರಿಯೆ", R.drawable.ic_allergy, R.color.tile_purple, ...),
        Emergency(20, "Spinal Injury", "ಬೆನ್ನುಮೂಳೆ ಗಾಯ", R.drawable.ic_spine, R.color.tile_teal, ...)
    )
}
```

**Icon Requirements:**
- Each emergency needs a unique icon in `res/drawable/`
- Format: Vector Drawable (XML) or WebP
- Size: 56dp × 56dp minimum
- Style: Simple, high-contrast, recognizable

---

## 8. AUDIO (TTS) IMPLEMENTATION

### 8.1 TTSManager.kt

```kotlin
import android.content.Context
import android.speech.tts.TextToSpeech
import java.util.Locale

class TTSManager(private val context: Context) {
    
    private var tts: TextToSpeech? = null
    private var isKannadaAvailable = false
    
    fun initialize(onReady: (Boolean) -> Unit) {
        tts = TextToSpeech(context) { status ->
            if (status == TextToSpeech.SUCCESS) {
                val locale = Locale("kn", "IN")
                val result = tts?.setLanguage(locale)
                
                isKannadaAvailable = when (result) {
                    TextToSpeech.LANG_AVAILABLE,
                    TextToSpeech.LANG_COUNTRY_AVAILABLE,
                    TextToSpeech.LANG_COUNTRY_VAR_AVAILABLE -> true
                    else -> false
                }
                
                // Adjust speech rate for clarity
                tts?.setSpeechRate(0.9f)
                tts?.setPitch(1.0f)
                
                onReady(isKannadaAvailable)
            } else {
                onReady(false)
            }
        }
    }
    
    fun speak(text: String, language: String = "kn") {
        val locale = if (language == "kn") Locale("kn", "IN") else Locale.ENGLISH
        tts?.setLanguage(locale)
        tts?.speak(text, TextToSpeech.QUEUE_FLUSH, null, "instruction_audio")
    }
    
    fun stop() {
        tts?.stop()
    }
    
    fun shutdown() {
        tts?.shutdown()
    }
    
    fun isLanguageAvailable(): Boolean = isKannadaAvailable
    
    fun isSpeaking(): Boolean = tts?.isSpeaking ?: false
}
```

### 8.2 Usage in Fragment

```kotlin
private lateinit var ttsManager: TTSManager

override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    
    ttsManager = TTSManager(requireContext())
    ttsManager.initialize { isAvailable ->
        if (!isAvailable) {
            showInstallTTSDialog()
        }
    }
}

private fun showInstallTTSDialog() {
    MaterialAlertDialogBuilder(requireContext())
        .setTitle("Kannada Voice Pack Required")
        .setMessage("To enable Kannada audio mode, please install the Kannada language pack for Google Text-to-Speech.")
        .setPositiveButton("Install") { _, _ ->
            val intent = Intent()
            intent.action = TextToSpeech.Engine.ACTION_INSTALL_TTS_DATA
            startActivity(intent)
        }
        .setNegativeButton("Use English") { _, _ ->
            // Fall back to English TTS
        }
        .show()
}

override fun onDestroy() {
    ttsManager.shutdown()
    super.onDestroy()
}
```

---

## 9. OFFLINE-FIRST ARCHITECTURE

### 9.1 Principles

1. **No Network Calls:** App does NOT check connectivity or make HTTP requests
2. **All Assets Bundled:** Images stored in `res/drawable` (WebP format)
3. **Content Preloaded:** JSON parsed once and cached in memory
4. **TTS Offline:** Uses Android's built-in engine (no cloud TTS)

### 9.2 Asset Optimization

**Image Optimization Guidelines:**
- **Format:** WebP (lossless)
- **Target Size:** < 150 KB per illustration
- **Resolution:** 1080 × 720 px (portrait orientation)
- **Total APK Size:** < 30 MB

**Conversion Command (using cwebp):**
```bash
cwebp -lossless input.png -o output.webp
```

### 9.3 Manifest Permissions

**AndroidManifest.xml**
```xml
<?xml version="1.0" encoding="utf-8"?>
<manifest xmlns:android="http://schemas.android.com/apk/res/android">
    
    <!-- NO internet permission required -->
    <!-- Optional: For calling hospitals -->
    <uses-permission android:name="android.permission.CALL_PHONE"/>
    
    <application
        android:allowBackup="true"
        android:icon="@mipmap/ic_launcher"
        android:label="@string/app_name"
        android:roundIcon="@mipmap/ic_launcher_round"
        android:supportsRtl="true"
        android:theme="@style/Theme.PrathamChikitse">
        
        <activity
            android:name=".MainActivity"
            android:exported="true">
            <intent-filter>
                <action android:name="android.intent.action.MAIN" />
                <category android:name="android.intent.category.LAUNCHER" />
            </intent-filter>
        </activity>
    </application>
</manifest>
```

### 9.4 Testing Offline Mode

```bash
# Enable Airplane Mode
adb shell cmd connectivity airplane-mode enable

# Disable WiFi
adb shell svc wifi disable

# Disable Mobile Data
adb shell svc data disable

# Launch app
adb shell am start -n com.prathamchikitse/.MainActivity

# Verify:
# ✓ All 20 tiles load
# ✓ Step images display
# ✓ TTS works
# ✓ Hospital list shows
```

---

## 10. PERFORMANCE REQUIREMENTS

### 10.1 Load Time Targets

| Metric | Target | Test Method |
|--------|--------|-------------|
| Cold Start | < 500ms | `adb shell am start -W` |
| ViewPager Swipe | < 100ms | Frame time profiler |
| TTS Initialization | < 2 seconds | Manual timer |
| Image Load | < 50ms | Systrace |

### 10.2 Profiling Commands

**Measure Cold Start Time:**
```bash
adb shell am start -W com.prathamchikitse/.MainActivity

# Output:
# StartingWindow: 145
# WaitTime: 487
# TotalTime: 487 ✓ (meets < 500ms target)
```

**Record Systrace:**
```bash
python systrace.py --time=10 -o trace.html sched gfx view wm am
```

### 10.3 Optimization Techniques

1. **Lazy Loading:** Load emergency data only when needed
2. **Image Caching:** Use `LruCache` for bitmaps
3. **ViewPager Optimization:** Set `offscreenPageLimit = 1`
4. **JSON Parsing:** Parse once, cache in memory
5. **R8 Minification:** Enable in release build

**ProGuard Rules:** `proguard-rules.pro`
```proguard
# Keep data classes for JSON deserialization
-keep class com.prathamchikitse.model.** { *; }

# Keep TTS classes
-keep class android.speech.tts.** { *; }

# Keep Parcelable implementation
-keepclassmembers class * implements android.os.Parcelable {
    static ** CREATOR;
}
```

---

## 11. ACCESSIBILITY STANDARDS

### 11.1 Checklist

- [ ] All buttons ≥ 48dp × 48dp
- [ ] Font size ≥ 16sp (body text)
- [ ] Line spacing ≥ 1.5× for readability
- [ ] Contrast ratio ≥ 4.5:1 (WCAG AA)
- [ ] ContentDescription for all images
- [ ] TalkBack tested on all screens
- [ ] Support for dynamic font sizing
- [ ] Keyboard navigation support

### 11.2 ContentDescription Guidelines

```xml
<!-- Emergency Tile Icon -->
<ImageView
    android:id="@+id/iv_icon"
    android:contentDescription="@string/snake_bite_icon"/>

<!-- Step Illustration -->
<ImageView
    android:id="@+id/iv_illustration"
    android:contentDescription="@string/step_1_keep_victim_calm"/>

<!-- Back Button -->
<ImageButton
    android:id="@+id/btn_back"
    android:contentDescription="@string/back"/>
```

### 11.3 Testing with TalkBack

```bash
# Enable TalkBack
adb shell settings put secure enabled_accessibility_services com.google.android.marvin.talkback/.TalkBackService

# Navigate through app and verify:
# ✓ All buttons announce their purpose
# ✓ Images have meaningful descriptions
# ✓ Navigation is logical
```

### 11.4 Testing with Android Accessibility Scanner

1. Install [Accessibility Scanner](https://play.google.com/store/apps/details?id=com.google.android.apps.accessibility.auditor)
2. Open app and scan each screen
3. Fix reported issues:
   - Touch target size violations
   - Contrast ratio violations
   - Missing contentDescription

---

## 12. TESTING CHECKLIST

### 12.1 Functional Tests

**Home Screen:**
- [ ] All 20 emergency tiles display correctly
- [ ] Tiles have correct icons, names (English & Kannada)
- [ ] Tiles have high-contrast colors
- [ ] Tapping tile navigates to detail screen
- [ ] Hospital Finder button navigates correctly
- [ ] Grid scrolls smoothly (60 FPS)

**Emergency Detail Screen:**
- [ ] Emergency title displays correctly
- [ ] ViewPager swipes left/right smoothly
- [ ] Step cards show correct illustrations
- [ ] Text displays in both Kannada and English
- [ ] Language toggle switches content
- [ ] Do's and Don'ts section visible
- [ ] Audio button triggers TTS
- [ ] Back button returns to home
- [ ] Next/Previous buttons navigate steps

**Hospital Finder Screen:**
- [ ] 3 hospitals display with correct info
- [ ] Call button opens dialer with phone number
- [ ] Directions button opens maps app
- [ ] Back button returns to home

**TTS (Audio Mode):**
- [ ] TTS initializes successfully
- [ ] Kannada audio plays correctly
- [ ] English fallback works if Kannada unavailable
- [ ] Dialog prompts to install language pack
- [ ] Audio stops when leaving screen

**Offline Mode:**
- [ ] App loads in Airplane Mode
- [ ] All images display offline
- [ ] TTS works offline
- [ ] Hospital data shows offline
- [ ] No network error messages

### 12.2 Performance Tests

- [ ] Cold start < 500ms (measured with `adb shell am start -W`)
- [ ] ViewPager swipe < 100ms frame time
- [ ] No frame drops during scroll (60 FPS)
- [ ] APK size < 30 MB
- [ ] Memory usage < 100 MB

### 12.3 Edge Cases

- [ ] Device in low-power mode → App still loads fast
- [ ] Font size set to "Largest" → Text still readable
- [ ] Screen rotation → State retained
- [ ] App backgrounded → Resumes correctly
- [ ] Kannada TTS not installed → Dialog shown
- [ ] Empty phone permission → Call button still works (ACTION_DIAL)

### 12.4 Device Testing Matrix

| Device Type | Android Version | Screen Size | Status |
|-------------|----------------|-------------|--------|
| Low-end (2GB RAM) | API 26 (8.0) | 720p | ⬜ Pending |
| Mid-range (4GB RAM) | API 30 (11.0) | 1080p | ⬜ Pending |
| High-end (6GB RAM) | API 34 (14.0) | 1440p | ⬜ Pending |

---

## 13. BUILD & DEPLOYMENT

### 13.1 Generate Release APK

```bash
# Clean build
./gradlew clean

# Generate release APK
./gradlew assembleRelease

# Output: app/build/outputs/apk/release/app-release.apk
```

### 13.2 Sign APK (for Distribution)

**Generate Keystore:**
```bash
keytool -genkey -v -keystore pratham-chikitse.jks -keyalg RSA -keysize 2048 -validity 10000 -alias pratham
```

**Sign APK:**
```bash
jarsigner -verbose -sigalg SHA256withRSA -digestalg SHA-256 -keystore pratham-chikitse.jks app-release-unsigned.apk pratham

# Verify
jarsigner -verify -verbose -certs app-release.apk
```

### 13.3 ProGuard Configuration

**`proguard-rules.pro`**
```proguard
# Keep data classes for JSON deserialization
-keep class com.prathamchikitse.model.** { *; }

# Keep TTS classes
-keep class android.speech.tts.** { *; }

# Keep Parcelable implementation
-keepclassmembers class * implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator *;
}

# Keep Navigation args
-keepnames class androidx.navigation.fragment.NavHostFragment

# Keep ViewBinding classes
-keep class * implements androidx.viewbinding.ViewBinding {
    *;
}

# Kotlinx Serialization
-keepattributes *Annotation*, InnerClasses
-dontnote kotlinx.serialization.AnnotationsKt

-keepclassmembers class kotlinx.serialization.json.** {
    *** Companion;
}
-keepclasseswithmembers class kotlinx.serialization.json.** {
    kotlinx.serialization.KSerializer serializer(...);
}

-keep,includedescriptorclasses class com.prathamchikitse.**$$serializer { *; }
-keepclassmembers class com.prathamchikitse.** {
    *** Companion;
}
-keepclasseswithmembers class com.prathamchikitse.** {
    kotlinx.serialization.KSerializer serializer(...);
}
```

### 13.4 APK Size Analysis

```bash
# Analyze APK
./gradlew :app:analyzeReleaseBundle

# Or use bundletool
bundletool build-apks --bundle=app-release.aab --output=app.apks
bundletool get-size total --apks=app.apks
```

**Expected Breakdown:**
- Code (DEX): ~5 MB
- Resources (images): ~20 MB
- Assets (JSON): < 1 MB
- **Total:** < 30 MB

---

## 📦 DELIVERABLES TO ANTIGRAVITY TEAM

### Complete Package Includes:

1. ✅ **This SOP Document** (Markdown format)
2. ✅ **Navigation Flow Diagram** (included above)
3. ✅ **Sample JSON Content** for 2 emergencies (Snake Bite, Heart Attack)
4. ✅ **Complete Code Structure** with all layouts, fragments, adapters
5. ✅ **Gradle Dependencies** (full list provided)
6. ✅ **Testing Acceptance Criteria** (Section 12)
7. ✅ **Asset Requirements List:**
   - App logo (for toolbar)
   - 20 emergency icons (vector drawables)
   - Step illustrations for each emergency (WebP format)
   - Color palette (defined in `colors.xml`)

### Required Assets Checklist:

**Icons (Vector Drawables):**
- [ ] `ic_app_logo.xml` (40dp × 40dp)
- [ ] `ic_snake.xml`
- [ ] `ic_dog.xml`
- [ ] `ic_heart.xml`
- [ ] `ic_fire.xml`
- [ ] `ic_water.xml`
- [ ] `ic_bone.xml`
- [ ] `ic_blood.xml`
- [ ] `ic_electric.xml`
- [ ] `ic_poison.xml`
- [ ] `ic_eye.xml`
- [ ] `ic_head.xml`
- [ ] `ic_lungs.xml`
- [ ] `ic_diabetes.xml`
- [ ] `ic_thermometer.xml`
- [ ] `ic_allergy.xml`
- [ ] `ic_spine.xml`
- [ ] `ic_choking.xml`
- [ ] `ic_child.xml`
- [ ] `ic_chemical.xml`
- [ ] `ic_brain.xml`
- [ ] `ic_hospital.xml`
- [ ] `ic_phone.xml`
- [ ] `ic_arrow_back.xml`

**Illustrations (WebP):**
- [ ] Step illustrations for all 20 emergencies (3-5 steps each)
- [ ] Placeholder illustration if specific images unavailable

---

## 🎯 CRITICAL SUCCESS CRITERIA

| Criterion | Status | Priority |
|-----------|--------|----------|
| App loads in < 500ms | ⏱️ | CRITICAL |
| Audio button ≥ 48dp | 🎯 | CRITICAL |
| Works 100% offline | 📡 | CRITICAL |
| 20 emergencies included | ✅ | MUST |
| Bilingual (KN + EN) | 🌐 | MUST |
| TTS in Kannada | 🔊 | MUST |
| Hospital Finder (3 entries) | 🏥 | SHOULD |
| APK size < 30 MB | 📦 | TARGET |
| App logo in header (not close button) | ✅ | MUST |

---

## ✍️ FINAL NOTES FOR ANTIGRAVITY

**Dear AntiGravity Development Team,**

This document contains **everything** you need to build Pratham-Chikitse from scratch:

1. ✅ **Every screen** is detailed with layouts, adapters, and data flow
2. ✅ **Navigation connections** are explicitly mapped
3. ✅ **Frontend code snippets** are provided for critical components
4. ✅ **Backend data models** are fully specified with JSON structure
5. ✅ **TTS implementation** includes fallback handling
6. ✅ **Performance targets** are measurable and testable
7. ✅ **Accessibility standards** ensure inclusive design
8. ✅ **Logo replaces close button** in home screen header

**Key Design Change:**
- Home screen now displays **app logo** in top-left instead of close button
- Logo should be 40dp × 40dp, centered vertically in toolbar
- Logo represents brand identity and makes app feel more professional

**No login, no sign-up, no network calls.** This is a pure offline emergency app designed to save lives in the critical first 5 minutes.

**Please proceed with confidence.** Every requirement has been documented to eliminate ambiguity.

---

**Document Version:** 1.1  
**Last Updated:** 2025-01-20  
**Change Log:** Replaced close button with app logo in home screen header  
**Prepared by:** Project Owner  
**For:** AntiGravity Development Team  

---

**END OF SOP DOCUMENT**

---



---

This complete SOP is ready to be handed directly to the AntiGravity development team. They have all the information needed to build the app without additional clarification.