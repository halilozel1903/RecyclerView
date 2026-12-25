# RecyclerView

[![CI](https://github.com/halilozel1903/RecyclerView/actions/workflows/ci.yml/badge.svg)](https://github.com/halilozel1903/RecyclerView/actions/workflows/ci.yml)

A small Java app that shows one list of landscapes with each of the layout managers that ship with `RecyclerView`. Rows can be copied and deleted, so it also shows how to keep an adapter and its data in step.

| Linear | Grid | Staggered, vertical | Staggered, horizontal |
| :---: | :---: | :---: | :---: |
| <img src="docs/screenshots/linear-vertical.png" width="220" alt="Linear"> | <img src="docs/screenshots/grid.png" width="220" alt="Grid"> | <img src="docs/screenshots/staggered-vertical.png" width="220" alt="Staggered, vertical"> | <img src="docs/screenshots/staggered-horizontal.png" width="220" alt="Staggered, horizontal"> |

## Why RecyclerView

Like `ListView`, `RecyclerView` shows a scrolling list. The difference is in the name: when a row scrolls off the screen, its view is recycled for the next row that scrolls in, instead of being created again. That keeps long lists smooth and light on memory. How the rows are arranged is not fixed either. A layout manager decides it, and you can swap it at runtime.

| Layout manager | Arrangement |
| --- | --- |
| `LinearLayoutManager` | One row after another, scrolling vertically or horizontally |
| `GridLayoutManager` | A grid of cells, best when all items have the same size |
| `StaggeredGridLayoutManager` | A grid whose items may have different sizes |

Choose one from the overflow menu in the app.

## Worth reading in the code

- `MyAdapter` asks the holder for `getBindingAdapterPosition()` at the moment of the tap. A position that was saved while binding is wrong as soon as another row has been added or removed.
- `notifyItemInserted` and `notifyItemRemoved` change one row and animate it. `notifyDataSetChanged` would redraw the whole list.

## Run it

Open the project in a current Android Studio and run the `app` configuration, or build it from the command line with JDK 21:

```bash
git clone https://github.com/halilozel1903/RecyclerView.git
cd RecyclerView
./gradlew installDebug
```

The app needs Android 7.0 (API 24) or newer.
