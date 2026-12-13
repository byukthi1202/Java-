---
name: "Aurelia Grand PMS"
description: "A refined, editorial hospitality SaaS design system pairing deep navy authority with warm beige surfaces, crisp white cards, and subtle gold accents."
---

## Overview

Aurelia Grand PMS is designed for luxury hotel general managers, front-desk concierges, and revenue directors who need calm precision during peak check-in hours. The interface balances **Corporate / Modern** structural clarity with **Minimalism**—generous whitespace, warm limestone-beige canvases, crisp white elevated cards, and restrained gold highlights that signal VIP status and key actions without visual noise.

## Colors

The palette anchors on **Deep Navy Blue** (`#001F34` / `#12354E`) for primary navigation, headings, and high-emphasis actions, paired with **Warm Beige** (`#FFF8F3` / `#FFF2E3`) canvas surfaces, **Pure White** (`#FFFFFF`) elevated cards, and **Subtle Gold** (`#8E4E00` / `#C59B27`) accents for VIP badges, suite tiers, and key highlights.

- **Primary (Deep Navy):** Grounds the fixed sidebar, primary buttons, and active navigation states.
- **Surfaces (Warm Beige & White):** `light-surface` (`#FFF8F3`) forms the calm workspace backdrop while `light-surface-container-lowest` (`#FFFFFF`) lifts data cards, tables, and forms cleanly without heavy shadows.
- **Secondary & Gold Accent:** Reserved for suite badges, revenue milestones, and curated status highlights.
- **Status Tokens:** `success`, `warning`, and `error` communicate room availability, occupancy, and billing status clearly alongside text labels.

```yaml
colors:
  gold-accent: "#BB7125"
  success: "#1B6B46"
  on-success: "#FFFFFF"
  success-container: "#E2F4EA"
  on-success-container: "#0F452B"
  warning: "#9A5B00"
  on-warning: "#FFFFFF"
  warning-container: "#FFF0D6"
  on-warning-container: "#5C3500"
  info: "#12354E"
  on-info: "#FFFFFF"
  info-container: "#E7F2FF"
  on-info-container: "#001D31"
  light:
    primary: "#001F34"
    on-primary: "#FFFFFF"
    primary-container: "#12354E"
    on-primary-container: "#DCE9F5"
    secondary: "#8E4E00"
    on-secondary: "#FFFFFF"
    secondary-container: "#FFEEE2"
    on-secondary-container: "#6C3A00"
    tertiary: "#381202"
    on-tertiary: "#FFFFFF"
    tertiary-container: "#532613"
    on-tertiary-container: "#FFEDE7"
    error: "#BA1A1A"
    on-error: "#FFFFFF"
    error-container: "#FFDAD6"
    on-error-container: "#93000A"
    background: "#FFF8F3"
    on-background: "#251A08"
    surface: "#FFF8F3"
    surface-dim: "#EDD7BA"
    surface-bright: "#FFF8F3"
    surface-container-lowest: "#FFFFFF"
    surface-container-low: "#FFF2E3"
    surface-container: "#FFEBD2"
    surface-container-high: "#FBE5C8"
    surface-container-highest: "#F5DFC2"
    on-surface: "#251A08"
    surface-variant: "#DFE3EA"
    on-surface-variant: "#42474D"
    outline: "#73777E"
    outline-variant: "#C2C7CD"
    inverse-surface: "#3B2E1B"
    inverse-on-surface: "#FFEEDA"
    inverse-primary: "#AACAE9"
    shadow: "#000000"
    scrim: "#000000"
  dark:
    primary: "#AACAE9"
    on-primary: "#0F334C"
    primary-container: "#12354E"
    on-primary-container: "#DCE9F5"
    secondary: "#FFB778"
    on-secondary: "#4C2700"
    secondary-container: "#925000"
    on-secondary-container: "#FFD4B2"
    tertiary: "#FEB59A"
    on-tertiary: "#502411"
    tertiary-container: "#532613"
    on-tertiary-container: "#FFEDE7"
    error: "#FFB4AB"
    on-error: "#690005"
    error-container: "#93000A"
    on-error-container: "#FFDAD6"
    background: "#1C1203"
    on-background: "#F5DFC2"
    surface: "#1C1203"
    surface-dim: "#1C1203"
    surface-bright: "#443723"
    surface-container-lowest: "#160C01"
    surface-container-low: "#251A08"
    surface-container: "#291E0B"
    surface-container-high: "#342815"
    surface-container-highest: "#40331F"
    on-surface: "#F5DFC2"
    surface-variant: "#42474D"
    on-surface-variant: "#C2C7CD"
    outline: "#8C9197"
    outline-variant: "#42474D"
    inverse-surface: "#F5DFC2"
    inverse-on-surface: "#3B2E1B"
    inverse-primary: "#42617C"
    shadow: "#000000"
    scrim: "#000000"
```

## Typography

**Plus Jakarta Sans** leads all display, headline, and title levels with crisp geometric poise, while **Lato** handles body copy, form inputs, and data table cells for effortless long-shift legibility. **Source Code Pro** is reserved for reservation IDs, room numbers, invoice codes, and tabular financial figures.

