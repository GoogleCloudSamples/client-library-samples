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

// [START saasservicemgmt_v1beta1_saasrollouts_rolloutkind_create]

import (
	"context"
	"fmt"
	"io"

	saasservicemgmt "cloud.google.com/go/saasplatform/saasservicemgmt/apiv1beta1"
	saasservicemgmtpb "cloud.google.com/go/saasplatform/saasservicemgmt/apiv1beta1/saasservicemgmtpb"
)

// createRolloutKind creates a new RolloutKind resource.
func createRolloutKind(ctx context.Context, w io.Writer, rolloutKindID string, projectID string, locationID string, unitKindID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)
	rolloutKind := &saasservicemgmtpb.RolloutKind{
		UnitKind:                     fmt.Sprintf("projects/%s/locations/%s/unitKinds/%s", projectID, locationID, unitKindID),
		RolloutOrchestrationStrategy: "Google.Cloud.Simple.AllAtOnce",
	}

	client, err := saasservicemgmt.NewSaasRolloutsClient(ctx)
	if err != nil {
		return fmt.Errorf("NewSaasRolloutsClient failed: %w", err)
	}
	defer client.Close()

	req := &saasservicemgmtpb.CreateRolloutKindRequest{
		Parent:        parent,
		RolloutKindId: rolloutKindID,
		RolloutKind:   rolloutKind,
	}

	resp, err := client.CreateRolloutKind(ctx, req)
	if err != nil {
		return fmt.Errorf("CreateRolloutKind failed: %w", err)
	}

	fmt.Fprintf(w, "Created RolloutKind: %s\n", resp.GetName())
	return nil
}

// [END saasservicemgmt_v1beta1_saasrollouts_rolloutkind_create]