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

// [START saasservicemgmt_v1beta1_saasdeployments_saas_delete]

import (
	"context"
	"fmt"
	"io"

	saasservicemgmt "cloud.google.com/go/saasplatform/saasservicemgmt/apiv1beta1"
	saasservicemgmtpb "cloud.google.com/go/saasplatform/saasservicemgmt/apiv1beta1/saasservicemgmtpb"
)

// deleteSaas deletes a SaaS resource in SaaS Deployments.
func deleteSaas(ctx context.Context, w io.Writer, projectID string, locationID string, saasID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/saas/%s", projectID, locationID, saasID)

	client, err := saasservicemgmt.NewSaasDeploymentsClient(ctx)
	if err != nil {
		return fmt.Errorf("NewSaasDeploymentsClient failed: %w", err)
	}
	defer client.Close()

	req := &saasservicemgmtpb.DeleteSaasRequest{
		Name: name,
	}

	if err := client.DeleteSaas(ctx, req); err != nil {
		return fmt.Errorf("DeleteSaas failed: %w", err)
	}

	fmt.Fprintf(w, "Deleted SaaS: %s\n", name)
	return nil
}

// [END saasservicemgmt_v1beta1_saasdeployments_saas_delete]