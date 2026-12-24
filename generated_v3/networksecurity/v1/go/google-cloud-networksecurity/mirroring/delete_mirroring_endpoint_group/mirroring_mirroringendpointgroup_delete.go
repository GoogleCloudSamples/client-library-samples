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

// [START networksecurity_v1_mirroring_mirroringendpointgroup_delete]

import (
	"context"
	"fmt"
	"io"

	networksecurity "cloud.google.com/go/networksecurity/apiv1"
	networksecuritypb "cloud.google.com/go/networksecurity/apiv1/networksecuritypb"
)

// deleteMirroringEndpointGroup deletes an existing mirroring endpoint group.
func deleteMirroringEndpointGroup(ctx context.Context, w io.Writer, projectID string, locationID string, mirroringEndpointGroupID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/mirroringEndpointGroups/%s", projectID, locationID, mirroringEndpointGroupID)

	client, err := networksecurity.NewMirroringClient(ctx)
	if err != nil {
		return fmt.Errorf("NewMirroringClient failed: %w", err)
	}
	defer client.Close()

	req := &networksecuritypb.DeleteMirroringEndpointGroupRequest{
		Name: name,
	}

	op, err := client.DeleteMirroringEndpointGroup(ctx, req)
	if err != nil {
		return fmt.Errorf("DeleteMirroringEndpointGroup failed: %w", err)
	}

	if err := op.Wait(ctx); err != nil {
		return fmt.Errorf("Wait failed: %w", err)
	}

	fmt.Fprintf(w, "Deleted mirroring endpoint group: %s\n", name)

	return nil
}

// [END networksecurity_v1_mirroring_mirroringendpointgroup_delete]