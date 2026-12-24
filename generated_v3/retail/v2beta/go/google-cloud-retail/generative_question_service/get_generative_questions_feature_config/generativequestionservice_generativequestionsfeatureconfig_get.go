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

// [START retail_v2beta_generativequestionservice_generativequestionsfeatureconfig_get]

import (
	"context"
	"fmt"
	"io"

	retail "cloud.google.com/go/retail/apiv2beta"
	retailpb "cloud.google.com/go/retail/apiv2beta/retailpb"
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

	resp, err := client.GetGenerativeQuestionsFeatureConfig(ctx, req)
	if err != nil {
		return fmt.Errorf("getting generative questions feature config for catalog %q in location %q in project %q: %w", catalogID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Retrieved generative questions feature config for catalog: %s\n", resp.GetCatalog())
	fmt.Fprintf(w, "Feature enabled: %t\n", resp.GetFeatureEnabled())
	fmt.Fprintf(w, "Minimum products: %d\n", resp.GetMinimumProducts())

	return nil
}

// [END retail_v2beta_generativequestionservice_generativequestionsfeatureconfig_get]