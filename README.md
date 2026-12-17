# Split Expense — UI replication study

A pixel-matched rebuild of the **Split by Share / Amount / Percent** screen, made as the
baseline for an internal feature concept. It's a working prototype: tabs, steppers,
checkboxes, editable amounts and percentages, "Split Equally", payer chip and "Add" all respond.

*Design study only. Not affiliated with, or endorsed by, PhonePe.*

## View
- **Phone:** open the GitHub Pages URL. The screen fills the viewport. Tap the round button
  (bottom right) for the control panel; use **Fullscreen** there to hide the browser bars.
- **Desktop:** a 360 × 800 dp device with the control panel beside it.

URL flags: `?mode=amount|share|percent`, `?font=system|inter`, `?chrome=on|off`, `?static` (frozen clock).

## Accuracy
Measured against the 722 × 1600 reference capture (≈2× of 360 dp). After tuning, every
element's top edge, left and right sits within ±1 px at 2× (±0.5 dp) of the reference.

## Files
- `index.html`: the whole screen (tokens, layout, logic, control panel)
- `assets/fonts/`: Inter (OFL), the default face (it matches the reference captures); the panel can switch to the device font
- `assets/img/avatar-unkillll.svg`: an illustrated stand-in avatar (swap for any square image)
