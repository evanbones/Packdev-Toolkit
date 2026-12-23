### Added

- Added support for 26.1, 26.2, 26.3, and 26.4 on Fabric and NeoForge.
- Added [Reliable Recipe Viewer](https://modrinth.com/mod/rrv) support on 26.1+, in place of EMI for exporting items and
  recipes and copying translation keys.
- On 26.1+, holding Shift while exporting an item can also export its item definition.
- Added `/export features` on 26.3+, replacing `/export configured_features`.

### Changed

- On 26.1+, exporting a recipe only works in singleplayer, as servers no longer send recipes to clients.
- The export key now defaults to `I` on 26.2+ since `O` opens vanilla's Friends List.

### Fixed

- Fixed `/export`, `/query`, and tag commands failing to show their result on servers.
    - Clicking the result to open the file still only works in singleplayer.