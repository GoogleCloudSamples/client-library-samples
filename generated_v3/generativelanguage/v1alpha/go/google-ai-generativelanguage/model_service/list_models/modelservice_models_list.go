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

// [START generativelanguage_v1alpha_modelservice_models_list]

import (
	"context"
	"errors"
	"fmt"
	"io"

	"cloud.google.com/go/ai/generativelanguage/apiv1alpha"
	"cloud.google.com/go/ai/generativelanguage/apiv1alpha/generativelanguagepb"
	"google.golang.org/api/iterator"
)

// listModels lists the available models from the Generative Language API.
func listModels(ctx context.Context, w io.Writer) error {
	client, err := generativelanguage.NewModelClient(ctx)
	if err != nil {
		return fmt.Errorf("creating ModelClient: %w", err)
	}
	defer client.Close()

	req := &generativelanguagepb.ListModelsRequest{
		PageSize: 10,
	}

	it := client.ListModels(ctx, req)
	for {
		model, err := it.Next()
		if errors.Is(err, iterator.Done) {
			break
		}
		if err != nil {
			return fmt.Errorf("iterating models: %w", err)
		}
		fmt.Fprintf(w, "Model: %s\n", model.GetName())
		fmt.Fprintf(w, "  Display Name: %s\n", model.GetDisplayName())
		fmt.Fprintf(w, "  Description: %s\n", model.GetDescription())
	}

	return nil
}

// [END generativelanguage_v1alpha_modelservice_models_list]