```yaml
typography:
  display-md:
    fontFamily: "Plus Jakarta Sans"
    fontSize: 36px
    fontWeight: 700
    lineHeight: 44px
    letterSpacing: -0.5px
  display-md-mobile:
    fontFamily: "Plus Jakarta Sans"
    fontSize: 28px
    fontWeight: 700
    lineHeight: 34px
    letterSpacing: -0.25px
  headline-lg:
    fontFamily: "Plus Jakarta Sans"
    fontSize: 28px
    fontWeight: 600
    lineHeight: 36px
    letterSpacing: -0.25px
  headline-md:
    fontFamily: "Plus Jakarta Sans"
    fontSize: 22px
    fontWeight: 600
    lineHeight: 28px
    letterSpacing: -0.15px
  headline-sm:
    fontFamily: "Plus Jakarta Sans"
    fontSize: 18px
    fontWeight: 600
    lineHeight: 24px
    letterSpacing: 0px
  title-md:
    fontFamily: "Plus Jakarta Sans"
    fontSize: 16px
    fontWeight: 600
    lineHeight: 22px
    letterSpacing: 0px
  title-sm:
    fontFamily: "Plus Jakarta Sans"
    fontSize: 14px
    fontWeight: 600
    lineHeight: 20px
    letterSpacing: 0px
  body-lg:
    fontFamily: "Lato"
    fontSize: 16px
    fontWeight: 400
    lineHeight: 24px
    letterSpacing: 0px
  body-md:
    fontFamily: "Lato"
    fontSize: 14px
    fontWeight: 400
    lineHeight: 20px
    letterSpacing: 0px
  body-sm:
    fontFamily: "Lato"
    fontSize: 12px
    fontWeight: 400
    lineHeight: 16px
    letterSpacing: 0.1px
  label-lg:
    fontFamily: "Plus Jakarta Sans"
    fontSize: 14px
    fontWeight: 600
    lineHeight: 20px
    letterSpacing: 0.1px
  label-md:
    fontFamily: "Plus Jakarta Sans"
    fontSize: 12px
    fontWeight: 600
    lineHeight: 16px
    letterSpacing: 0.2px
  label-sm:
    fontFamily: "Plus Jakarta Sans"
    fontSize: 11px
    fontWeight: 600
    lineHeight: 14px
    letterSpacing: 0.3px
  mono-md:
    fontFamily: "Source Code Pro"
    fontSize: 13px
    fontWeight: 500
    lineHeight: 18px
    letterSpacing: 0px
```

## Layout & Spacing

A **Fixed Left Sidebar** (`260px` on desktop, collapsible slide-over drawer below `lg`) anchors the 8 core hospitality modules. The main content area uses a **12-column Fluid Grid** on warm beige (`light-surface`) with `24px` desktop margins (`16px` on mobile), `24px` section gaps, and `16px`–`20px` card internal padding built on a strict `4px`/`8px` spatial scale.

```yaml
spacing:
  gutter-xs: 4px
  gutter-sm: 8px
  gutter-md: 16px
  gutter-lg: 24px
  gutter-xl: 32px
  section: 40px
  page-margin: 24px
```

## Elevation & Depth

Hierarchy relies on **tonal surface layering** and **low-contrast ghost borders** (`1px solid light-outline-variant` at subtle opacity) paired with whisper-quiet ambient shadows (`0 1px 3px rgba(0, 31, 52, 0.04), 0 8px 24px rgba(0, 31, 52, 0.04)`). Avoid heavy drop shadows, neon glows, or stacked borders.

## Shapes

Cards, modals, and drawers use generous, architectural corner radii (`16px` for major cards and modals, `12px` for nested panels and room thumbnails, `8px` for buttons and form controls, and `9999px` for status pills and avatars).

```yaml
rounded:
  sm: 4px
  DEFAULT: 8px
  md: 12px
  lg: 16px
  xl: 24px
  full: 9999px
```

## Motion & Micro-interaction

Motion is crisp, calm, and understated. Hover and focus transitions settle within `150ms` using `ease-out`, while drawers and confirmation dialogs enter over `220ms` with smooth deceleration. Only animate `transform`, `opacity`, and color properties.

```yaml
motion:
  state-change:
    duration: 150ms
    delay: 0ms
    timingFunction: ease-out
  surface-enter:
    duration: 220ms
    delay: 0ms
    timingFunction: cubic-bezier(0.2, 0, 0, 1)
  surface-exit:
    duration: 150ms
    delay: 0ms
    timingFunction: cubic-bezier(0.3, 0, 1, 1)
```

## Voice & Content Strategy

- **Tone of voice:** Calm, hospitable, and authoritative—like a seasoned five-star concierge desk. Avoid hype, slang, or exclamation marks.
- **Capitalisation:** Title Case for navigation items, page titles, and card headers; Sentence case for table descriptions, helper text, and confirmation messages.
- **Button and action labels:** Verb-first, outcome-specific labels (`Create Booking`, `Complete Check-in`, `Generate Invoice`, `Add Room`, `Save Preferences`).
- **Numbers, dates, and units:** Use `tabular-nums` for all currency (`$1,480.00`), room numbers (`#304`), and dates (`Dec 13, 2026`).

## Components

Component implementations live as individual HTML sticker sheet files in
`components/`. Each file contains the canonical, styled HTML components with
`<!-- COMPONENT: name -->` comment markers. Read each file before use.

- **Badge** → `@components/badge.html` — `badge-numeric`, `badge-dot`
- **Button** → `@components/button.html` — `button-primary`, `button-icon`, `button-with-icon`
- **Card** → `@components/card.html` — `card-elevated`, `card-action`, `card-interactive`, `card-interactive-2`
- **Input Field** → `@components/input-field.html` — `input-field-text`, `input-field-icon`
- **Table** → `@components/table.html` — `table-standard`, `table-interactive`, `table-selectable`
