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

// [START saasservicemgmt_v1beta1_saasdeployments_unitkinds_list]

import (
	"context"
	"fmt"
	"io"

	saasservicemgmt "cloud.google.com/go/saasplatform/saasservicemgmt/apiv1beta1"
	saasservicemgmtpb "cloud.google.com/go/saasplatform/saasservicemgmt/apiv1beta1/saasservicemgmtpb"
	"google.golang.org/api/iterator"
)

// listUnitKinds retrieves and lists unit kinds in a specified project and location.
func listUnitKinds(ctx context.Context, w io.Writer, projectID string, locationID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)

	client, err := saasservicemgmt.NewSaasDeploymentsClient(ctx)
	if err != nil {
		return fmt.Errorf("NewSaasDeploymentsClient failed: %w", err)
	}
	defer client.Close()

	req := &saasservicemgmtpb.ListUnitKindsRequest{
		Parent: parent,
	}

	it := client.ListUnitKinds(ctx, req)
	count := 0
	for {
		unitKind, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("failed to iterate unit kinds: %w", err)
		}
		fmt.Fprintf(w, "UnitKind: %s\n", unitKind.GetName())
		count++
	}
	fmt.Fprintf(w, "Total unit kinds: %d\n", count)

	return nil
}

// [END saasservicemgmt_v1beta1_saasdeployments_unitkinds_list]
