---
name: Ngekor Navigation
colors:
  surface: '#e7fefd'
  surface-dim: '#c8dfde'
  surface-bright: '#e7fefd'
  surface-container-lowest: '#ffffff'
  surface-container-low: '#e1f8f7'
  surface-container: '#dbf2f1'
  surface-container-high: '#d6edec'
  surface-container-highest: '#d0e7e6'
  on-surface: '#0a1f1f'
  on-surface-variant: '#454651'
  inverse-surface: '#1f3434'
  inverse-on-surface: '#def5f4'
  outline: '#767682'
  outline-variant: '#c6c5d3'
  surface-tint: '#4c58a5'
  primary: '#0f1e6b'
  on-primary: '#FFFFFF'
  primary-container: '#293681'
  on-primary-container: '#96a3f5'
  inverse-primary: '#bbc3ff'
  secondary: '#205abe'
  on-secondary: '#ffffff'
  secondary-container: '#6a98ff'
  on-secondary-container: '#002f74'
  tertiary: '#002c36'
  on-tertiary: '#ffffff'
  tertiary-container: '#004452'
  on-tertiary-container: '#7ab1c1'
  error: '#ba1a1a'
  on-error: '#ffffff'
  error-container: '#ffdad6'
  on-error-container: '#93000a'
  primary-fixed: '#dee0ff'
  primary-fixed-dim: '#bbc3ff'
  on-primary-fixed: '#000f5d'
  on-primary-fixed-variant: '#33408b'
  secondary-fixed: '#d9e2ff'
  secondary-fixed-dim: '#b0c6ff'
  on-secondary-fixed: '#001945'
  on-secondary-fixed-variant: '#00429b'
  tertiary-fixed: '#b4ebfd'
  tertiary-fixed-dim: '#98cfe0'
  on-tertiary-fixed: '#001f27'
  on-tertiary-fixed-variant: '#0c4e5c'
  background: '#e7fefd'
  on-background: '#0a1f1f'
  surface-variant: '#d0e7e6'
  surface-main: '#F8FBFA'
  success-green: '#2D6A4F'
  warning-amber: '#F4A261'
  critical-red: '#E63946'
typography:
  display-lg:
    fontFamily: manrope
    fontSize: 48px
    fontWeight: '800'
    lineHeight: 56px
    letterSpacing: -0.02em
  headline-lg:
    fontFamily: manrope
    fontSize: 32px
    fontWeight: '700'
    lineHeight: 40px
  headline-lg-mobile:
    fontFamily: manrope
    fontSize: 24px
    fontWeight: '700'
    lineHeight: 32px
  title-lg:
    fontFamily: manrope
    fontSize: 20px
    fontWeight: '600'
    lineHeight: 28px
  body-lg:
    fontFamily: hankenGrotesk
    fontSize: 18px
    fontWeight: '400'
    lineHeight: 26px
  body-md:
    fontFamily: hankenGrotesk
    fontSize: 16px
    fontWeight: '400'
    lineHeight: 24px
  label-md:
    fontFamily: hankenGrotesk
    fontSize: 14px
    fontWeight: '600'
    lineHeight: 20px
    letterSpacing: 0.01em
  label-sm:
    fontFamily: hankenGrotesk
    fontSize: 12px
    fontWeight: '500'
    lineHeight: 16px
    letterSpacing: 0.04em
rounded:
  sm: 0.25rem
  DEFAULT: 0.5rem
  md: 0.75rem
  lg: 1rem
  xl: 1.5rem
  full: 9999px
spacing:
  base: 4px
  margin-mobile: 16px
  margin-tablet: 24px
  gutter: 12px
  container-padding: 16px
---

## Brand & Style

The design system is built for "Ngekor," a GPS tracking and convoy application designed for explorers and group travelers. The brand personality is **authoritative, dependable, and adventurous**. It seeks to evoke a sense of safety and precision while maintaining the excitement of the open road.

