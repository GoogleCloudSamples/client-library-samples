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

// [START gkerecommender_v1_gkeinferencequickstart_fetch_profiles]

import (
	"context"
	"errors"
	"fmt"
	"io"

	gkerecommender "cloud.google.com/go/gkerecommender/apiv1"
	gkerecommenderpb "cloud.google.com/go/gkerecommender/apiv1/gkerecommenderpb"
	"google.golang.org/api/iterator"
)

// fetchProfiles retrieves inference quickstart profiles for the specified model,
// or for all supported models if model is empty.
func fetchProfiles(ctx context.Context, w io.Writer, model string) error {
	client, err := gkerecommender.NewGkeInferenceQuickstartClient(ctx)
	if err != nil {
		return fmt.Errorf("creating GkeInferenceQuickstartClient: %w", err)
	}
	defer client.Close()

	req := &gkerecommenderpb.FetchProfilesRequest{
		Model: model,
	}

	it := client.FetchProfiles(ctx, req)
	for {
		profile, err := it.Next()
		if errors.Is(err, iterator.Done) {
			break
		}
		if err != nil {
			return fmt.Errorf("fetching profiles for model %q: %w", model, err)
		}
		fmt.Fprintf(w, "- Profile: %v\n", profile)
	}

	return nil
}

// [END gkerecommender_v1_gkeinferencequickstart_fetch_profiles]