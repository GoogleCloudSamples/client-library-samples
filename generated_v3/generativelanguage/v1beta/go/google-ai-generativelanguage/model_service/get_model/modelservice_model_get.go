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

// [START generativelanguage_v1beta_modelservice_model_get]

import (
	"context"
	"fmt"
	"io"

	generativelanguage "cloud.google.com/go/ai/generativelanguage/apiv1beta"
	"cloud.google.com/go/ai/generativelanguage/apiv1beta/generativelanguagepb"
)

// getModel retrieves details of a specified model.
func getModel(ctx context.Context, w io.Writer, modelID string) error {
	name := fmt.Sprintf("models/%s", modelID)

	client, err := generativelanguage.NewModelClient(ctx)
	if err != nil {
		return fmt.Errorf("creating ModelClient: %w", err)
	}
	defer client.Close()

	req := &generativelanguagepb.GetModelRequest{
		Name: name,
	}

	model, err := client.GetModel(ctx, req)
	if err != nil {
		return fmt.Errorf("getting model %q: %w", modelID, err)
	}

	fmt.Fprintf(w, "Model: %s\n", model.GetName())
	fmt.Fprintf(w, "Display Name: %s\n", model.GetDisplayName())
	fmt.Fprintf(w, "Description: %s\n", model.GetDescription())

	return nil
}

// [END generativelanguage_v1beta_modelservice_model_get]