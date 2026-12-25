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

// [START retail_v2alpha_generativequestionservice_generativequestionsfeatureconfig_get]

import (
	"context"
	"fmt"
	"io"

	retail "cloud.google.com/go/retail/apiv2alpha"
	retailpb "cloud.google.com/go/retail/apiv2alpha/retailpb"
)

// getGenerativeQuestionsFeatureConfig retrieves the generative questions feature configuration for a catalog.
func getGenerativeQuestionsFeatureConfig(ctx context.Context, w io.Writer, projectID string, locationID string, catalogID string) error {
	catalog := fmt.Sprintf("projects/%s/locations/%s/catalogs/%s", projectID, locationID, catalogID)

	client, err := retail.NewGenerativeQuestionClient(ctx)
	if err != nil {
		return fmt.Errorf("creating GenerativeQuestionClient: %w", err)
	}
	defer client.Close()

	req := &retailpb.GetGenerativeQuestionsFeatureConfigRequest{
		Catalog: catalog,
	}

	config, err := client.GetGenerativeQuestionsFeatureConfig(ctx, req)
	if err != nil {
		return fmt.Errorf("getting generative questions feature config for catalog %q in location %q and project %q: %w", catalogID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Retrieved generative questions feature config:\n")
	fmt.Fprintf(w, "Catalog: %s\n", config.GetCatalog())
	fmt.Fprintf(w, "Feature Enabled: %t\n", config.GetFeatureEnabled())
	fmt.Fprintf(w, "Minimum Products: %d\n", config.GetMinimumProducts())

	return nil
}

// [END retail_v2alpha_generativequestionservice_generativequestionsfeatureconfig_get]