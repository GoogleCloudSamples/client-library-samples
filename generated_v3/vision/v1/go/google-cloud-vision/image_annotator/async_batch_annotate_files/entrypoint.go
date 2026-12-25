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
	"log"
	"os"
)

func main() {
	ctx := context.Background()
	w := os.Stdout

	gcsSourceURI := os.Getenv("INPUT_GCS_URI")
	if gcsSourceURI == "" {
		log.Fatal("INPUT_GCS_URI environment variable is required")
	}

	gcsDestinationURI := os.Getenv("OUTPUT_GCS_URI")
	if gcsDestinationURI == "" {
		log.Fatal("OUTPUT_GCS_URI environment variable is required")
	}

	if err := asyncBatchAnnotateFiles(ctx, w, gcsSourceURI, gcsDestinationURI); err != nil {
		log.Fatalf("asyncBatchAnnotateFiles failed: %v", err)
	}
}
