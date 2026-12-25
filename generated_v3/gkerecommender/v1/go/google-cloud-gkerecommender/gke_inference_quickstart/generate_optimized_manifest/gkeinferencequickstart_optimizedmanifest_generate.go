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

// [START gkerecommender_v1_gkeinferencequickstart_generate_optimized_manifest]

import (
	"context"
	"fmt"
	"io"

	gkerecommender "cloud.google.com/go/gkerecommender/apiv1"
	gkerecommenderpb "cloud.google.com/go/gkerecommender/apiv1/gkerecommenderpb"
	"google.golang.org/api/iterator"
)

// generateOptimizedManifest generates an optimized Kubernetes manifest for running
// an inference workload on GKE.
func generateOptimizedManifest(ctx context.Context, w io.Writer) error {
	client, err := gkerecommender.NewGkeInferenceQuickstartClient(ctx)
	if err != nil {
		return fmt.Errorf("NewGkeInferenceQuickstartClient failed: %w", err)
	}
	defer client.Close()

	it := client.FetchProfiles(ctx, &gkerecommenderpb.FetchProfilesRequest{
		ModelServer: "vllm",
	})
	selected, err := it.Next()
	if err == iterator.Done {
		return fmt.Errorf("no profiles found for model server vllm")
	}
	if err != nil {
		return fmt.Errorf("FetchProfiles failed: %w", err)
	}

	req := &gkerecommenderpb.GenerateOptimizedManifestRequest{
		ModelServerInfo: selected.GetModelServerInfo(),
		AcceleratorType: selected.GetAcceleratorType(),
	}

	resp, err := client.GenerateOptimizedManifest(ctx, req)
	if err != nil {
		return fmt.Errorf("GenerateOptimizedManifest failed: %w", err)
	}

	fmt.Fprintf(w, "Manifest version: %s\n", resp.GetManifestVersion())
	for _, m := range resp.GetKubernetesManifests() {
		fmt.Fprintf(w, "Kind: %s, API Version: %s\n%s\n", m.GetKind(), m.GetApiVersion(), m.GetContent())
	}

	return nil
}

// [END gkerecommender_v1_gkeinferencequickstart_generate_optimized_manifest]