The design style follows a **Corporate / Modern** aesthetic with **Tactile** influences. This approach ensures high legibility and reliability (essential for navigation) while utilizing subtle depth and layered surfaces to represent the physical nature of travel. The UI emphasizes clarity in high-motion environments, using structural hierarchy to ensure critical GPS data is always the focal point.

## Colors

The palette is anchored by **Deep Blue (#293681)**, representing the stability and depth of professional GPS systems. **Royal Blue (#4274D9)** serves as the active brand color, used for primary actions and pathfinding indicators. 

**Light Teal (#D0E7E6)** is utilized as a soft, atmospheric background color that reduces eye strain during long journeys while maintaining a fresh, outdoor feel. **Sky Blue (#95CCDD)** provides high-visibility accents, ideal for secondary information and progress indicators. For semantic feedback (status of convoy members), standard success, warning, and critical colors are employed to ensure immediate recognition.

## Typography

This design system utilizes **Manrope** for headlines to provide a modern, geometric, and highly legible structure. Its refined character ensures that even at large sizes, it feels professional and balanced. 

**Hanken Grotesk** is used for body text and labels. Its sharp, contemporary apertures make it exceptionally readable on mobile screens, even in sub-optimal lighting conditions or during movement. Hierarchy is established through weight variation rather than excessive size changes, maintaining a compact but clear information architecture.

## Layout & Spacing

The system uses a **Fluid Grid** model based on a 4px baseline. On mobile devices, a 4-column grid is standard with 16px side margins. For tablet views, this expands to an 8-column grid with 24px margins.

Spacing follows a strict "8pt" logic for component-to-component relationships, ensuring a rhythmic and predictable flow. Content density should be kept moderate to allow for easy "glanceability" while driving or moving. Use significant vertical padding (16px - 24px) between distinct functional groups (e.g., between the map and the convoy list) to prevent accidental taps.

## Elevation & Depth

To convey hierarchy, the design system utilizes **Tonal Layers** combined with **Ambient Shadows**. 

- **Level 0 (Base):** Light Teal (#D0E7E6) background.
- **Level 1 (Cards):** Pure white surfaces with a soft, 8% opacity Indigo-tinted shadow (0px 4px 12px).
- **Level 2 (Active Overlays/Modals):** Surfaces with a 12% opacity shadow and a 1px subtle stroke of Sky Blue (#95CCDD).

Shadows should never be pure black; they always carry a hint of the Primary Deep Blue to maintain color harmony and a premium feel.

## Shapes

The shape language is defined as **Rounded**. This provides a friendly, approachable aesthetic that balances the technical nature of GPS tracking. Standard UI containers and buttons utilize a 0.5rem (8px) radius. Larger elements, like prominent map overlays or bottom sheets, use 1rem (16px) for a softer, more modern appearance.

## Components

### Buttons
- **Primary:** Solid Deep Blue (#293681) with white text. High-contrast and bold.
- **Secondary:** Sky Blue (#95CCDD) background with Deep Blue text. Used for non-destructive, secondary actions.
- **Convoy Status:** Small circular buttons with iconography to indicate member connectivity.

### Input Fields
- **Search/Destination:** Large, white backgrounds with soft elevation. Left-aligned icons for "Start" and "End" points.
- **Interaction:** 2px focus borders in Royal Blue (#4274D9) to provide clear visual feedback.

### Cards
- **Trip Summary:** Level 1 elevation, using Sky Blue accents for mileage and time data.
- **Convoy Member Card:** Compact horizontal layout featuring an avatar, a signal strength indicator (GPS sync), and an "offline" badge if sync is lost.

### Specialized Components
- **The "Compass" FAB:** A floating action button for re-centering the map, using the Primary color and a distinct shadow to stand out against map layers.
- **Offline Indicator:** A top-screen persistent pill in Light Teal with a subtle border, informing the user when data is cached.