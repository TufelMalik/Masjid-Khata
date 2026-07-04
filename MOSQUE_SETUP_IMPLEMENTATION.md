# MosqueSetup Screen Implementation Guide

## Overview
This document outlines the complete implementation of the MosqueSetup screen following Jetpack Compose best practices, SOLID principles, and the project's established architecture pattern.

## Architecture Pattern: Repository → ViewModel → UI State/Event → UI

The implementation follows a clean architecture pattern with proper separation of concerns:

```
User Input (UI) 
    ↓
ViewModel (State Management & Logic)
    ↓
Repository (Data Layer) - [For future implementation]
    ↓
UI State (Immutable Data Classes)
    ↓
UI Components (Composables)
```

## File Structure

```
app/src/main/java/com/techquantum/masjidkhata/module/dashboard/
├── ui/
│   └── MosqueSetupScreen.kt          # Main screen composable
├── components/
│   ├── MosqueSetupHeader.kt          # Header with logo and title
│   └── MosqueSetupForm.kt            # Form inputs component
├── states/
│   ├── MosqueSetupUiState.kt         # Data class for UI state
│   └── MosqueSetupUiEvent.kt         # Sealed class for UI events
└── viewmodel/
    └── MosqueSetupViewModel.kt       # ViewModel with state management

app/src/main/res/values/
└── strings.xml                        # All text resources

utils/components/
├── MasjidOutlinedTextField.kt        # Common text field component
├── MasjidButton.kt                   # Common button components
├── MasjidCard.kt                     # Common card component
└── ...                               # Other shared components

theme/
├── Color.kt                          # Theme colors
├── Type.kt                           # Typography
└── Theme.kt                          # Theme definition
```

## Component Breakdown

### 1. MosqueSetupScreen.kt
**Purpose**: Main screen composable that orchestrates the UI layout

**Key Features**:
- Uses `Scaffold` with bottom button bar
- Implements `LazyVerticalGrid` for responsive layout
- Collects state from ViewModel
- Passes state and callbacks to child components
- Follows the screen-only pattern (no business logic)

**State Management**:
```kotlin
val uiState by viewModel.uiState.collectAsState()
```

### 2. MosqueSetupHeader.kt
**Purpose**: Displays the header section with logo, app title, and subtitle

**Key Features**:
- Centered circular icon background (80dp)
- Mosque icon from Material Icons
- App title in bold primary green color
- Subtitle in italic secondary text color
- Fully composable and reusable

**Design Elements**:
- Circle shape with PrimaryGreen background
- Icon size: 48dp within 80dp circle
- Uses theme colors for consistency

### 3. MosqueSetupForm.kt
**Purpose**: Contains all form input fields in a card layout

**Key Features**:
- Uses common `MasjidOutlinedTextField` component
- Four input fields:
  1. Mosque Name (required, single line)
  2. Address (required, multi-line)
  3. Committee Name (optional, single line)
  4. Contact Number (optional, single line)
- Card-based layout with 12dp radius
- Responsive spacing between fields

**Component Reusability**:
- Uses project's common `MasjidOutlinedTextField` instead of Material's `OutlinedTextField`
- Ensures design consistency across app
- Maintains uniform styling and colors

### 4. MosqueSetupViewModel.kt
**Purpose**: State management and business logic

**Responsibilities**:
- Maintains form state in `StateFlow`
- Provides update methods for each field
- Implements validation logic
- Emits UI events for success/error states
- No direct UI logic (all composition in Composables)

**State Updates**:
```kotlin
fun updateName(value: String) = _uiState.update { it.copy(name = value) }
```

**Validation**:
```kotlin
fun validateForm(): Boolean {
    val state = _uiState.value
    return state.name.isNotBlank() && state.address.isNotBlank()
}
```

### 5. MosqueSetupUiState.kt
**Purpose**: Immutable data class representing the UI state

```kotlin
data class MosqueSetupUiState(
    val name: String = "Masjid Al-Huda",
    val address: String = "Plot 12, Block 5, Gulshan-e-Iqbal, Karachi, Pakistan",
    val committeeName: String = "Anjuman-e-Islamia Committee",
    val contactNo: String = "3001234567"
)
```

**Benefits**:
- Immutable (prevents accidental mutations)
- Default values for preview and testing
- Single source of truth for UI state
- Easy to debug and trace state changes

### 6. MosqueSetupUiEvent.kt
**Purpose**: Sealed class for UI events (success, error, validation)

```kotlin
sealed class MosqueSetupUiEvent {
    data object SaveSuccess : MosqueSetupUiEvent()
    data class SaveError(val message: String) : MosqueSetupUiEvent()
    data object ValidationError : MosqueSetupUiEvent()
}
```

