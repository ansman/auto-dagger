#!/usr/bin/env bash

./gradlew clean

signing_key_name=$(op --account my.1password.com read op://private/GnuPG/keyID) || exit
signing_passphrase=$(op --account my.1password.com read op://private/GnuPG/password) || exit

./gradlew publishAllPublicationsToMavenCentralRepository \
  -PsignArtifacts=true \
  -Psigning.gnupg.executable=/opt/homebrew/bin/gpg \
  "-Psigning.gnupg.keyName=$signing_key_name" \
  "-Psigning.gnupg.passphrase=$signing_passphrase"
