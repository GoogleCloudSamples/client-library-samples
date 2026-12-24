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

// [START configdelivery_v1_configdelivery_variant_get]

import (
	"context"
	"fmt"
	"io"

	configdelivery "cloud.google.com/go/configdelivery/apiv1"
	configdeliverypb "cloud.google.com/go/configdelivery/apiv1/configdeliverypb"
)

// getVariant retrieves a specified Variant resource.
func getVariant(ctx context.Context, w io.Writer, projectID string, locationID string, resourceBundleID string, releaseID string, variantID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/resourceBundles/%s/releases/%s/variants/%s", projectID, locationID, resourceBundleID, releaseID, variantID)

	client, err := configdelivery.NewRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewRESTClient failed: %w", err)
	}
	defer client.Close()

	req := &configdeliverypb.GetVariantRequest{
		Name: name,
	}

	variant, err := client.GetVariant(ctx, req)
	if err != nil {
		return fmt.Errorf("GetVariant failed: %w", err)
	}

	fmt.Fprintf(w, "Variant Name: %s\n", variant.GetName())
	if variant.GetCreateTime() != nil {
		fmt.Fprintf(w, "Create Time: %s\n", variant.GetCreateTime().AsTime())
	}
	return nil
}

// [END configdelivery_v1_configdelivery_variant_get]