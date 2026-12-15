#!/usr/bin/env bash
# Создаёт/проверяет app/android/debug.keystore — общий debug-ключ репозитория.
#
# Ключ коммитится намеренно: alias и пароль стандартные (androiddebugkey /
# android), секрета в нём нет. Он нужен, чтобы debug-APK с любой машины и из CI
# ставились друг поверх друга: AGP по умолчанию берёт ~/.android/debug.keystore,
# а он у каждой машины свой → INSTALL_FAILED_UPDATE_INCOMPATIBLE.
#
# Release этим ключом не подписывается, пока есть app/android/key.properties
# (см. docs/BUILD.md → Release signing).
#
# Usage:
#   scripts/init-android-debug-keystore.sh          # создать, если файла нет
#   scripts/init-android-debug-keystore.sh --check  # проверить ключ (CI)
#   FORCE=1 scripts/init-android-debug-keystore.sh  # пересоздать
set -euo pipefail

SCRIPT_DIR=$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)
REPO_ROOT=$(cd "$SCRIPT_DIR/.." && pwd)
KEYSTORE="$REPO_ROOT/app/android/debug.keystore"
ALIAS=androiddebugkey
PASSWORD=android

usage() {
  echo "Create or verify the committed Android debug keystore."
  echo
  echo "Usage: $0 [--check]"
  echo
  echo "  --check  verify app/android/debug.keystore opens with alias/password"
  echo "  FORCE=1  recreate the key (changes the signature of future builds)"
}

if ! command -v keytool >/dev/null 2>&1; then
  echo "ERROR: keytool not found. Install JDK 17+." >&2
  exit 1
fi

check() {
  if [[ ! -f "$KEYSTORE" ]]; then
    echo "ERROR: $KEYSTORE is missing." >&2
    return 1
  fi
  if ! keytool -list -keystore "$KEYSTORE" -storepass "$PASSWORD" -alias "$ALIAS" >/dev/null 2>&1; then
    echo "ERROR: $KEYSTORE does not open with alias=$ALIAS / password=$PASSWORD." >&2
    echo "Recreate it: FORCE=1 $0" >&2
    return 1
  fi
  local fingerprint
  fingerprint=$(keytool -list -v -keystore "$KEYSTORE" -storepass "$PASSWORD" -alias "$ALIAS" 2>/dev/null |
    sed -n 's/^[[:space:]]*SHA256: //p' | head -1)
  echo "debug keystore OK: $KEYSTORE"
  echo "  alias:  $ALIAS"
  echo "  SHA256: $fingerprint"
}

case "${1:-}" in
  -h | --help)
    usage
    exit 0
    ;;
  --check)
    check
    ;;
  "")
    ;;
  *)
    echo "ERROR: unknown argument: $1" >&2
    usage >&2
    exit 1
    ;;
esac

if [[ -f "$KEYSTORE" && "${FORCE:-}" != "1" ]]; then
  echo "$KEYSTORE already exists — verifying it."
  check
  exit 0
fi

if [[ -f "$KEYSTORE" ]]; then
  echo "FORCE=1: replacing $KEYSTORE (existing debug installs will need reinstalling)."
  rm -f "$KEYSTORE"
fi

mkdir -p "$(dirname "$KEYSTORE")"

keytool -genkeypair -v \
  -keystore "$KEYSTORE" \
  -alias "$ALIAS" \
  -keyalg RSA -keysize 2048 -validity 10000 \
  -storetype JKS \
  -storepass "$PASSWORD" \
  -keypass "$PASSWORD" \
  -dname "CN=Android Debug, O=Android, C=US"

check
echo "Commit app/android/debug.keystore together with the change that needs it."
