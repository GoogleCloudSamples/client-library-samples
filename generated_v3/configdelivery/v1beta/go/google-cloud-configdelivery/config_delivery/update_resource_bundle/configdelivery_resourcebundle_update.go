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

// [START configdelivery_v1beta_configdelivery_resourcebundle_update]

import (
	"context"
	"fmt"
	"io"

	configdelivery "cloud.google.com/go/configdelivery/apiv1beta"
	configdeliverypb "cloud.google.com/go/configdelivery/apiv1beta/configdeliverypb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateResourceBundle updates the description of an existing ResourceBundle.
func updateResourceBundle(ctx context.Context, w io.Writer, projectID string, locationID string, resourceBundleID string) error {
	resourceBundle := &configdeliverypb.ResourceBundle{
		Name:        fmt.Sprintf("projects/%s/locations/%s/resourceBundles/%s", projectID, locationID, resourceBundleID),
		Description: "Updated description for example resource bundle",
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"description"},
	}

	client, err := configdelivery.NewRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewRESTClient failed: %w", err)
	}
	defer client.Close()

	req := &configdeliverypb.UpdateResourceBundleRequest{
		ResourceBundle: resourceBundle,
		UpdateMask:     updateMask,
	}

	op, err := client.UpdateResourceBundle(ctx, req)
	if err != nil {
		return fmt.Errorf("UpdateResourceBundle failed: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("Wait failed: %w", err)
	}

	fmt.Fprintf(w, "Updated resource bundle: %s\n", resp.GetName())
	return nil
}

// [END configdelivery_v1beta_configdelivery_resourcebundle_update]