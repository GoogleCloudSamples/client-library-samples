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

// [START domains_v1beta1_domains_retrieve_transfer_parameters]

import (
	"context"
	"fmt"
	"io"

	domains "cloud.google.com/go/domains/apiv1beta1"
	domainspb "cloud.google.com/go/domains/apiv1beta1/domainspb"
	"google.golang.org/grpc/codes"
	"google.golang.org/grpc/status"
)

// retrieveTransferParameters gets the transfer parameters for a domain from another registrar.
func retrieveTransferParameters(ctx context.Context, w io.Writer, projectID string, locationID string, domainName string) error {
	location := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)

	client, err := domains.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating domains client: %w", err)
	}
	defer client.Close()

	req := &domainspb.RetrieveTransferParametersRequest{
		Location:   location,
		DomainName: domainName,
	}

	resp, err := client.RetrieveTransferParameters(ctx, req)
	if err != nil {
		// Domain transfers into Cloud Domains have been deprecated by the service.
		if st, ok := status.FromError(err); ok && st.Code() == codes.FailedPrecondition {
			fmt.Fprintf(w, "Domain transfer parameters retrieval deprecated: %s\n", st.Message())
			return nil
		}
		return fmt.Errorf("retrieving transfer parameters for domain %q in location %q for project %q: %w", domainName, locationID, projectID, err)
	}

	params := resp.GetTransferParameters()
	fmt.Fprintf(w, "Domain name: %s\n", params.GetDomainName())
	fmt.Fprintf(w, "Current registrar: %s\n", params.GetCurrentRegistrar())
	fmt.Fprintf(w, "Transfer lock state: %s\n", params.GetTransferLockState())

	return nil
}

// [END domains_v1beta1_domains_retrieve_transfer_parameters]