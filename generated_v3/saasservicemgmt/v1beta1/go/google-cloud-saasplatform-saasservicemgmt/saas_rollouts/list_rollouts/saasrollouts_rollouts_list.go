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

// [START saasservicemgmt_v1beta1_saasrollouts_rollouts_list]

import (
	"context"
	"fmt"
	"io"

	saasservicemgmt "cloud.google.com/go/saasplatform/saasservicemgmt/apiv1beta1"
	saasservicemgmtpb "cloud.google.com/go/saasplatform/saasservicemgmt/apiv1beta1/saasservicemgmtpb"
	"google.golang.org/api/iterator"
)

// listRollouts lists SaaS rollouts in the specified project and location.
func listRollouts(ctx context.Context, w io.Writer, projectID string, locationID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)

	client, err := saasservicemgmt.NewSaasRolloutsClient(ctx)
	if err != nil {
		return fmt.Errorf("NewSaasRolloutsClient failed: %w", err)
	}
	defer client.Close()

	req := &saasservicemgmtpb.ListRolloutsRequest{
		Parent: parent,
	}

	it := client.ListRollouts(ctx, req)
	count := 0
	for {
		rollout, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("failed to retrieve rollout: %w", err)
		}
		fmt.Fprintf(w, "Rollout: %s\n", rollout.GetName())
		count++
	}
	fmt.Fprintf(w, "Listed %d rollout(s) in %s\n", count, parent)

	return nil
}

// [END saasservicemgmt_v1beta1_saasrollouts_rollouts_list]
