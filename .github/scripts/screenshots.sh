#!/usr/bin/env bash
source "$(dirname "$0")/lib.sh"

choose() {
  tap "More options"
  tap "$1"
}

launch
shot linear-vertical "Landscape 1"

# Copy the second row, then delete the first one twice.
tap "Copy" 2
tap "Delete" 1
tap "Delete" 1
shot after-delete "Landscape 2"


adb shell am force-stop "$PKG"
launch
choose "Grid"
shot grid "Landscape 1"
choose "Staggered Horizontal"
shot staggered-horizontal "Landscape 1"
choose "Staggered Vertical"
shot staggered-vertical "Landscape 1"
