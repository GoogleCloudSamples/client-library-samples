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
	environmentID := os.Getenv("ENVIRONMENT_ID")
	if environmentID == "" && len(os.Args) > 3 {
		environmentID = os.Args[3]
	}
	environmentID = strings.Trim(environmentID, "\"'")
	executionID := os.Getenv("EXECUTION_ID")
	if executionID == "" && len(os.Args) > 4 {
		executionID = os.Args[4]
	}
	executionID = strings.Trim(executionID, "\"'")
	pod := os.Getenv("POD")
	if pod == "" && len(os.Args) > 5 {
		pod = os.Args[5]
	}
	pod = strings.Trim(pod, "\"'")
	podNamespace := os.Getenv("POD_NAMESPACE")
	if podNamespace == "" && len(os.Args) > 6 {
		podNamespace = os.Args[6]
	}
	podNamespace = strings.Trim(podNamespace, "\"'")
	nextLineNumber := os.Getenv("NEXT_LINE_NUMBER")
	if nextLineNumber == "" && len(os.Args) > 7 {
		nextLineNumber = os.Args[7]
	}
	nextLineNumber = strings.Trim(nextLineNumber, "\"'")

	if err := pollAirflowCommand(ctx, w, projectID, locationID, environmentID, executionID, pod, podNamespace, nextLineNumber); err != nil {
		log.Fatalf("pollAirflowCommand failed: %v", err)
	}
}
