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

// [START discoveryengine_v1_engineservice_engines_list]

import (
	"context"
	"fmt"
	"io"

	discoveryengine "cloud.google.com/go/discoveryengine/apiv1"
	discoveryenginepb "cloud.google.com/go/discoveryengine/apiv1/discoveryenginepb"
	"google.golang.org/api/iterator"
)

// listEngines lists engines in the specified collection.
func listEngines(ctx context.Context, w io.Writer, projectID string, locationID string, collectionID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/collections/%s", projectID, locationID, collectionID)

	client, err := discoveryengine.NewEngineClient(ctx)
	if err != nil {
		return fmt.Errorf("NewEngineClient failed: %w", err)
	}
	defer client.Close()

	req := &discoveryenginepb.ListEnginesRequest{
		Parent: parent,
	}

	it := client.ListEngines(ctx, req)
	for {
		engine, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("ListEngines iteration failed: %w", err)
		}
		fmt.Fprintf(w, "Engine: %s (Display Name: %s)\n", engine.GetName(), engine.GetDisplayName())
	}

	return nil
}

// [END discoveryengine_v1_engineservice_engines_list]