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

// [START retail_v2alpha_projectservice_alertconfig_update]

import (
	"context"
	"fmt"
	"io"

	retail "cloud.google.com/go/retail/apiv2alpha"
	retailpb "cloud.google.com/go/retail/apiv2alpha/retailpb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateAlertConfig updates the alert configuration for the specified project.
func updateAlertConfig(ctx context.Context, w io.Writer, projectID string) error {
	alertConfig := &retailpb.AlertConfig{
		Name: fmt.Sprintf("projects/%s/alertConfig", projectID),
		AlertPolicies: []*retailpb.AlertConfig_AlertPolicy{
			{
				AlertGroup:   "search-data-quality",
				EnrollStatus: retailpb.AlertConfig_AlertPolicy_ENROLLED,
				Recipients: []*retailpb.AlertConfig_AlertPolicy_Recipient{
					{
						EmailAddress: "retail-alerts@testdomain.com",
					},
				},
			},
		},
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"alert_policies"},
	}

	client, err := retail.NewProjectClient(ctx)
	if err != nil {
		return fmt.Errorf("creating project client: %w", err)
	}
	defer client.Close()

	req := &retailpb.UpdateAlertConfigRequest{
		AlertConfig: alertConfig,
		UpdateMask:  updateMask,
	}

	resp, err := client.UpdateAlertConfig(ctx, req)
	if err != nil {
		return fmt.Errorf("updating alert config for project %q: %w", projectID, err)
	}

	fmt.Fprintf(w, "Updated alert config: %s\n", resp.GetName())
	return nil
}

// [END retail_v2alpha_projectservice_alertconfig_update]