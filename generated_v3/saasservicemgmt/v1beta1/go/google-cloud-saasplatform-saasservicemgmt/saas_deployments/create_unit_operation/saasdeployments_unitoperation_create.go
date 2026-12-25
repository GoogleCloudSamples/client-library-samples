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

// [START saasservicemgmt_v1beta1_saasdeployments_unitoperation_create]

import (
	"context"
	"fmt"
	"io"

	saasservicemgmt "cloud.google.com/go/saasplatform/saasservicemgmt/apiv1beta1"
	"cloud.google.com/go/saasplatform/saasservicemgmt/apiv1beta1/saasservicemgmtpb"
)

// createUnitOperation creates a new unit operation to manage a deployment unit.
func createUnitOperation(ctx context.Context, w io.Writer, unitOperationID string, projectID string, locationID string, unitID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)
	unitOperation := &saasservicemgmtpb.UnitOperation{
		Unit: fmt.Sprintf("projects/%s/locations/%s/units/%s", projectID, locationID, unitID),
		UnitOperationType: &saasservicemgmtpb.UnitOperation_Deprovision{
			Deprovision: &saasservicemgmtpb.Deprovision{},
		},
	}

	client, err := saasservicemgmt.NewSaasDeploymentsClient(ctx)
	if err != nil {
		return fmt.Errorf("NewSaasDeploymentsClient failed: %w", err)
	}
	defer client.Close()

	req := &saasservicemgmtpb.CreateUnitOperationRequest{
		Parent:          parent,
		UnitOperationId: unitOperationID,
		UnitOperation:   unitOperation,
	}

	resp, err := client.CreateUnitOperation(ctx, req)
	if err != nil {
		return fmt.Errorf("CreateUnitOperation failed: %w", err)
	}

	fmt.Fprintf(w, "Created unit operation: %s\n", resp.GetName())
	return nil
}

// [END saasservicemgmt_v1beta1_saasdeployments_unitoperation_create]