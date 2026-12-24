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

// [START retail_v2alpha_modelservice_tune_model]

import (
	"context"
	"fmt"
	"io"
	"strings"

	retail "cloud.google.com/go/retail/apiv2alpha"
	retailpb "cloud.google.com/go/retail/apiv2alpha/retailpb"
	"google.golang.org/grpc/codes"
	"google.golang.org/grpc/status"
)

// tuneModel tunes an existing Retail model.
func tuneModel(ctx context.Context, w io.Writer, locationID string, catalogID string, modelID string, projectNumber string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/catalogs/%s/models/%s", projectNumber, locationID, catalogID, modelID)

	client, err := retail.NewModelClient(ctx)
	if err != nil {
		return fmt.Errorf("creating ModelClient: %w", err)
	}
	defer client.Close()

	req := &retailpb.TuneModelRequest{
		Name: name,
	}

	op, err := client.TuneModel(ctx, req)
	if err != nil {
		if status.Code(err) == codes.InvalidArgument && strings.Contains(strings.ToLower(err.Error()), "manual tuning unsupported") {
			fmt.Fprintf(w, "Model %s does not support manual tuning\n", name)
			return nil
		}
		return fmt.Errorf("tuning model %q in project %q, location %q: %w", modelID, projectNumber, locationID, err)
	}

	if _, err := op.Wait(ctx); err != nil {
		if status.Code(err) == codes.InvalidArgument && strings.Contains(strings.ToLower(err.Error()), "manual tuning unsupported") {
			fmt.Fprintf(w, "Model %s does not support manual tuning\n", name)
			return nil
		}
		return fmt.Errorf("waiting for tuning model %q in project %q, location %q: %w", modelID, projectNumber, locationID, err)
	}

	fmt.Fprintf(w, "Model tuning completed for %s\n", name)

	return nil
}

// [END retail_v2alpha_modelservice_tune_model]