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

// [START generativelanguage_v1beta2_modelservice_models_list]

import (
	"context"
	"fmt"
	"io"

	generativelanguage "cloud.google.com/go/ai/generativelanguage/apiv1beta2"
	"cloud.google.com/go/ai/generativelanguage/apiv1beta2/generativelanguagepb"
	"google.golang.org/api/iterator"
)

// listModels lists the available models in the Generative Language API.
func listModels(ctx context.Context, w io.Writer) error {
	client, err := generativelanguage.NewModelClient(ctx)
	if err != nil {
		return fmt.Errorf("creating model client: %w", err)
	}
	defer client.Close()

	req := &generativelanguagepb.ListModelsRequest{
		PageSize: 10,
	}

	it := client.ListModels(ctx, req)
	var count int
	for {
		model, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("listing models: %w", err)
		}
		count++
		fmt.Fprintf(w, "Model: %s (%s)\n", model.GetName(), model.GetDisplayName())
	}

	if count == 0 {
		fmt.Fprintln(w, "No models found.")
	}

	return nil
}

// [END generativelanguage_v1beta2_modelservice_models_list]