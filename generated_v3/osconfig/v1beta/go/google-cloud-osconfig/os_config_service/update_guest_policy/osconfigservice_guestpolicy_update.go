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

// [START osconfig_v1beta_osconfigservice_guestpolicy_update]

import (
	"context"
	"fmt"
	"io"

	osconfig "cloud.google.com/go/osconfig/apiv1beta"
	osconfigpb "cloud.google.com/go/osconfig/apiv1beta/osconfigpb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// Use the UpdateGuestPolicy method.
func updateGuestPolicy(ctx context.Context, w io.Writer, projectID string, guestPolicyID string) error {
	guestPolicy := &osconfigpb.GuestPolicy{
		Name:        fmt.Sprintf("projects/%s/guestPolicies/%s", projectID, guestPolicyID),
		Description: "Updated description for example guest policy",
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"description"},
	}

	client, err := osconfig.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("NewClient failed: %w", err)
	}
	defer client.Close()

	req := &osconfigpb.UpdateGuestPolicyRequest{
		GuestPolicy: guestPolicy,
		UpdateMask:  updateMask,
	}

	resp, err := client.UpdateGuestPolicy(ctx, req)
	if err != nil {
		return fmt.Errorf("client.UpdateGuestPolicy failed: %w", err)
	}

	fmt.Fprintf(w, "Updated guest policy: %s\n", resp.GetName())
	return nil
}

// [END osconfig_v1beta_osconfigservice_guestpolicy_update]