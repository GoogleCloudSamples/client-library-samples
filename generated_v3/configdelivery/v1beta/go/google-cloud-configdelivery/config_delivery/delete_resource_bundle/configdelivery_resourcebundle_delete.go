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

// [START configdelivery_v1beta_configdelivery_resourcebundle_delete]

import (
	"context"
	"fmt"
	"io"

	configdelivery "cloud.google.com/go/configdelivery/apiv1beta"
	configdeliverypb "cloud.google.com/go/configdelivery/apiv1beta/configdeliverypb"
)

// deleteResourceBundle deletes a ResourceBundle using the ConfigDelivery client.
func deleteResourceBundle(ctx context.Context, w io.Writer, projectID string, locationID string, resourceBundleID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/resourceBundles/%s", projectID, locationID, resourceBundleID)

	client, err := configdelivery.NewRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewRESTClient failed: %w", err)
	}
	defer client.Close()

	req := &configdeliverypb.DeleteResourceBundleRequest{
		Name: name,
	}

	op, err := client.DeleteResourceBundle(ctx, req)
	if err != nil {
		return fmt.Errorf("DeleteResourceBundle: %w", err)
	}

	// Wait for the long-running delete operation to complete.
	if err := op.Wait(ctx); err != nil {
		return fmt.Errorf("Wait: %w", err)
	}

	fmt.Fprintf(w, "Deleted ResourceBundle: %s\n", name)
	return nil
}

// [END configdelivery_v1beta_configdelivery_resourcebundle_delete]