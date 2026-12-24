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

// [START discoveryengine_v1beta_licenseconfigservice_licenseconfig_update]

import (
	"context"
	"fmt"
	"io"

	discoveryengine "cloud.google.com/go/discoveryengine/apiv1beta"
	"cloud.google.com/go/discoveryengine/apiv1beta/discoveryenginepb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateLicenseConfig updates a license configuration.
func updateLicenseConfig(ctx context.Context, w io.Writer, projectID string, locationID string, licenseConfigID string) error {
	licenseConfig := &discoveryenginepb.LicenseConfig{
		Name:      fmt.Sprintf("projects/%s/locations/%s/licenseConfigs/%s", projectID, locationID, licenseConfigID),
		AutoRenew: true,
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"auto_renew"},
	}

	client, err := discoveryengine.NewLicenseConfigClient(ctx)
	if err != nil {
		return fmt.Errorf("creating LicenseConfigClient: %w", err)
	}
	defer client.Close()

	req := &discoveryenginepb.UpdateLicenseConfigRequest{
		LicenseConfig: licenseConfig,
		UpdateMask:    updateMask,
	}

	resp, err := client.UpdateLicenseConfig(ctx, req)
	if err != nil {
		return fmt.Errorf("updating license config %q in location %q in project %q: %w", licenseConfigID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Updated license config: %s\n", resp.GetName())
	return nil
}

// [END discoveryengine_v1beta_licenseconfigservice_licenseconfig_update]