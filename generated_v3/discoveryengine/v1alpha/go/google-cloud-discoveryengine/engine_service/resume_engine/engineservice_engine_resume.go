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

// [START discoveryengine_v1alpha_engineservice_resume_engine]

import (
	"context"
	"fmt"
	"io"
	"time"

	discoveryengine "cloud.google.com/go/discoveryengine/apiv1alpha"
	"cloud.google.com/go/discoveryengine/apiv1alpha/discoveryenginepb"
)

// resumeEngine resumes training for a paused recommendation engine.
func resumeEngine(ctx context.Context, w io.Writer, locationID string, collectionID string, engineID string, projectID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/collections/%s/engines/%s", projectID, locationID, collectionID, engineID)

	client, err := discoveryengine.NewEngineClient(ctx)
	if err != nil {
		return fmt.Errorf("NewEngineClient failed: %w", err)
	}
	defer client.Close()

	req := &discoveryenginepb.ResumeEngineRequest{
		Name: name,
	}

	resp, err := client.ResumeEngine(ctx, req)
	if err != nil {
		return fmt.Errorf("ResumeEngine failed: %w", err)
	}

	fmt.Fprintf(w, "Resumed engine: %s\n", resp.GetName())
	if resp.GetDisplayName() != "" {
		fmt.Fprintf(w, "Display Name: %s\n", resp.GetDisplayName())
	}
	if resp.GetCreateTime() != nil {
		fmt.Fprintf(w, "Creation Date: %s\n", resp.GetCreateTime().AsTime().Format(time.RFC3339))
	}

	return nil
}

// [END discoveryengine_v1alpha_engineservice_resume_engine]