**Usage**: For future event handling (toasts, navigation, etc.)

## Internationalization (i18n)

All text strings come from `strings.xml`:

```xml
<!-- Mosque Setup -->
<string name="title_mosque_setup">Mosque Setup</string>
<string name="label_mosque_setup_header">Masjid ki Jankari Bharein</string>
<string name="label_field_mosque_name">Masjid ka Naam*</string>
<string name="label_field_address">Pata / Address*</string>
<string name="label_field_committee">Committee ka Naam (Optional)</string>
<string name="label_field_contact">Contact Number (Optional)</string>
<string name="btn_start_mosque">Shuru Karein</string>
```

**Implementation**:
```kotlin
Text(text = stringResource(id = R.string.label_mosque_setup_header))
```

## Theme Integration

Colors from `theme/Color.kt`:
- **PrimaryGreen** (0xFF1A6B3C): Primary button and accent colors
- **BgCream** (0xFFF5F0E8): Screen background
- **BgWhite** (0xFFFFFFFF): Card backgrounds
- **TextPrimary** (0xFF111111): Main text color
- **TextSecondary** (0xFF666666): Secondary text color

## UI/UX Features

### Pixel-Perfect Layout
- Header spacing: 20dp between sections
- Card padding: 16dp
- Form field spacing: 16dp between inputs
- Button height: 52dp
- Icon sizes: 48dp (in circle), 80dp (circle container)

### Responsive Design
- Uses `fillMaxWidth()` for full-width elements
- `LazyVerticalGrid` for flexible layout
- Proper padding and spacing
- Works on different screen sizes

### User Interaction
- Text fields provide real-time feedback
- Button click triggers form save
- Validation messages (future implementation)
- Navigation back on success

## SOLID Principles Applied

1. **Single Responsibility Principle**:
   - Each component has one clear purpose
   - Separation between Screen, Components, State, and ViewModel

2. **Open/Closed Principle**:
   - Common components are reusable and extensible
   - Easy to add new fields or features

3. **Liskov Substitution Principle**:
   - Components follow Compose conventions
   - Can be easily replaced with alternative implementations

4. **Interface Segregation Principle**:
   - Components only expose necessary parameters
   - Clean and focused APIs

5. **Dependency Inversion Principle**:
   - ViewModel depends on abstractions (StateFlow)
   - Not tightly coupled to UI framework

## Best Practices Implemented

✅ **State Management**:
- Using `StateFlow` for state management
- Unidirectional data flow
- Single source of truth

✅ **Composition**:
- Small, focused composables
- Proper use of parameters
- No side effects in composables

✅ **Performance**:
- Using `LazyVerticalGrid` for efficient rendering
- Avoiding unnecessary recompositions
- Proper use of `collectAsState()`

✅ **Accessibility**:
- Proper `contentDescription` for icons
- Text resources for all user-facing strings
- Semantic structure

✅ **Testing**:
- Composables can be tested independently
- ViewModel logic is testable
- State is predictable

## How to Use

### Adding the Screen to Navigation
```kotlin
composable<MasjidAppRoute.MosqueSetup> {
    MosqueSetupScreen(navController = navController)
}
```

### Navigating to Screen
```kotlin
navController.navigate(MasjidAppRoute.MosqueSetup)
```

### Accessing ViewModel
```kotlin
val viewModel: MosqueSetupViewModel = viewModel()
```

## Future Enhancements

1. **Data Persistence**:
   - Create `MosqueSetupRepository` interface
   - Implement with Room database
   - Inject into ViewModel

2. **Input Validation**:
   - Add phone number format validation
   - Add email validation
   - Display error messages

3. **Image Upload**:
   - Add mosque logo/photo upload
   - Store in device storage or cloud

4. **Error Handling**:
   - Collect and display UI events
   - Show error snackbars
   - Retry logic

5. **Data Binding**:
   - Fetch existing mosque data on load
   - Populate fields with saved data
   - Edit functionality

## Testing

### Unit Tests (ViewModel)
```kotlin
@Test
fun testUpdateName() {
    val viewModel = MosqueSetupViewModel()
    viewModel.updateName("New Mosque")
    assertEquals("New Mosque", viewModel.uiState.value.name)
}
```

### UI Tests (Composables)
```kotlin
@Test
fun testMosqueSetupHeaderDisplayed() {
    composeTestRule.setContent {
        MosqueSetupHeader()
    }
    composeTestRule.onNodeWithText("MasjidKhata").assertExists()
}
```

## Conclusion

This implementation follows industry best practices for Jetpack Compose development, maintains clean architecture principles, and provides a solid foundation for future enhancements. All code is organized, maintainable, and testable.

