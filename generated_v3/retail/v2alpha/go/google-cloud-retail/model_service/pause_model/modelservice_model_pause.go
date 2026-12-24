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

// [START retail_v2alpha_modelservice_pause_model]

import (
	"context"
	"fmt"
	"io"

	retail "cloud.google.com/go/retail/apiv2alpha"
	"cloud.google.com/go/retail/apiv2alpha/retailpb"
)

// pauseModel pauses training and serving for the specified model.
func pauseModel(ctx context.Context, w io.Writer, locationID string, catalogID string, modelID string, projectID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/catalogs/%s/models/%s", projectID, locationID, catalogID, modelID)

	client, err := retail.NewModelClient(ctx)
	if err != nil {
		return fmt.Errorf("creating ModelClient: %w", err)
	}
	defer client.Close()

	req := &retailpb.PauseModelRequest{
		Name: name,
	}

	resp, err := client.PauseModel(ctx, req)
	if err != nil {
		return fmt.Errorf("pausing model %q in project %q location %q catalog %q: %w", modelID, projectID, locationID, catalogID, err)
	}

	fmt.Fprintf(w, "Paused model: %s\n", resp.GetName())

	return nil
}

// [END retail_v2alpha_modelservice_pause_model]