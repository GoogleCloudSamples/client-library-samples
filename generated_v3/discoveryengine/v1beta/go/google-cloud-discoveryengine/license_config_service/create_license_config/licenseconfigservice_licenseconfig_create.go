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

// [START discoveryengine_v1beta_licenseconfigservice_licenseconfig_create]

import (
	"context"
	"fmt"
	"io"
	"time"

	discoveryengine "cloud.google.com/go/discoveryengine/apiv1beta"
	"cloud.google.com/go/discoveryengine/apiv1beta/discoveryenginepb"
	"google.golang.org/genproto/googleapis/type/date"
)

// createLicenseConfig creates a license config for the given project and location.
func createLicenseConfig(ctx context.Context, w io.Writer, projectID string, locationID string, licenseConfigID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)

	// The API requires start_date to be a future date.
	startDate := time.Now().UTC().AddDate(0, 0, 1)
	licenseConfig := &discoveryenginepb.LicenseConfig{
		LicenseCount:     15,
		SubscriptionTier: discoveryenginepb.SubscriptionTier_SUBSCRIPTION_TIER_NOTEBOOK_LM,
		SubscriptionTerm: discoveryenginepb.SubscriptionTerm_SUBSCRIPTION_TERM_ONE_MONTH,
		StartDate: &date.Date{
			Year:  int32(startDate.Year()),
			Month: int32(startDate.Month()),
			Day:   int32(startDate.Day()),
		},
	}

	client, err := discoveryengine.NewLicenseConfigClient(ctx)
	if err != nil {
		return fmt.Errorf("creating license config client: %w", err)
	}
	defer client.Close()

	req := &discoveryenginepb.CreateLicenseConfigRequest{
		Parent:          parent,
		LicenseConfig:   licenseConfig,
		LicenseConfigId: licenseConfigID,
	}

	resp, err := client.CreateLicenseConfig(ctx, req)
	if err != nil {
		return fmt.Errorf("creating license config %q in location %q in project %q: %w", licenseConfigID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Created license config: %s\n", resp.GetName())
	return nil
}

// [END discoveryengine_v1beta_licenseconfigservice_licenseconfig_create]