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

// [START networksecurity_v1_securityprofilegroupservice_securityprofilegroup_update]

import (
	"context"
	"fmt"
	"io"

	networksecurity "cloud.google.com/go/networksecurity/apiv1"
	"cloud.google.com/go/networksecurity/apiv1/networksecuritypb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateSecurityProfileGroup updates the description of an existing security profile group.
func updateSecurityProfileGroup(ctx context.Context, w io.Writer, projectID string, locationID string, securityProfileGroupID string) error {
	client, err := networksecurity.NewSecurityProfileGroupClient(ctx)
	if err != nil {
		return fmt.Errorf("creating SecurityProfileGroupClient: %w", err)
	}
	defer client.Close()

	name := fmt.Sprintf("projects/%s/locations/%s/securityProfileGroups/%s", projectID, locationID, securityProfileGroupID)
	securityProfileGroup := &networksecuritypb.SecurityProfileGroup{
		Name:        name,
		Description: "Updated security profile group description",
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"description"},
	}

	req := &networksecuritypb.UpdateSecurityProfileGroupRequest{
		UpdateMask:           updateMask,
		SecurityProfileGroup: securityProfileGroup,
	}

	op, err := client.UpdateSecurityProfileGroup(ctx, req)
	if err != nil {
		return fmt.Errorf("updating security profile group %q in location %q of project %q: %w", securityProfileGroupID, locationID, projectID, err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for security profile group %q update in location %q of project %q: %w", securityProfileGroupID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Updated security profile group: %s\n", resp.GetName())
	return nil
}

// [END networksecurity_v1_securityprofilegroupservice_securityprofilegroup_update]