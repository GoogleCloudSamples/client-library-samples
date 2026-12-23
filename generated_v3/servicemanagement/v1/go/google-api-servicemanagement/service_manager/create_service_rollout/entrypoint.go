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
	"strings"
)

func main() {
	ctx := context.Background()
	w := os.Stdout

	// Support environment variables with optional CLI argument overrides
	serviceConfigID := os.Getenv("SERVICE_CONFIG_ID")
	if serviceConfigID == "" && len(os.Args) > 1 {
		serviceConfigID = os.Args[1]
	}
	serviceConfigID = strings.Trim(serviceConfigID, "\"'")
	serviceName := os.Getenv("SERVICE_NAME")
	if serviceName == "" && len(os.Args) > 2 {
		serviceName = os.Args[2]
	}
	serviceName = strings.Trim(serviceName, "\"'")

	if err := createServiceRollout(ctx, w, serviceConfigID, serviceName); err != nil {
		log.Fatalf("createServiceRollout failed: %v", err)
	}
}
