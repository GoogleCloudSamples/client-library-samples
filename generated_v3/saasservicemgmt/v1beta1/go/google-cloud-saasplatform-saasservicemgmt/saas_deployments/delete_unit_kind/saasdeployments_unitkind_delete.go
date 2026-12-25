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

// [START saasservicemgmt_v1beta1_saasdeployments_unitkind_delete]

import (
	"context"
	"fmt"
	"io"

	saasservicemgmt "cloud.google.com/go/saasplatform/saasservicemgmt/apiv1beta1"
	saasservicemgmtpb "cloud.google.com/go/saasplatform/saasservicemgmt/apiv1beta1/saasservicemgmtpb"
)

// deleteUnitKind deletes a specified unit kind in a project and location.
func deleteUnitKind(ctx context.Context, w io.Writer, projectID string, locationID string, unitKindID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/unitKinds/%s", projectID, locationID, unitKindID)

	client, err := saasservicemgmt.NewSaasDeploymentsClient(ctx)
	if err != nil {
		return fmt.Errorf("NewSaasDeploymentsClient: %w", err)
	}
	defer client.Close()

	req := &saasservicemgmtpb.DeleteUnitKindRequest{
		Name: name,
	}

	if err := client.DeleteUnitKind(ctx, req); err != nil {
		return fmt.Errorf("DeleteUnitKind: %w", err)
	}

	fmt.Fprintf(w, "Deleted unit kind: %s\n", name)

	return nil
}

// [END saasservicemgmt_v1beta1_saasdeployments_unitkind_delete]