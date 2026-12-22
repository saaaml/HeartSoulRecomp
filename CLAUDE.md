# HeartSoulRecomp

Native Android port of Pokémon Heart & Soul (pokehns-expansion) with
widescreen and dual-screen support. This is saaaml's fork
(github.com/saaaml/HeartSoulRecomp; the account was formerly sam-ling) of
aabrole's port, which was made for the AYN Thor (dual screen) and Anbernic
RG DS. The fork's owner plays on a Mangmi Air X (one screen, adb model
`AIR_X`).

## Start here

1. Read the top entry of `PORT_LOG.md`. It says where the last session
   stopped and what to do next.
2. Read `PORT_PLAN.md` for the approach, the reference repos and the
   milestones.
3. Before ending a session, add a new entry at the top of `PORT_LOG.md`.

## Rules

- `master` is pristine HnS upstream. All work goes on `port`.
- Never commit a ROM, a save, a built APK or binary, or the signing key
  (`android/keystore/`, `android/keystore.properties`).
- Do not publish APKs: no GitHub release assets, no other hosting.
  (Decided 2026-12-22: the v0.4.10 and v0.4.15 releases were deleted to
  lower takedown risk, since a built APK is a complete playable game with
  Nintendo's assets. The repo stays public, source only.) A version is
  marked with an annotated `vX.Y.Z` tag on the commit the owner played; the
  APKs stay local in `port/out/release-X.Y.Z/`.
- Commits use the fork owner's identity: Sam Ling
  <24444755+saaaml@users.noreply.github.com>, set in this repo's git
  config; never a personal email. Commits up to v0.4.0 (`4b6e386e8f`) are
  aabrole's and keep their name; everything after is the fork's.
- Changes to shared game code (`src/`, `include/`, `data/`, `asm/`, `sound/`)
  go behind `#ifdef PORTABLE` so the GBA ROM still builds unchanged.
  Exception: bug fixes cherry-picked from upstream pokeemerald-expansion
  (remote `rhh`) may go in unwrapped, one per commit, naming the upstream PR
  and commit in the message. Leave out parts that only add asserts.
- Test on the device before calling anything working. Do not send blind
  input to the device over adb. The owner plays and reports.
- Match the style of the file being edited. Game files follow pret style
  (Allman braces, 4 spaces, `gGlobal`, `sStatic`, PascalCase functions).
