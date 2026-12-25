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

// [START discoveryengine_v1_engineservice_engine_delete]

import (
	"context"
	"fmt"
	"io"
	"strings"

	discoveryengine "cloud.google.com/go/discoveryengine/apiv1"
	"cloud.google.com/go/discoveryengine/apiv1/discoveryenginepb"
)

// deleteEngine deletes an existing engine resource.
func deleteEngine(ctx context.Context, w io.Writer, projectID string, locationID string, collectionID string, engineID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/collections/%s/engines/%s", projectID, locationID, collectionID, engineID)

	client, err := discoveryengine.NewEngineClient(ctx)
	if err != nil {
		return fmt.Errorf("NewEngineClient: %w", err)
	}
	defer client.Close()

	req := &discoveryenginepb.DeleteEngineRequest{
		Name: name,
	}

	op, err := client.DeleteEngine(ctx, req)
	if err != nil {
		return fmt.Errorf("DeleteEngine: %w", err)
	}

	// DeleteEngine is a long-running operation; wait for it to complete.
	if err := op.Wait(ctx); err != nil && (!op.Done() || !strings.Contains(err.Error(), "unsupported result type <nil>")) {
		return fmt.Errorf("Wait: %w", err)
	}

	fmt.Fprintf(w, "Deleted engine: %s\n", name)
	return nil
}

// [END discoveryengine_v1_engineservice_engine_delete]