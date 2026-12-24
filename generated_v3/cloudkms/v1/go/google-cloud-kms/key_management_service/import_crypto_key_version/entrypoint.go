// Copyright 2026 Google LLC
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
//     http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

package main

import (
	"context"
	"encoding/base64"
	"log"
	"os"
	"strings"
)

func main() {
	ctx := context.Background()
	w := os.Stdout

	// Support environment variables with optional CLI argument overrides
	projectID := os.Getenv("PROJECT_ID")
	if projectID == "" && len(os.Args) > 1 {
		projectID = os.Args[1]
	}
	projectID = strings.Trim(projectID, "\"'")
	locationID := os.Getenv("LOCATION_ID")
	if locationID == "" && len(os.Args) > 2 {
		locationID = os.Args[2]
	}
	locationID = strings.Trim(locationID, "\"'")
	keyRingID := os.Getenv("KEY_RING_ID")
	if keyRingID == "" && len(os.Args) > 3 {
		keyRingID = os.Args[3]
	}
	keyRingID = strings.Trim(keyRingID, "\"'")
	cryptoKeyID := os.Getenv("CRYPTO_KEY_ID")
	if cryptoKeyID == "" && len(os.Args) > 4 {
		cryptoKeyID = os.Args[4]
	}
	cryptoKeyID = strings.Trim(cryptoKeyID, "\"'")
	importJobID := os.Getenv("IMPORT_JOB_ID")
	if importJobID == "" && len(os.Args) > 5 {
		importJobID = os.Args[5]
	}
	importJobID = strings.Trim(importJobID, "\"'")
	wrappedKeyEncoded := os.Getenv("WRAPPED_KEY")
	if wrappedKeyEncoded == "" && len(os.Args) > 6 {
		wrappedKeyEncoded = os.Args[6]
	}
	wrappedKeyEncoded = strings.Trim(wrappedKeyEncoded, "\"'")
	wrappedKeyBytes, err := base64.StdEncoding.DecodeString(wrappedKeyEncoded)
	if err != nil {
		log.Fatalf("failed to decode WRAPPED_KEY: %v", err)
	}
	wrappedKey := string(wrappedKeyBytes)

	if err := importCryptoKeyVersion(ctx, w, projectID, locationID, keyRingID, cryptoKeyID, importJobID, wrappedKey); err != nil {
		log.Fatalf("importCryptoKeyVersion failed: %v", err)
	}
}
