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

// [START retail_v2beta_modelservice_model_update]

import (
	"context"
	"fmt"
	"io"

	retail "cloud.google.com/go/retail/apiv2beta"
	"cloud.google.com/go/retail/apiv2beta/retailpb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateModel demonstrates how to update a recommendation model in Retail.
func updateModel(ctx context.Context, w io.Writer, projectID string, locationID string, catalogID string, modelID string) error {
	model := &retailpb.Model{
		Name:                fmt.Sprintf("projects/%s/locations/%s/catalogs/%s/models/%s", projectID, locationID, catalogID, modelID),
		PeriodicTuningState: retailpb.Model_PERIODIC_TUNING_DISABLED,
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"periodic_tuning_state"},
	}

	client, err := retail.NewModelClient(ctx)
	if err != nil {
		return fmt.Errorf("creating ModelClient: %w", err)
	}
	defer client.Close()

	req := &retailpb.UpdateModelRequest{
		Model:      model,
		UpdateMask: updateMask,
	}

	resp, err := client.UpdateModel(ctx, req)
	if err != nil {
		return fmt.Errorf("updating model %q in catalog %q, location %q, project %q: %w", modelID, catalogID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Updated model: %s\n", resp.GetName())
	return nil
}

// [END retail_v2beta_modelservice_model_update]