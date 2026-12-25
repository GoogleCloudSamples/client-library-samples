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

// [START gkerecommender_v1_gkeinferencequickstart_fetch_benchmarking_data]

import (
	"context"
	"fmt"
	"io"

	gkerecommender "cloud.google.com/go/gkerecommender/apiv1"
	"cloud.google.com/go/gkerecommender/apiv1/gkerecommenderpb"
)

// fetchBenchmarkingData fetches benchmarking data for a specified model and model server.
func fetchBenchmarkingData(ctx context.Context, w io.Writer) error {
	modelServerInfo := &gkerecommenderpb.ModelServerInfo{
		Model:       "meta-llama/Meta-Llama-3-8B",
		ModelServer: "vllm",
	}

	client, err := gkerecommender.NewGkeInferenceQuickstartClient(ctx)
	if err != nil {
		return fmt.Errorf("creating GKE inference quickstart client: %w", err)
	}
	defer client.Close()

	req := &gkerecommenderpb.FetchBenchmarkingDataRequest{
		ModelServerInfo: modelServerInfo,
	}

	resp, err := client.FetchBenchmarkingData(ctx, req)
	if err != nil {
		return fmt.Errorf("fetching benchmarking data for model %q: %w", modelServerInfo.GetModel(), err)
	}

	fmt.Fprintf(w, "Fetched benchmarking data for model %s: %v\n", modelServerInfo.GetModel(), resp)

	return nil
}

// [END gkerecommender_v1_gkeinferencequickstart_fetch_benchmarking_data]