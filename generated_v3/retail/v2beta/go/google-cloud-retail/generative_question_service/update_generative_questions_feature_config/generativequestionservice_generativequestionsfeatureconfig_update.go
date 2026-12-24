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

// [START retail_v2beta_generativequestionservice_generativequestionsfeatureconfig_update]

import (
	"context"
	"fmt"
	"io"

	retail "cloud.google.com/go/retail/apiv2beta"
	"cloud.google.com/go/retail/apiv2beta/retailpb"
	"google.golang.org/api/option"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateGenerativeQuestionsFeatureConfig updates the generative question feature configuration for a catalog.
func updateGenerativeQuestionsFeatureConfig(ctx context.Context, w io.Writer, projectID string, locationID string, catalogID string) error {
	var opts []option.ClientOption
	if locationID != "global" {
		opts = append(opts, option.WithEndpoint(fmt.Sprintf("%s-retail.googleapis.com:443", locationID)))
	}

	client, err := retail.NewGenerativeQuestionClient(ctx, opts...)
	if err != nil {
		return fmt.Errorf("creating retail generative question client: %w", err)
	}
	defer client.Close()

	catalog := fmt.Sprintf("projects/%s/locations/%s/catalogs/%s", projectID, locationID, catalogID)
	generativeQuestionsFeatureConfig := &retailpb.GenerativeQuestionsFeatureConfig{
		Catalog:         catalog,
		MinimumProducts: 2,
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
		return fmt.Errorf("updating generative questions feature config for catalog %q in location %q, project %q: %w", catalogID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Updated generative questions feature config: %s\n", resp.GetCatalog())
	fmt.Fprintf(w, "Minimum products: %d\n", resp.GetMinimumProducts())

	return nil
}

// [END retail_v2beta_generativequestionservice_generativequestionsfeatureconfig_update]