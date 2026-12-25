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

// [START retail_v2_generativequestionservice_generativequestionsfeatureconfig_update]

import (
	"context"
	"fmt"
	"io"

	retail "cloud.google.com/go/retail/apiv2"
	"cloud.google.com/go/retail/apiv2/retailpb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateGenerativeQuestionsFeatureConfig updates generative question feature configuration for a catalog.
func updateGenerativeQuestionsFeatureConfig(ctx context.Context, w io.Writer, projectID string, locationID string, catalogID string) error {
	client, err := retail.NewGenerativeQuestionClient(ctx)
	if err != nil {
		return fmt.Errorf("creating generative question client: %w", err)
	}
	defer client.Close()

	catalogPath := fmt.Sprintf("projects/%s/locations/%s/catalogs/%s", projectID, locationID, catalogID)
	generativeQuestionsFeatureConfig := &retailpb.GenerativeQuestionsFeatureConfig{
		Catalog:         catalogPath,
		MinimumProducts: 5,
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"minimum_products"},
	}

	req := &retailpb.UpdateGenerativeQuestionsFeatureConfigRequest{
		GenerativeQuestionsFeatureConfig: generativeQuestionsFeatureConfig,
		UpdateMask:                       updateMask,
	}

	resp, err := client.UpdateGenerativeQuestionsFeatureConfig(ctx, req)
	if err != nil {
		return fmt.Errorf("updating generative questions feature config for catalog %q in location %q of project %q: %w", catalogID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Updated generative questions feature config for catalog: %s (minimum products: %d)\n", resp.GetCatalog(), resp.GetMinimumProducts())
	return nil
}

// [END retail_v2_generativequestionservice_generativequestionsfeatureconfig_update]