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

// [START saasservicemgmt_v1beta1_saasdeployments_unit_update]

import (
	"context"
	"fmt"
	"io"

	saasservicemgmt "cloud.google.com/go/saasplatform/saasservicemgmt/apiv1beta1"
	saasservicemgmtpb "cloud.google.com/go/saasplatform/saasservicemgmt/apiv1beta1/saasservicemgmtpb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateUnit updates a Unit resource using a field mask.
func updateUnit(ctx context.Context, w io.Writer, projectID string, locationID string, unitID string) error {
	unit := &saasservicemgmtpb.Unit{
		Name: fmt.Sprintf("projects/%s/locations/%s/units/%s", projectID, locationID, unitID),
		Labels: map[string]string{
			"env": "production",
		},
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"labels"},
	}

	client, err := saasservicemgmt.NewSaasDeploymentsClient(ctx)
	if err != nil {
		return fmt.Errorf("NewSaasDeploymentsClient failed: %w", err)
	}
	defer client.Close()

	req := &saasservicemgmtpb.UpdateUnitRequest{
		Unit:       unit,
		UpdateMask: updateMask,
	}

	resp, err := client.UpdateUnit(ctx, req)
	if err != nil {
		return fmt.Errorf("UpdateUnit failed: %w", err)
	}

	fmt.Fprintf(w, "Updated unit: %s\n", resp.GetName())
	return nil
}

// [END saasservicemgmt_v1beta1_saasdeployments_unit_update]